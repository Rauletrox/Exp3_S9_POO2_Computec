package cl.zunigaindustries.computecsystem.logica;

import java.io.Serializable;


public class Cliente implements Serializable{

    private int id_cliente;
    private String rut;
    private String nombre_completo;
    private String direccion;
    private String comuna;
    private String email;
    private String telefono;
    private String fecha; //está escrito en sql como fecha_registro timestamp
    

    //---CREACIÓN DE CONSTRUCTORES
    /*---CONSTRUCTOR VACÍO---*/
    public Cliente() {
        }
    /*---CONSTRUCTOR CON PARAMETROS---*/
    public Cliente(int id_cliente, String rut, String nombre_completo, String direccion, String comuna,String correo_electronico, String telefono, String fecha) {
        this.id_cliente = id_cliente;
        this.rut = rut;
        this.nombre_completo = nombre_completo;
        this.direccion = direccion;
        this.comuna = comuna;
        this.email=email;
        this.telefono = telefono;
        this.fecha = fecha;
    }
    
    //--- IMPLEMENTACIÓN DE MIS GETTER Y SETTERS

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
}