/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * ManejadorDB: clase base para manejar la conexión.
 */
public abstract class ManejadorDB {
    protected Connection conexion = null;
    protected PreparedStatement pstm = null;
    protected ResultSet registros = null;
    protected String strConsulta = "";

    // Datos de conexión
    final static String IP_SERVER = "localhost";
    final static String USER = "root";
    final static String PASSWORD = "1234";  // CONTRASEÑA
    final static String DATABASE = "sistema_bosspilot";
    final static String URL = "jdbc:mysql://" + IP_SERVER + ":3306/" + DATABASE + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"; // CAMBIO: añadí parámetros de conexión modernos

    // Métodos abstractos de persistencia
    public abstract int crearTabla();
    public abstract int registrar(Object obj);
    public abstract int actualizar(Object obj);
    public abstract int eliminar(String folio);
    public abstract int activar(Object obj);
    public abstract int desActivar(Object obj);
    
  
    public abstract javax.swing.table.DefaultTableModel mostrarTabla();
    
    //metodos de proyeccion
    
    public abstract Object consultar(Object obj);
    public abstract ResultSet  todos(int status);
    public abstract int contarReg(int status);

    /**
     * Abre la conexión. Si la BD no existe, la crea.
     */
    public boolean abrir(){
        try{
            // CAMBIO: cargar explícitamente el driver para mayor compatibilidad
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            System.err.println("No se encontró el driver de MySQL: " + e.getMessage());
            return false;
        }

        try{
            if(conexion == null || conexion.isClosed()){
                try{
                    conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                    return true;
                }catch(SQLException exDb){
                    // CAMBIO: si la BD no existe, intentamos crearla
                    if(exDb.getMessage() != null && exDb.getMessage().toLowerCase().contains("unknown database")){
                        try(Connection tmp = DriverManager.getConnection("jdbc:mysql://" + IP_SERVER + ":3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC", USER, PASSWORD);
                            Statement st = tmp.createStatement()){
                            st.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DATABASE + " DEFAULT CHARACTER SET utf8mb4");
                        }catch(SQLException ce){
                            System.err.println("No se pudo crear la base de datos: " + ce.getMessage());
                            return false;
                        }
                        // Reintentar conexión ya con la BD creada
                        conexion = DriverManager.getConnection(URL, USER, PASSWORD);
                        return true;
                    }else{
                        System.err.println("Error de conexión: " + exDb.getMessage());
                        return false;
                    }
                }
            }
            return true;
        }catch(SQLException e){
            System.err.println("Error al abrir conexión: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cierra recursos abiertos de JDBC.
     */
    public boolean cerrar(){
        try{
            if(registros != null && !registros.isClosed()) registros.close();
            if(pstm != null && !pstm.isClosed()) pstm.close();
            if(conexion != null && !conexion.isClosed()) conexion.close();
            return true;
        }catch(SQLException e){
            System.err.println("Error al cerrar recursos: " + e.getMessage());
            return false;
        }finally{
            registros = null;
            pstm = null;
            conexion = null;
        }
    }
}
