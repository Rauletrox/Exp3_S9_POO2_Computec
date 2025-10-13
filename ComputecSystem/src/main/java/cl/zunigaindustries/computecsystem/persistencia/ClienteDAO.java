
package cl.zunigaindustries.computecsystem.persistencia;

import cl.zunigaindustries.computecsystem.logica.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ClienteDAO {
    private Connection conexion;
    
    public ClienteDAO() {
        this.conexion = DatabaseConnection.getInstance().getConnection();
    }
    
    public boolean guardarCliente(Cliente cliente) {
        // Se genera Script SQL con campos donde se guardará la información en la base de datos
        String sql = "INSERT INTO clientes (rut, nombre_completo, direccion, comuna, correo_electronico, telefono) VALUES (?, ?, ?, ?, ?, ?)";
    
        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setString(1, cliente.getRut());
            statement.setString(2, cliente.getNombre_completo());
            statement.setString(3, cliente.getDireccion());
            statement.setString(4, cliente.getComuna());
            statement.setString(5, cliente.getEmail());  // Mapea a correo_electronico en BD
            statement.setString(6, cliente.getTelefono());
            
            int filasInsertadas = statement.executeUpdate();
            return filasInsertadas > 0;
            
        } catch (SQLException e) {
            System.out.println("❌ Error al guardar cliente: " + e.getMessage());
            e.printStackTrace(); // este exception es para debugging
            return false;
        }
    }
    // ---AQUÍ IMPLEMENTO EL MÉTODO PARA OBTENER LOS DATOS DE LOS CLIENTES REGISTRADOS---
    public List<Cliente> obtenerTodosLosClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT id_cliente, rut, nombre_completo, direccion, comuna, correo_electronico, telefono, fecha_registro FROM clientes ORDER BY fecha_registro DESC";
        
        try (PreparedStatement statement = conexion.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            
            while (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setId_cliente(resultSet.getInt("id_cliente"));
                cliente.setRut(resultSet.getString("rut"));
                cliente.setNombre_completo(resultSet.getString("nombre_completo"));
                cliente.setDireccion(resultSet.getString("direccion"));
                cliente.setComuna(resultSet.getString("comuna"));
                cliente.setEmail(resultSet.getString("correo_electronico"));
                cliente.setTelefono(resultSet.getString("telefono"));
                cliente.setFecha(resultSet.getString("fecha_registro"));
                
                clientes.add(cliente);
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Error al obtener clientes: " + e.getMessage());
            e.printStackTrace();
        }
        
        return clientes;
    }
    
    // MÉTODO PARA OBTENER CLIENTE POR ID
public Cliente obtenerClientePorId(int idCliente) {
    String sql = "SELECT id_cliente, rut, nombre_completo, direccion, comuna, correo_electronico, telefono, fecha_registro FROM clientes WHERE id_cliente = ?";
    
    try (PreparedStatement statement = conexion.prepareStatement(sql)) {
        statement.setInt(1, idCliente);
        ResultSet resultSet = statement.executeQuery();
        
        if (resultSet.next()) {
            Cliente cliente = new Cliente();
            cliente.setId_cliente(resultSet.getInt("id_cliente"));
            cliente.setRut(resultSet.getString("rut"));
            cliente.setNombre_completo(resultSet.getString("nombre_completo"));
            cliente.setDireccion(resultSet.getString("direccion"));
            cliente.setComuna(resultSet.getString("comuna"));
            cliente.setEmail(resultSet.getString("correo_electronico"));
            cliente.setTelefono(resultSet.getString("telefono"));
            cliente.setFecha(resultSet.getString("fecha_registro"));
            return cliente;
        }
        
    } catch (SQLException e) {
        System.out.println("❌ Error al obtener cliente por ID: " + e.getMessage());
        e.printStackTrace();
    }
    return null;
}

    // MÉTODO PARA ACTUALIZAR CLIENTE
    public boolean actualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes SET rut = ?, nombre_completo = ?, direccion = ?, comuna = ?, correo_electronico = ?, telefono = ? WHERE id_cliente = ?";

        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setString(1, cliente.getRut());
            statement.setString(2, cliente.getNombre_completo());
            statement.setString(3, cliente.getDireccion());
            statement.setString(4, cliente.getComuna());
            statement.setString(5, cliente.getEmail());
            statement.setString(6, cliente.getTelefono());
            statement.setInt(7, cliente.getId_cliente());

            int filasActualizadas = statement.executeUpdate();
            return filasActualizadas > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar cliente: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    //PARA BUSCAR CLIENTES POR RUT
    public Cliente buscarClientePorRut(String rut) {
    String sql = "SELECT id_cliente, rut, nombre_completo, direccion, comuna, correo_electronico, telefono, fecha_registro FROM clientes WHERE rut = ?";
    
    try (PreparedStatement statement = conexion.prepareStatement(sql)) {
        statement.setString(1, rut);
        ResultSet resultSet = statement.executeQuery();
        
        if (resultSet.next()) {
            Cliente cliente = new Cliente();
            cliente.setId_cliente(resultSet.getInt("id_cliente"));
            cliente.setRut(resultSet.getString("rut"));
            cliente.setNombre_completo(resultSet.getString("nombre_completo"));
            cliente.setDireccion(resultSet.getString("direccion"));
            cliente.setComuna(resultSet.getString("comuna"));
            cliente.setEmail(resultSet.getString("correo_electronico"));
            cliente.setTelefono(resultSet.getString("telefono"));
            cliente.setFecha(resultSet.getString("fecha_registro"));
            return cliente;
        }
        
    } catch (SQLException e) {
        System.out.println("❌ Error al buscar cliente por RUT: " + e.getMessage());
        e.printStackTrace();
    }
    return null;
    }
    // ✅ MÉTODO PARA ELIMINAR CLIENTE EN ClienteDAO.java
    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";

        try (PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setInt(1, idCliente);
            int filasEliminadas = statement.executeUpdate();
            return filasEliminadas > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar cliente: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    //Aquí agregaré los demás metodos para actualizar
}