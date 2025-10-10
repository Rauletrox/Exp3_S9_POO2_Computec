
package cl.zunigaindustries.computecsystem.logica;

import java.io.Serializable;

public class Equipo implements Serializable {
    private int id_equipo;
    private String tipo_equipo; // "DESKTOP" o "LAPTOP"
    private String descripcion_modelo;
    private String cpu;
    private String disco_duro;
    private int ram_gb;
    private double precio;
    private int stock;
    private String fecha_registro;
    
    // Campos específicos para Desktop
    private String potencia_fuente;
    private String factor_forma;
    
    // Campos específicos para Laptop
    private double tamano_pantalla;
    private boolean es_touch;
    private int cantidad_puertos_usb;

    // Constructores
    public Equipo() {}

    public Equipo(int id_equipo, String tipo_equipo, String descripcion_modelo, String cpu, 
                  String disco_duro, int ram_gb, double precio, int stock, String fecha_registro) {
        this.id_equipo = id_equipo;
        this.tipo_equipo = tipo_equipo;
        this.descripcion_modelo = descripcion_modelo;
        this.cpu = cpu;
        this.disco_duro = disco_duro;
        this.ram_gb = ram_gb;
        this.precio = precio;
        this.stock = stock;
        this.fecha_registro = fecha_registro;
    }

    // Getters y Setters
    public int getId_equipo() {
        return id_equipo;
    }

    public void setId_equipo(int id_equipo) {
        this.id_equipo = id_equipo;
    }

    public String getTipo_equipo() {
        return tipo_equipo;
    }

    public void setTipo_equipo(String tipo_equipo) {
        this.tipo_equipo = tipo_equipo;
    }

    public String getDescripcion_modelo() {
        return descripcion_modelo;
    }

    public void setDescripcion_modelo(String descripcion_modelo) {
        this.descripcion_modelo = descripcion_modelo;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getDisco_duro() {
        return disco_duro;
    }

    public void setDisco_duro(String disco_duro) {
        this.disco_duro = disco_duro;
    }

    public int getRam_gb() {
        return ram_gb;
    }

    public void setRam_gb(int ram_gb) {
        this.ram_gb = ram_gb;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(String fecha_registro) {
        this.fecha_registro = fecha_registro;
    }

    public String getPotencia_fuente() {
        return potencia_fuente;
    }

    public void setPotencia_fuente(String potencia_fuente) {
        this.potencia_fuente = potencia_fuente;
    }

    public String getFactor_forma() {
        return factor_forma;
    }

    public void setFactor_forma(String factor_forma) {
        this.factor_forma = factor_forma;
    }

    public double getTamano_pantalla() {
        return tamano_pantalla;
    }

    public void setTamano_pantalla(double tamano_pantalla) {
        this.tamano_pantalla = tamano_pantalla;
    }

    public boolean isEs_touch() {
        return es_touch;
    }

    public void setEs_touch(boolean es_touch) {
        this.es_touch = es_touch;
    }

    public int getCantidad_puertos_usb() {
        return cantidad_puertos_usb;
    }

    public void setCantidad_puertos_usb(int cantidad_puertos_usb) {
        this.cantidad_puertos_usb = cantidad_puertos_usb;
    }
    
}
