/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author javie_
 */
import Modelo.Usuario;
import Modelo.UsuarioDB;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;

public class UsuarioDB extends ManejadorDB{

    @Override
    public int crearTabla() {
        this.strConsulta = """
                           CREATE TABLE IF NOT EXISTS Usuario(
                           id_usuario INT AUTO_INCREMENT PRIMARY KEY, 
                               folio VARCHAR(20),
                           nombre_usuario VARCHAR(50), 
                           contraseña VARCHAR(255),
                           rol ENUM("administrador", "empleado"), 
                           fecha_registro DATE,
                               status int default 0) ENGINE=InnoDB;""";
        
        int fila=0;
        
        try{
            if(abrir()){
                
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                fila = this.pstm.executeUpdate(); //esto se cambio
                this.cerrar();
            }
  
        } catch(SQLException e){
            
            System.err.println("Surgio un error al crear la tabla" + e.getMessage());
            fila = -1;
        }
        
        return fila;
        
    }

    @Override
    public int registrar(Object obj) {
        
        
         if(!(obj instanceof Usuario)) return 0;
        
        int fila = 0;
        Usuario u = (Usuario) obj;
        this.strConsulta= "insert into usuario values(null,?,?,?,?,?,?)";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
            this.pstm.setString(1, u.getFolio());
            this.pstm.setString(2, u.getNombreUsuario());
            this.pstm.setString(3, u.getContrasena());
            this.pstm.setString(4, u.getRol());
            this.pstm.setString(5, u.getFechaRegistro());
            this.pstm.setInt(6,0);
          
            
            fila = this.pstm.executeUpdate();
            this.cerrar();
            
        }catch(SQLException e){
            fila= -1;
            System.err.println("Surgio un error al registrar" + e.getMessage());
        }
        return fila;
        
        
    }


public int actualizar(Usuario u) {
    int fila = 0;
    try {
        this.abrir();
        // Consulta con WHERE para identificar el registro a actualizar
        this.strConsulta = "UPDATE Usuario SET  nombre_usuario=?, contraseña=?, rol=?, fecha_registro=? WHERE folio = ? and status=0";
        
        this.pstm = this.conexion.prepareStatement(this.strConsulta);
        
        // Asignación de valores a cada parámetro
        
        this.pstm.setString(1, u.getNombreUsuario());
        this.pstm.setString(2, u.getContrasena());
        this.pstm.setString(3, u.getRol());
        this.pstm.setString(4, u.getFechaRegistro()); 
        this.pstm.setString(5, u.getFolio());
        //this.pstm.setInt(6, 0); // ID del usuario a actualizar
        
        fila = this.pstm.executeUpdate();
        
        this.cerrar(); // Cierra conexión
        
    } catch (SQLException e) {
        fila = -1;
        System.err.println("Surgió un error al actualizar el registro: " + e.getMessage());
    }
    return fila;
}


    @Override
    public int desActivar(Object obj) {
        if(!(obj instanceof Usuario)) return 0;
        
        int fila = 0;
        
        Usuario u = (Usuario) obj;
        this.strConsulta= "update usuario set  status=1 where folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);
    
            this.pstm.setString(1, u.getFolio());
            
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
       
        if(!(obj instanceof Usuario)) return 0;       
        
        Usuario u = (Usuario) obj;
        this.strConsulta= "select * from usuario where status=0 and folio=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setString(1, u.getFolio());
            registros = this.pstm.executeQuery();
            if(registros.next()){
              u.setFolio(registros.getString("folio"));
              u.setNombreUsuario(registros.getString("nombre_usuario"));
              u.setContrasena(registros.getString("contraseña"));
              u.setRol(registros.getString("rol"));
              u.setFechaRegistro(registros.getString("fecha_registro"));
              u.setStatus(registros.getInt("status"));
              
              
              
            }else u = null;
            this.cerrar();
            }catch(SQLException e){
            System.err.println("Surgio un error al consultar el registro " + e.getMessage());
        }
        return u;
        
    }

    @Override
    public ResultSet todos(int status) {
       
          this.strConsulta= "select * from usuario where status=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setInt(1, status);
            
            registros = this.pstm.executeQuery();
                
            //this.cerrar();
            }catch(SQLException e){
            System.err.println("Surgio un error al mostrar todos " + e.getMessage());
        }
        return registros;
        
    }

    @Override
    public int contarReg(int status) {
       
         int cantidad =0;
         
        this.strConsulta= "select count(*)  as cantidad from usuario where  status=?";
        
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
        
        UsuarioDB db = new UsuarioDB();
        ResultSet reg = db.todos(0);
        
        try{
            
            ResultSetMetaData metaData = reg.getMetaData();
            int columnas = metaData.getColumnCount();
            
            for(int i = 1; i <= columnas; i++){
                
                modelo.addColumn(metaData.getColumnLabel(i));
                
            }
            
            while (reg.next()){
                Object[] fila = new Object[columnas];
                for(int i = 1; i <= columnas; i++){
                    fila[i-1] = reg.getObject(i);
                }
                modelo.addRow(fila);
                
            }
           
        } catch(SQLException e){
            
            System.err.println("Surgio un error" + e.getMessage());
            
        }
        return modelo;
        
        
    }

    
    public int activar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int actualizar(Object obj) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int eliminar(String folio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }  
}