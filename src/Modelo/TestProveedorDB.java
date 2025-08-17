/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Modelo; // CAMBIO: aseguramos que coincida con la carpeta/paquete real

import Modelo.Proveedor;
import Modelo.ProveedorDB;

public class TestProveedorDB {

    public static void main(String[] args) {
        
        ProveedorDB pdb = new ProveedorDB();
        // CAMBIO: Crear la tabla al inicio
        pdb.crearTabla();
        // Insertar un proveedor de prueba
        Proveedor p = new Proveedor();
        p.setFolio("F001");
        p.setNombre("Proveedor Demo");
        p.setDireccion("Calle Falsa 123");
        p.setTelefono("555-1234");
        p.setCorreoElectronico("demo@correo.com");
        p.setFechaProveedor("2025-08-14");
        p.setStatus(0);

        pdb.registrar(p);
        // Contar registros activos
        int activos = pdb.contarReg(0);
        System.out.println("Proveedores activos: " + activos);

        // Borrado lógico
        pdb.eliminar("F001");

        int activosDespues = pdb.contarReg(0);
        System.out.println("Proveedores activos después de eliminar: " + activosDespues);
    }
}
