
package cl.zunigaindustries.computecsystem.persistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAO {
    private Connection conexion;
    
    public ReporteDAO() {
        this.conexion = DatabaseConnection.getInstance().getConnection();
    }
    
    // ✅ MÉTODO PARA OBTENER DATOS DE VENTAS CON DETALLES
    public List<Object[]> obtenerDatosVentas() {
        List<Object[]> ventas = new ArrayList<>();
        
        String sql = "SELECT " +
                 "c.nombre_completo, " +
                 "e.descripcion_modelo, " +
                 "v.subtotal, " +      // Precio original
                 "v.descuento_percent, " +     // Porcentaje de descuento
                 "v.total_con_descuento, " +         // Precio con descuento
                 "v.fecha_venta " +
                 "FROM ventas v " +
                 "JOIN clientes c ON v.id_cliente = c.id_cliente " +
                 "JOIN equipos e ON v.id_equipo = e.id_equipo " +
                 "ORDER BY v.fecha_venta DESC";
        
        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
            String nombreCliente = resultSet.getString("nombre_completo");
            String descripcionEquipo = resultSet.getString("descripcion_modelo");
            double subtotal = resultSet.getDouble("subtotal");
            double descuento = resultSet.getDouble("descuento_percent");
            double total = resultSet.getDouble("total");
            String fechaVenta = resultSet.getString("fecha_venta");
            
            ventas.add(new Object[]{nombreCliente, descripcionEquipo, subtotal, descuento, total, fechaVenta});
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error al obtener datos de ventas: " + e.getMessage());
            e.printStackTrace();
        }
        
        return ventas;
    }
    
    // ✅ MÉTODO PARA OBTENER EL TOTAL GENERAL
    public double obtenerTotalGeneral() {
        String sql = "SELECT SUM(total_con_descuento) as total_general FROM ventas";
        
        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            
            if (resultSet.next()) {
                return resultSet.getDouble("total_general");
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error al obtener total general: " + e.getMessage());
            e.printStackTrace();
        }
        
        return 0.0;
    }
    
    public List<Object[]> obtenerVentasConFiltros(String rut, String tipoEquipo) {
    List<Object[]> ventas = new ArrayList<>();
    
    // ✅ CONSULTA CORREGIDA - SIN ERRORES DE SINTAXIS
    StringBuilder sql = new StringBuilder(
        "SELECT c.nombre_completo, e.tipo_equipo, e.descripcion_modelo, " +
        "v.subtotal as precio_original, v.descuento_percent, v.total_con_descuento, " +
        "v.fecha_venta " +  // ✅ CORREGIDO - sin error de sintaxis
        "FROM ventas v " +
        "JOIN clientes c ON v.id_cliente = c.id_cliente " +
        "JOIN equipos e ON v.id_equipo = e.id_equipo " +
        "WHERE 1=1"
    );
    
    // Aplicar filtros
    if (rut != null && !rut.isEmpty()) {
        sql.append(" AND c.rut = ?");
    }
    if (tipoEquipo != null && !tipoEquipo.isEmpty() && !tipoEquipo.equals("Todos")) {
        sql.append(" AND e.tipo_equipo = ?");
    }
    
    sql.append(" ORDER BY v.fecha_venta DESC");
    
    // ✅ DEBUG: Mostrar la consulta SQL
    System.out.println("🔍 SQL ejecutado: " + sql.toString());
    
    try (PreparedStatement statement = conexion.prepareStatement(sql.toString())) {
        int paramIndex = 1;
        if (rut != null && !rut.isEmpty()) {
            statement.setString(paramIndex++, rut);
        }
        if (tipoEquipo != null && !tipoEquipo.isEmpty() && !tipoEquipo.equals("Todos")) {
            statement.setString(paramIndex++, tipoEquipo);
        }
        
        ResultSet resultSet = statement.executeQuery();
        
        while (resultSet.next()) {
            String nombreCliente = resultSet.getString("nombre_completo");
            String tipo = resultSet.getString("tipo_equipo");
            String descripcion = resultSet.getString("descripcion_modelo");
            double precioOriginal = resultSet.getDouble("precio_original");
            double descuento = resultSet.getDouble("descuento_percent");
            double totalConDescuento = resultSet.getDouble("total_con_descuento");
            String fechaVenta = resultSet.getString("fecha_venta");
            
            ventas.add(new Object[]{
                nombreCliente, 
                tipo, 
                descripcion, 
                precioOriginal, 
                descuento, 
                totalConDescuento, 
                fechaVenta
            });
        }
        
        System.out.println("✅ Registros encontrados: " + ventas.size());
        
    } catch (SQLException e) {
        System.out.println("❌ Error al obtener ventas con filtros: " + e.getMessage());
        e.printStackTrace();
    }
    
    return ventas;
}

    public int obtenerTotalEquiposVendidos(String rut, String tipoEquipo) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) as total FROM ventas v JOIN equipos e ON v.id_equipo = e.id_equipo");

        if (rut != null && !rut.isEmpty()) {
            sql.append(" JOIN clientes c ON v.id_cliente = c.id_cliente WHERE c.rut = ?");
        } else if (tipoEquipo != null && !tipoEquipo.isEmpty() && !tipoEquipo.equals("Todos")) {
            sql.append(" WHERE e.tipo_equipo = ?");
        } else {
            sql.append(" WHERE 1=1");
        }

        try (PreparedStatement statement = conexion.prepareStatement(sql.toString())) {
            int paramIndex = 1;
            if (rut != null && !rut.isEmpty()) {
                statement.setString(paramIndex++, rut);
            } else if (tipoEquipo != null && !tipoEquipo.isEmpty() && !tipoEquipo.equals("Todos")) {
                statement.setString(paramIndex++, tipoEquipo);
            }

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("total");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener total de equipos: " + e.getMessage());
            e.printStackTrace();
        }

        return 0;
    }

    public double obtenerSumaTotalVentas(String rut, String tipoEquipo) {
        StringBuilder sql = new StringBuilder("SELECT SUM(v.subtotal) as suma_total FROM ventas v JOIN equipos e ON v.id_equipo = e.id_equipo");

        if (rut != null && !rut.isEmpty()) {
            sql.append(" JOIN clientes c ON v.id_cliente = c.id_cliente WHERE c.rut = ?");
        } else if (tipoEquipo != null && !tipoEquipo.isEmpty() && !tipoEquipo.equals("Todos")) {
            sql.append(" WHERE e.tipo_equipo = ?");
        } else {
            sql.append(" WHERE 1=1");
        }

        try (PreparedStatement statement = conexion.prepareStatement(sql.toString())) {
            int paramIndex = 1;
            if (rut != null && !rut.isEmpty()) {
                statement.setString(paramIndex++, rut);
            } else if (tipoEquipo != null && !tipoEquipo.isEmpty() && !tipoEquipo.equals("Todos")) {
                statement.setString(paramIndex++, tipoEquipo);
            }

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getDouble("suma_total");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener suma total de ventas: " + e.getMessage());
            e.printStackTrace();
        }

        return 0.0;
    }
}