/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Modelo;
import Modelo.Proveedor;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Sarab
 */


public class ProveedorDB extends ManejadorDB
{

    public ProveedorDB() {
    }

    @Override
    public int crearTabla() {
        this.strConsulta = "CREATE TABLE IF NOT EXISTS Proveedor(" +
        "id_proveedor INT AUTO_INCREMENT PRIMARY KEY, " +  
        "folio VARCHAR(20) NOT NULL UNIQUE," +
        "nombre VARCHAR(150), " +
        "direccion TEXT, " +
        "telefono VARCHAR(20)," +
        "correo_electronico VARCHAR(100)," +
        "fecha_proveedor date," +
        "status int default 0) ENGINE=InnoDB;";
        int fila = 0;
        try{
            if(abrir()){
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                
                fila = this.pstm.executeUpdate();
                this.cerrar();
                
            }
            
        }catch(SQLException e){
            
            System.err.println("Surgio un error al crear la tabla " + e.getMessage());
            fila = -1;
        }
        return fila;
        
        
        
    }

    @Override
    public int registrar(Object obj) {
        
        if(!(obj instanceof Proveedor)) return 0;
        
        int fila = 0;
        //preguntar si es un objeto de la clase cotizacion en caso de que no sea no hara nada 
        //preguntar si la instancia obj 
        Proveedor p = (Proveedor) obj;
        this.strConsulta= "insert into Proveedor values(null, ?,?,?,?,?,?,?)";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, p.getFolio());
            this.pstm.setString(2, p.getNombre());
            this.pstm.setString(3, p.getTelefono());
            this.pstm.setString(4, p.getDireccion());
            this.pstm.setString(5, p.getCorreoElectronico());
            this.pstm.setString(6, p.getFechaProveedor());
            this.pstm.setInt(7, 0);
            
            fila = this.pstm.executeUpdate();
            this.cerrar();
            
        }catch(SQLException e){
            fila= -1;
            System.err.println("Surgio un error al registrar" + e.getMessage());
        }
        return fila;
    }
        
        
        
        
   

    @Override
    public int actualizar(Object obj) {
         if(!(obj instanceof Proveedor)) return 0;
        
        int fila = 0;
        
        Proveedor p = (Proveedor) obj;
        this.strConsulta= "update Proveedor set  nombre=?, direccion=?, telefono=?,  correo_electronico=?, fecha_proveedor =? where folio=? and status=0";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, p.getNombre());
            this.pstm.setString(2, p.getDireccion());
            this.pstm.setString(3, p.getTelefono());
            this.pstm.setString(4, p.getCorreoElectronico());
            this.pstm.setString(5, p.getFechaProveedor());
            this.pstm.setString(6, p.getFolio());
            
            fila = this.pstm.executeUpdate();
            this.cerrar();
            
        }catch(SQLException e){
            fila= -1;
            System.err.println("Surgio un error al actualizar el registro" + e.getMessage());
        }
        return fila;
    }

    @Override
    public int activar(Object obj) {
        if(!(obj instanceof Proveedor)) return 0;
        
        int fila = 0;
        
        Proveedor p = (Proveedor) obj;
        this.strConsulta= "update Proveedor set  status=0 where folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, p.getFolio());
            
            fila = this.pstm.executeUpdate();
            this.cerrar();
            
        }catch(SQLException e){
            fila= -1;
            System.err.println("Surgio un error al activar el registro" + e.getMessage());
        }
        return fila;
        
        
    }

    @Override
    public int desActivar(Object obj) {
        if(!(obj instanceof Proveedor)) return 0;
        
        int fila = 0;
        
        Proveedor p = (Proveedor) obj;
        this.strConsulta= "update Proveedor set  status=1 where folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, p.getFolio());
            
            fila = this.pstm.executeUpdate();
            this.cerrar();
            
        }catch(SQLException e){
            fila= -1;
            System.err.println("Surgio un error al desactivar el registro" + e.getMessage());
        }
        return fila;
        
        
        
        
    }

    @Override
    public Object consultar(Object obj) {
        if(!(obj instanceof Proveedor)) return 0;       
        
        Proveedor p = (Proveedor) obj;
        this.strConsulta= "select * from Proveedor where  status=0 and folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setString(1, p.getFolio());
            registros = this.pstm.executeQuery();
            if(registros.next()){
              p.setNombre(registros.getString("nombre"));
              p.setDireccion(registros.getString("direccion"));
              p.setTelefono(registros.getString("telefono"));
              p.setFechaProveedor(registros.getString("fecha_proveedor"));
              p.setCorreoElectronico(registros.getString("correo_electronico"));
              
            }else p =null;                                       //setNumCotizacion("-1"); esto se modifico
            this.cerrar();
            }catch(SQLException e){
            System.err.println("Surgio un error al consultar el registro" + e.getMessage());
        }
        return p;
        
        
        
        
    }

    @Override
    public ResultSet todos(int status) {
        
        this.strConsulta= "select * from Proveedor where  status=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setInt(1, status);
            
            registros = this.pstm.executeQuery();
                
            //this.cerrar();
            }catch(SQLException e){
            System.err.println("Surgio un error al mostrar todos" + e.getMessage());
        }
        return registros;
        
        
        
    }

    @Override
    public int contarReg(int status) {
         int cantidad =0;
         
        this.strConsulta= "select count(*)  as cantidad from Proveedor where  status=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setInt(1, status);
            
            registros = this.pstm.executeQuery();
            if(registros.next()) cantidad = registros.getInt("cantidad");
             
           
            }catch(SQLException e){
            System.err.println("Surgio un error al contar" + e.getMessage());
        }
        return cantidad;
        
        
        
    }
    public DefaultTableModel mostrarTabla(){
        DefaultTableModel modelo = new DefaultTableModel();
        
        ProveedorDB db = new ProveedorDB();
        ResultSet  reg = db.todos(0);
        
        try{
            // obtener los campos de la tabla
            ResultSetMetaData metaData = reg.getMetaData();
            int columnas = metaData.getColumnCount();
            // Agregar columnas 
            for( int i=1; i<= columnas; i++){
                modelo.addColumn(metaData.getColumnLabel(i));
            }
            while(reg.next()){
                Object[] fila = new  Object[columnas];
                for(int i=1; i<= columnas; i++){
                    fila[i - 1] = reg.getObject(i);
                }
                modelo.addRow(fila); //agregar los registros 
            }
            
        } catch(SQLException e){
            System.err.println("Surgio un error" + e.getMessage());
        }
        
        return modelo;
    }

    @Override
    public int eliminar(String folio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
}
