package Modelo;

import java.sql.*;
import javax.swing.table.DefaultTableModel;

import Modelo.Productos;


public class ProductosDB extends ManejadorDB {

    public ProductosDB() {}

    @Override
    public int crearTabla() {
        this.strConsulta = "CREATE TABLE IF NOT EXISTS Productos(" +
                "id_producto INT AUTO_INCREMENT PRIMARY KEY," +
                "folio VARCHAR(20) NOT NULL UNIQUE, " +
                "nombre VARCHAR(100), " +
                "descripcion TEXT, " +
                "precio_unitario DECIMAL(10,2), " +
                "stock_actual INT, " +
                "fecha_producto DATE, " +
                "status INT DEFAULT 0" +
                ") ENGINE=InnoDB;";

        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.executeUpdate();
                this.cerrar();
                return 1;
            }
        } catch (SQLException e) {
            System.err.println("Error al crear la tabla: " + e.getMessage());
            return -1;
        }
        return 0;
    }

    @Override
    public int registrar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        Productos pro = (Productos) obj;

        this.strConsulta = "INSERT INTO Productos (id_producto, folio, nombre, descripcion, precio_unitario, stock_actual, fecha_producto, status) " +
                           "VALUES (NULL ,?, ?, ?, ?, ?, ?, ?)";

        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, pro.getFolio());
                this.pstm.setString(2, pro.getNombre());
                this.pstm.setString(3, pro.getDescripcion());
                this.pstm.setFloat(4, pro.getPrecioUnitario());
                this.pstm.setInt(5, pro.getStockActual());
                this.pstm.setString(6, pro.getFecha());
                this.pstm.setInt(7, 0);
                int fila = this.pstm.executeUpdate();
                this.cerrar();
                return fila;
            }
        } catch (SQLException e) {
            System.err.println("Error al registrar el producto: " + e.getMessage());
            return -1;
        }
        return 0;
    }

    @Override
    public int actualizar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        Productos pro = (Productos) obj;

        this.strConsulta = "UPDATE Productos SET nombre=?, descripcion=?, precio_unitario=?, stock_actual=?, fecha_producto=?, status=? WHERE folio=? ";
