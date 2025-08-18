
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
//import Vista.JifCategoria;
import java.text.DecimalFormat;
/**
 *
 * @author vale
 */
public class Categoria {
    private String folio;
     private String nombre;
    private String descripcion;
     private String fecha;
    
    //metodos constructores
    
    public Categoria(){
        this.folio ="";
        this.nombre = "";
        this.descripcion ="";
        this.fecha = "";
    }

    public Categoria(String folio, String nombre, String descripcion, String fecha) {
        this.folio = folio;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }
       public Categoria(Categoria x) {
        this.folio = x.folio;
        this.nombre = x.nombre;
        this.descripcion = x.descripcion;
        this.fecha = x.fecha;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    } //agrege este set 
 
    
    //metodos de comportamientos
  
  
  
   /* @Override
    public void imprimir() {
     DecimalFormat df = new DecimalFormat(FORMATO);*/
     
     /*System.out.println("Folio: " + this.folio);
     System.out.println("Nombre: " + this.nombre);
     System.out.println("Drescripcion: " + df.format(this.descripcion));
     System.out.println("fecha: " + df.format(this.fecha)); */  
    //}
}
  
  
 
  
