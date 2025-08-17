/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Modelo;
import Modelo.Categoria;
import Modelo.CategoriaDB;

/**
 *
 * @author oscar
 */
import java.sql.*;
public class TestCategoriaDB {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       //Generacion de objetos
       CategoriaDB db = new CategoriaDB();
       Categoria c = new Categoria();
       
       //crear la tabla 
       db.crearTabla();
       System.out.println("Se creo la tabla");
       
  
    }
}