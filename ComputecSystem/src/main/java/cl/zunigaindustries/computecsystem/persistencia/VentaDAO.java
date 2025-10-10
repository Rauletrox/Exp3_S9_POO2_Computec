
package cl.zunigaindustries.computecsystem.persistencia;

import cl.zunigaindustries.computecsystem.logica.Venta;
import java.sql.*;

public class VentaDAO {
    private Connection conexion;
    
    public VentaDAO() {
        this.conexion = DatabaseConnection.getInstance().getConnection();
    }
    
    // ✅ MÉTODO PARA REGISTRAR VENTA Y ACTUALIZAR STOCK
    public boolean registrarVenta(Venta venta) {
        Connection conn = null;
        PreparedStatement stmtVenta = null;
        PreparedStatement stmtStock = null;
        
        try {
            conn = this.conexion;
            conn.setAutoCommit(false); // Iniciar transacción
            
            // 1. Verificar stock disponible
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
            
            // 2. Insertar venta
            String sqlVenta = "INSERT INTO ventas (id_cliente, id_equipo, cantidad, total) VALUES (?, ?, ?, ?)";
            stmtVenta = conn.prepareStatement(sqlVenta);
            stmtVenta.setInt(1, venta.getId_cliente());
            stmtVenta.setInt(2, venta.getId_equipo());
            stmtVenta.setInt(3, venta.getCantidad());
            stmtVenta.setDouble(4, venta.getTotal());
            
            int filasVenta = stmtVenta.executeUpdate();
            if (filasVenta == 0) {
                throw new SQLException("No se pudo registrar la venta");
            }
            
            // 3. Actualizar stock (reducir en 1)
            String sqlUpdateStock = "UPDATE equipos SET stock = stock - ? WHERE id_equipo = ?";
            stmtStock = conn.prepareStatement(sqlUpdateStock);
            stmtStock.setInt(1, venta.getCantidad());
            stmtStock.setInt(2, venta.getId_equipo());
            
            int filasStock = stmtStock.executeUpdate();
            if (filasStock == 0) {
                throw new SQLException("No se pudo actualizar el stock");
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
            System.out.println("❌ Error al registrar venta: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            // Cerrar recursos
            try {
                if (stmtVenta != null) stmtVenta.close();
                if (stmtStock != null) stmtStock.close();
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.out.println("Error al cerrar recursos: " + e.getMessage());
            }
        }
    }
}