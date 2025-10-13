
package cl.zunigaindustries.computecsystem.persistencia;

import cl.zunigaindustries.computecsystem.logica.Venta;
import java.sql.*;
import javax.swing.JOptionPane;

public class VentaDAO {
    private Connection conexion;
    
    public VentaDAO() {
        this.conexion = DatabaseConnection.getInstance().getConnection();
    }
    
    // ✅ MÉTODO MEJORADO PARA REGISTRAR VENTA CON VALIDACIÓN INTEGRADA
    public boolean registrarVentaConValidacion(Venta venta) {
        Connection conn = null;
        PreparedStatement stmtVenta = null;
        PreparedStatement stmtStock = null;
        PreparedStatement stmtValidacion = null;

        try {
            conn = this.conexion;
            conn.setAutoCommit(false); // Iniciar transacción

            // ✅ 1. PRIMERO VALIDAR SI EL CLIENTE YA COMPRÓ ESTE EQUIPO
            String sqlValidacion = "SELECT COUNT(*) as count FROM ventas WHERE id_cliente = ? AND id_equipo = ?";
            stmtValidacion = conn.prepareStatement(sqlValidacion);
            stmtValidacion.setInt(1, venta.getId_cliente());
            stmtValidacion.setInt(2, venta.getId_equipo());

            ResultSet rsValidacion = stmtValidacion.executeQuery();
            if (rsValidacion.next()) {
                int count = rsValidacion.getInt("count");
                if (count > 0) {
                    // ❌ Cliente ya compró este equipo - hacer rollback y retornar false
                    conn.rollback();
                    return false;
                }
            }

            // ✅ 2. Verificar stock disponible
            String sqlStock = "SELECT stock FROM equipos WHERE id_equipo = ?";
            stmtStock = conn.prepareStatement(sqlStock);
            stmtStock.setInt(1, venta.getId_equipo());
            ResultSet rs = stmtStock.executeQuery();

            if (rs.next()) {
                int stockActual = rs.getInt("stock");
                if (stockActual < venta.getCantidad()) {
                    throw new SQLException("Stock insuficiente. Stock actual: " + stockActual);
                }
            } else {
                throw new SQLException("Equipo no encontrado");
            }

            // ✅ 3. Insertar venta con descuento
            String sqlVenta = "INSERT INTO ventas (id_cliente, id_equipo, cantidad, subtotal, descuento_percent, total_con_descuento) VALUES (?, ?, ?, ?, ?, ?)";
            stmtVenta = conn.prepareStatement(sqlVenta);
            stmtVenta.setInt(1, venta.getId_cliente());
            stmtVenta.setInt(2, venta.getId_equipo());
            stmtVenta.setInt(3, venta.getCantidad());
            stmtVenta.setDouble(4, venta.getSubtotal());
            stmtVenta.setDouble(5, venta.getDescuento());
            stmtVenta.setDouble(6, venta.getTotal());

            int filasVenta = stmtVenta.executeUpdate();
            if (filasVenta == 0) {
                throw new SQLException("No se pudo registrar la venta");
            }

            // ✅ 4. Actualizar stock (reducir en 1)
            String sqlUpdateStock = "UPDATE equipos SET stock = stock - ? WHERE id_equipo = ?";
            stmtStock = conn.prepareStatement(sqlUpdateStock);
            stmtStock.setInt(1, venta.getCantidad());
            stmtStock.setInt(2, venta.getId_equipo());

            int filasStock = stmtStock.executeUpdate();
            if (filasStock == 0) {
                throw new SQLException("No se pudo actualizar el stock");
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback(); // Revertir en caso de error
                }
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }
            System.out.println("❌ Error al registrar venta: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            // Cerrar recursos
            try {
                if (stmtValidacion != null) stmtValidacion.close();
                if (stmtVenta != null) stmtVenta.close();
                if (stmtStock != null) stmtStock.close();
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }
    
    // ✅ MÉTODO PARA VERIFICAR SI EL CLIENTE YA COMPRÓ EL EQUIPO
    public boolean clienteYaComproEquipo(int idCliente, int idEquipo) {
    String sql = "SELECT COUNT(*) as count FROM ventas WHERE id_cliente = ? AND id_equipo = ?";
    
    try (PreparedStatement statement = conexion.prepareStatement(sql)) {
        statement.setInt(1, idCliente);
        statement.setInt(2, idEquipo);
        
        ResultSet resultSet = statement.executeQuery();
        
        if (resultSet.next()) {
            int count = resultSet.getInt("count");
            return count > 0;
        }
        
    } catch (SQLException e) {
        System.out.println("❌ Error al verificar compra previa: " + e.getMessage());
        e.printStackTrace();
    }
    
    return false;
}
    
}