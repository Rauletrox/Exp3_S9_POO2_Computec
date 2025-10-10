
package cl.zunigaindustries.computecsystem.logica;

import java.io.Serializable;

public class Venta implements Serializable {
    private int id_venta;
    private int id_cliente;
    private int id_equipo;
    private int cantidad;
    private double total;
    private String fecha_venta;
    
    // Constructores
    public Venta() {}
    
    public Venta(int id_cliente, int id_equipo, int cantidad, double total) {
        this.id_cliente = id_cliente;
        this.id_equipo = id_equipo;
        this.cantidad = cantidad;
        this.total = total;
    }
    
    // Getters y Setters
    public int getId_venta() {
        return id_venta;
    }

    public void setId_venta(int id_venta) {
        this.id_venta = id_venta;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public int getId_equipo() {
        return id_equipo;
    }

    public void setId_equipo(int id_equipo) {
        this.id_equipo = id_equipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getFecha_venta() {
        return fecha_venta;
    }

    public void setFecha_venta(String fecha_venta) {
        this.fecha_venta = fecha_venta;
    }
}
