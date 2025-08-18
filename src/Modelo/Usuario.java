/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
//import Vista.JifUsuario;
import java.sql.Date;
import java.text.DecimalFormat;

/**
 *
 * @author Sarab
 */
public class Usuario 
{
    private String folio; 
    private String nombreUsuario; 
    private String contrasena;
    private String rol;
    private String fechaRegistro;
    private int status;    

     
    public Usuario() 
    {
        this.folio = "";
        this.nombreUsuario = "";
        this.contrasena = "";
        this.rol = "";
        this.fechaRegistro = "";
        this.status = 0;
    }
    public Usuario(String folio, String nombreUsuario, String contrasena, String rol, String fechaRegistro, int status) {
        this.folio = folio;
        this.nombreUsuario = nombreUsuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.fechaRegistro = fechaRegistro;
        this.status = status;
    }
    
    public Usuario(Usuario x) {
        this.folio = x.folio;
        this.nombreUsuario = x.nombreUsuario;
        this.contrasena = x.contrasena;
        this.rol = x.rol;
        this.fechaRegistro = x.fechaRegistro;
        this.status = x.status;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    Date parseFechaRegistro(String fechaRegistro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}
