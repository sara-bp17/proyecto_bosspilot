/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Sarab
 */
package Modelo;

public class Proveedor {
    private String folio;
    private String nombre;
    private String direccion;
    private String telefono;
    private String correoElectronico;
    private String fechaProveedor; // formato yyyy-MM-dd
    private int status;

    public Proveedor(){
        // Inicialización por defecto
        this.folio = "";
        this.nombre = "";
        this.direccion = "";
        this.telefono = "";
        this.correoElectronico = "";
        this.fechaProveedor = "";
        this.status = 0;
    }

    public Proveedor(String folio, String nombre, String direccion, String telefono, String correoElectronico, String fechaProveedor, int status){
        this.folio = folio;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correoElectronico = correoElectronico;
        this.fechaProveedor = fechaProveedor;
        this.status = status;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getFechaProveedor() {
        return fechaProveedor;
    }

    public void setFechaProveedor(String fechaProveedor) {
        this.fechaProveedor = fechaProveedor;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }



   
}
