/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Modelo;
import Modelo.Usuario;
import Modelo.UsuarioDB;

/**
 *
 * @author javie_
 */
import java.sql.*;
public class TestUsuarioDB {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            
         //Generacion de objetos
       UsuarioDB db = new UsuarioDB();
       Usuario us = new Usuario();
        
       //crear la tabla 
       //db.crearTabla();
       //System.out.println("Se creo la tabla");
       
       
       us.setFolio("Fr-4");
       us.setNombreUsuario("Canelo Canelas");
       us.setContrasena("CACA");
        us.setRol("empleado");
       us.setFechaRegistro("2025-01-10");
       db.registrar(us);
       
       //us.setFolio("123");
       //db.desActivar(us);
       
       
       /*
       cot.setNumCotizacion("123");
       cot.setDescripcion("Corolla Toyota 2025");
       cot.setPlazos(36);
       cot.setPorPagoInicial(30);
       cot.setFecha("2025-01-10");
       db.registrar(cot);
       //actualizar
             /* 
       cot.setPrecio(350000); //actualice el precio 
        cot.setNumCotizacion("123");
       cot.setDescripcion("Corolla Toyota 2026"); //actualizar el año
       cot.setPlazos(12); //actualice a 12
       cot.setPorPagoInicial(30);
       cot.setFecha("2025-01-10");
       
       if ( db.registrar(cot) > 0) System.out.println("Se actualizo con exito");
       
       
       //Registrar 
       cot.setPrecio(200000); //actulice el precio
        cot.setNumCotizacion("125");
       cot.setDescripcion("Ford Broco 2025"); // ACTUALIZAR EL AÑO
       cot.setPlazos(24); 
       cot.setPorPagoInicial(35);
       cot.setFecha("2025-01-10");
       
       if ( db.registrar(cot) > 0) System.out.println("Se Registro con exito");
        
       // DesActivar 
       cot.setNumCotizacion("123");
       db.desActivar(cot);
       
       //Activar 
        cot.setNumCotizacion("123");
       db.activar(cot);
       //consultar
       cot.setNumCotizacion("123");
       cot = (Cotizacion) db.consultar(cot);
       
       if(cot.getNumCotizacion().equals("-1"))
           System.out.println("No se encontro registro");
       else cot.imprimir();
       
       
       //Mostrar todos y la cantidad de registros
       
       try{
           //Mostrar la cantidad de registros activos 
           System.out.println("Cantidad de registros " + db.contarReg(0));
           //Mostrar todos los registros
           ResultSet reg= db.todos(0);
           if(!reg.next()) System.out.println("No se encontraron registros activos");
           do{
               System.out.println("________");
               cot.setNumCotizacion(reg.getString("folio"));
               cot.setDescripcion(reg.getString("descripcion"));
               cot.setPrecio(reg.getFloat("precio"));
              cot.setPlazos(reg.getInt("plazos"));
              cot.setPorPagoInicial(reg.getInt("porcentaje"));
              cot.imprimir();
              
           }
           while(reg.next());
       }catch(SQLException e){
        System.err.println("Surgio un error " + e.getMessage());

    }
        */
        
        
    }
 
 
    
    
}