//this.abrir();
        try {
            if (this.abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, pro.getNombre());
                this.pstm.setString(2, pro.getDescripcion());
                this.pstm.setFloat(3, pro.getPrecioUnitario());
                this.pstm.setInt(4, pro.getStockActual());
                this.pstm.setString(5, pro.getFecha());
                this.pstm.setInt(6,0);
                this.pstm.setString(7, pro.getFolio());
                
                int fila = this.pstm.executeUpdate();
                this.cerrar();
                return fila;
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar el producto: " + e.getMessage());
            return -1;
        }
        return 0;
    }

    @Override
    public int eliminar(String folio) {
        this.strConsulta = "DELETE FROM Productos WHERE folio=?";

        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, folio);
                int fila = this.pstm.executeUpdate();
                this.cerrar();
                return fila;
            }
        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto: " + e.getMessage());
            return -1;
        }
        return 0;
    }

    @Override
    public int activar(Object obj) {
        if (!(obj instanceof String))return 0;
        String folio = (String) obj;
        this.strConsulta = "UPDATE Productos SET status=0 WHERE folio=?";

        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, folio);
                int fila = this.pstm.executeUpdate();
                this.cerrar();
                return fila;
            }
        } catch (SQLException e) {
            System.err.println("Error al activar el producto: " + e.getMessage());
            return -1;
        }
        return 0;
    }

    @Override
    public int desActivar(Object obj) {
        if (!(obj instanceof Productos)) return 0;
        Productos pro = (Productos) obj;

        this.strConsulta = "UPDATE Productos SET status=1 WHERE folio=?";

        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, pro.getFolio());
                int fila = this.pstm.executeUpdate();
                this.cerrar();
                return fila;
            }
        } catch (SQLException e) {
            System.err.println("Error al desactivar el producto: " + e.getMessage());
            return -1;
        }
        return 0;
    }

    @Override
    public Object consultar(Object obj) {
        if (!(obj instanceof Productos)) return null;
        Productos pro = (Productos) obj;

        this.strConsulta = "SELECT folio, nombre, descripcion, precio_unitario, stock_actual, fecha_producto " +
                           "FROM Productos WHERE status=0 AND folio=?";

        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, pro.getFolio());
                registros = this.pstm.executeQuery();
                if (registros.next()) {
                    pro.setNombre(registros.getString("nombre"));
                    pro.setDescripcion(registros.getString("descripcion"));
                    pro.setPrecioUnitario(registros.getFloat("precio_unitario"));
                    pro.setStockActual(registros.getInt("stock_actual"));
                    pro.setFecha(registros.getString("fecha_producto"));
                } else {
                    pro = null;
                }
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar el producto: " + e.getMessage());
        }
        return pro;
    }

    public Productos consultarSinStatus(String folio) {
        Productos pro = null;
        this.strConsulta = "SELECT folio, nombre, descripcion, precio_unitario, stock_actual, fecha_producto " +
                           "FROM Productos WHERE folio=?";
        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setString(1, folio);
                registros = this.pstm.executeQuery();
                if (registros.next()) {
                    pro = new Productos();
                    pro.setFolio(registros.getString("folio"));
                    pro.setNombre(registros.getString("nombre"));
                    pro.setDescripcion(registros.getString("descripcion"));
                    pro.setPrecioUnitario(registros.getFloat("precio_unitario"));
                    pro.setStockActual(registros.getInt("stock_actual"));
                    pro.setFecha(registros.getString("fecha_producto"));
                }
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar el producto: " + e.getMessage());
        }
        return pro;
    }

    @Override
    public int contarReg(int status) {
        int cantidad = 0;
        this.strConsulta = "SELECT COUNT(*) AS cantidad FROM Productos WHERE status=?";
        try {
            if (abrir()) {
                this.pstm = this.conexion.prepareStatement(this.strConsulta);
                this.pstm.setInt(1, status);
                registros = this.pstm.executeQuery();
                if (registros.next()) cantidad = registros.getInt("cantidad");
                this.cerrar();
            }
        } catch (SQLException e) {
            System.err.println("Error al contar productos: " + e.getMessage());
        }
        return cantidad;
    }
    
@Override
    public ResultSet todos(int status) {
        
        this.strConsulta= "select * from productos where  status=?";
        
        this.abrir();
        try{
            this.pstm = this.conexion.prepareStatement(this.strConsulta);    
            this.pstm.setInt(1, status);
            
            registros = this.pstm.executeQuery();
                
            //this.cerrar();
            }catch(SQLException e){
            System.err.println("Surgio un error al mostrar todos los productos" + e.getMessage());
        }
        return registros;
    }
    
   @Override
public javax.swing.table.DefaultTableModel mostrarTabla() {
    DefaultTableModel modelo = new DefaultTableModel();
    ProductosDB pdb = new ProductosDB();
    ResultSet reg = pdb.todos(0); // Asegúrate que tabla existe

    if (reg == null) return modelo;

    try {
        ResultSetMetaData metaData = reg.getMetaData();
        int columnas = metaData.getColumnCount();

        for (int i = 1; i <= columnas; i++) {
            modelo.addColumn(metaData.getColumnLabel(i));
        }

        while (reg.next()) {
            Object[] fila = new Object[columnas];
            for (int i = 1; i <= columnas; i++) {
                fila[i - 1] = reg.getObject(i);
            }
            modelo.addRow(fila);
        }
    } catch (SQLException e) {
        System.err.println("Error al mostrar productos: " + e.getMessage());
    } finally {
        cerrar(); // Cierra recursos
    }

    return modelo;
}

}
