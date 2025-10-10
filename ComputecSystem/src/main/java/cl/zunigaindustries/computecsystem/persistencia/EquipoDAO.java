
package cl.zunigaindustries.computecsystem.persistencia;

import cl.zunigaindustries.computecsystem.logica.Equipo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {
    private Connection conexion;
    
    public EquipoDAO() {
        this.conexion = DatabaseConnection.getInstance().getConnection();
    }
    
    public boolean guardarEquipo(Equipo equipo) {
        Connection conn = null;
        PreparedStatement stmtEquipo = null;
        PreparedStatement stmtEspecifico = null;
        ResultSet generatedKeys = null;
        
        try {
            conn = this.conexion;
            conn.setAutoCommit(false); // Iniciar transacción
            
            // 1. Insertar en tabla equipos
            String sqlEquipo = "INSERT INTO equipos (tipo_equipo, descripcion_modelo, cpu, disco_duro_mb, ram_gb, precio, stock) VALUES (?, ?, ?, ?, ?, ?, ?)";
            stmtEquipo = conn.prepareStatement(sqlEquipo, Statement.RETURN_GENERATED_KEYS);
            
            stmtEquipo.setString(1, equipo.getTipo_equipo());
            stmtEquipo.setString(2, equipo.getDescripcion_modelo());
            stmtEquipo.setString(3, equipo.getCpu());
            stmtEquipo.setString(4, equipo.getDisco_duro());
            stmtEquipo.setInt(5, equipo.getRam_gb());
            stmtEquipo.setDouble(6, equipo.getPrecio());
            stmtEquipo.setInt(7, equipo.getStock());
            
            int filasEquipo = stmtEquipo.executeUpdate();
            
            if (filasEquipo == 0) {
                throw new SQLException("No se pudo insertar en la tabla equipos");
            }
            
            // Obtener el ID generado
            generatedKeys = stmtEquipo.getGeneratedKeys();
            int idEquipo;
            if (generatedKeys.next()) {
                idEquipo = generatedKeys.getInt(1);
            } else {
                throw new SQLException("No se pudo obtener el ID del equipo");
            }
            
            // 2. Insertar en tabla específica (desktops o laptops)
            if (equipo.getTipo_equipo().equals("DESKTOP")) {
                String sqlDesktop = "INSERT INTO desktops (id_equipo, potencia_fuentes, factor_forma) VALUES (?, ?, ?)";
                stmtEspecifico = conn.prepareStatement(sqlDesktop);
                stmtEspecifico.setInt(1, idEquipo);
                stmtEspecifico.setString(2, equipo.getPotencia_fuente());
                stmtEspecifico.setString(3, equipo.getFactor_forma());
            } else if (equipo.getTipo_equipo().equals("LAPTOP")) {
                String sqlLaptop = "INSERT INTO laptops (id_equipo, tamano_pantalla, es_touch, cantidad_puertos_usb) VALUES (?, ?, ?, ?)";
                stmtEspecifico = conn.prepareStatement(sqlLaptop);
                stmtEspecifico.setInt(1, idEquipo);
                stmtEspecifico.setDouble(2, equipo.getTamano_pantalla());
                stmtEspecifico.setBoolean(3, equipo.isEs_touch());
                stmtEspecifico.setInt(4, equipo.getCantidad_puertos_usb());
            }
            
            int filasEspecifico = stmtEspecifico.executeUpdate();
            
            if (filasEspecifico == 0) {
                throw new SQLException("No se pudo insertar en la tabla específica");
            }
            
            conn.commit(); // Confirmar transacción
            return true;
            
        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback(); // Revertir en caso de error
                }
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }
            System.out.println("❌ Error al guardar equipo: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            // Cerrar recursos
            try {
                if (generatedKeys != null) generatedKeys.close();
                if (stmtEquipo != null) stmtEquipo.close();
                if (stmtEspecifico != null) stmtEspecifico.close();
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }
    
    // En EquipoDAO.java - Agrega este método
    public List<Equipo> obtenerTodosLosEquiposConDetalles() {
    List<Equipo> equipos = new ArrayList<>();

    // Consulta SQL que une las tres tablas
        String sql = "SELECT " +
                     "e.id_equipo, e.tipo_equipo, e.descripcion_modelo, e.cpu, " +
                     "e.disco_duro_mb, e.ram_gb, e.precio, e.stock, e.fecha_registro, " +
                     "d.potencia_fuentes, d.factor_forma, " +
                     "l.tamano_pantalla, l.es_touch, l.cantidad_puertos_usb " +
                     "FROM equipos e " +
                     "LEFT JOIN desktops d ON e.id_equipo = d.id_equipo " +
                     "LEFT JOIN laptops l ON e.id_equipo = l.id_equipo " +
                     "ORDER BY e.fecha_registro DESC";

        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Equipo equipo = new Equipo();

                // Campos comunes de la tabla equipos
                equipo.setId_equipo(resultSet.getInt("id_equipo"));
                equipo.setTipo_equipo(resultSet.getString("tipo_equipo"));
                equipo.setDescripcion_modelo(resultSet.getString("descripcion_modelo"));
                equipo.setCpu(resultSet.getString("cpu"));
                equipo.setDisco_duro(resultSet.getString("disco_duro_mb"));
                equipo.setRam_gb(resultSet.getInt("ram_gb"));
                equipo.setPrecio(resultSet.getDouble("precio"));
                equipo.setStock(resultSet.getInt("stock"));
                equipo.setFecha_registro(resultSet.getString("fecha_registro"));

                // Campos específicos de desktops
                equipo.setPotencia_fuente(resultSet.getString("potencia_fuentes"));
                equipo.setFactor_forma(resultSet.getString("factor_forma"));

                // Campos específicos de laptops
                equipo.setTamano_pantalla(resultSet.getDouble("tamano_pantalla"));
                equipo.setEs_touch(resultSet.getBoolean("es_touch"));
                equipo.setCantidad_puertos_usb(resultSet.getInt("cantidad_puertos_usb"));

                equipos.add(equipo);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener equipos con detalles: " + e.getMessage());
            e.printStackTrace();
        }

        return equipos;
    }
    public List<Equipo> obtenerEquiposDisponibles() {
    List<Equipo> equipos = new ArrayList<>();
    String sql = "SELECT id_equipo, tipo_equipo, descripcion_modelo, cpu, disco_duro_mb, ram_gb, precio, stock FROM equipos WHERE stock > 0 ORDER BY descripcion_modelo";
    
    try (PreparedStatement statement = conexion.prepareStatement(sql);
         ResultSet resultSet = statement.executeQuery()) {
        
        while (resultSet.next()) {
            Equipo equipo = new Equipo();
            equipo.setId_equipo(resultSet.getInt("id_equipo"));
            equipo.setTipo_equipo(resultSet.getString("tipo_equipo"));
            equipo.setDescripcion_modelo(resultSet.getString("descripcion_modelo"));
            equipo.setCpu(resultSet.getString("cpu"));
            equipo.setDisco_duro(resultSet.getString("disco_duro_mb"));
            equipo.setRam_gb(resultSet.getInt("ram_gb"));
            equipo.setPrecio(resultSet.getDouble("precio"));
            equipo.setStock(resultSet.getInt("stock"));
            equipos.add(equipo);
        }
        
    } catch (SQLException e) {
        System.out.println("❌ Error al obtener equipos disponibles: " + e.getMessage());
        e.printStackTrace();
    }
    
    return equipos;
    }
    
}
