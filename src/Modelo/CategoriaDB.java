/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author vale
 */
public class CategoriaDB extends ManejadorDB {
    public CategoriaDB() {
        
    }

    @Override
    public int crearTabla() {
        this.strConsulta = "CREATE TABLE IF NOT EXISTS Categoria" + "(id_categoria INT PRIMARY KEY AUTO_INCREMENT, folio VARCHAR(20),"
                + " nombre VARCHAR(100), descripcion varchar(100), " + "fecha DATE, status INT DEFAULT 0); ";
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
        
        if(!(obj instanceof Categoria)) return 0;
        
        int fila = 0;
        //preguntar si es un objeto de la clase cotizacion en caso de que no sea no hara nada 
        //preguntar si la instancia obj 
        Categoria c = (Categoria) obj;
        this.strConsulta= "insert into Categoria values(null, ?,?,?,?,?)";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, c.getFolio());
            this.pstm.setString(2, c.getNombre());
            this.pstm.setString(3, c.getDescripcion());
            this.pstm.setString(4, c.getFecha());
            this.pstm.setInt(5, 0);
            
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
         if(!(obj instanceof Categoria)) return 0;
        
        int fila = 0;
        
        Categoria c = (Categoria) obj;
        this.strConsulta= "update Categoria set  folio= ?, nombre=?,  descripcion=? where fecha=? and status=0";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, c.getFolio());
            this.pstm.setString(2, c.getNombre());
            this.pstm.setString(3, c.getDescripcion());
            this.pstm.setString(4, c.getFecha());
            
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
        if(!(obj instanceof Categoria)) return 0;
        
        int fila = 0;
        
        Categoria c = (Categoria) obj;
        this.strConsulta= "update Categoria set  status=0 where folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, c.getFolio());
            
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
        if(!(obj instanceof Categoria)) return 0;
        
        int fila = 0;
        
        Categoria c = (Categoria) obj;
        this.strConsulta= "update Categoria set  status=1 where folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, c.getFolio());
            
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
        if(!(obj instanceof Categoria)) return 0;       
        
        Categoria c = (Categoria) obj;
        this.strConsulta= "select * from Categoria where  status=0 and folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setString(1, c.getFolio());
            registros = this.pstm.executeQuery();
            if(registros.next()){
              c.setFolio(registros.getString("folio"));
              c.setNombre(registros.getString("nombre"));
              c.setDescripcion(registros.getString("descripcion"));
              c.setFecha(registros.getString("fecha"));
              
            }else c=null;
            this.cerrar();
            }catch(SQLException e){
            System.err.println("Surgio un error al consultar el registro" + e.getMessage());
        }
        return c;
        
        
        
        
    }

    @Override
    public ResultSet todos(int status) {
        
        this.strConsulta= "select * from Categoria where  status=?";
        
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
         
        this.strConsulta= "select count(*)  as cantidad from Categoria where  status=?";
        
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
        DefaultTableModel modelo= new DefaultTableModel();
        
        CategoriaDB db =new CategoriaDB();
        ResultSet reg =db.todos(0);
        
        try{
            //obtener los campos de la tabla
            ResultSetMetaData metaData=reg.getMetaData();
            int columnas=metaData.getColumnCount();
            
            
            //agregar columnas
            for(int i=1; i<=columnas; i++){
                modelo.addColumn(metaData.getColumnLabel(i));
            }
            
            while(reg.next()){
                Object[] fila=new Object[columnas];
                for(int i=1; i<=columnas; i++){
                    fila[i-1]=reg.getObject(i);
                }
                modelo.addRow(fila); //agregar los registros
                
            }
            
        }catch(SQLException e){
            System.err.println("Surgio un error"+e.getMessage());
        }
        
        return modelo;
        
    }

    @Override
    public int eliminar(String folio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
    public int activar(String folio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
  
    
    
    
    
    
    
    
    
    
    
    
    
    
}
