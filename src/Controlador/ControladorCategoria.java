/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Categoria;
import Vista.JifCategoria;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Modelo.CategoriaDB;
import java.text.SimpleDateFormat;
import java.util.Date;




/**
 *
 * @author valeria
 */
public class ControladorCategoria implements ActionListener{
    
    public Categoria categoria;
    private JifCategoria vista;
    private CategoriaDB db = new CategoriaDB();
    
        
    
    public ControladorCategoria(Categoria categoria, JifCategoria vista) {
        this.categoria = categoria;
        this.vista = vista;
        // hacer que controlador escuche los componentes
        // de la vista que estan publico (botones)
        vista.btnBorrar.addActionListener(this);
        vista.btnBuscar.addActionListener(this);
        vista.btnCancelar.addActionListener(this);
        vista.btnCerrar.addActionListener(this);
        vista.btnGuardar.addActionListener(this);
        vista.btnLimpiar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);
        
        vista.tblCategoria.setModel(db.mostrarTabla());
        
        deshabilitar();
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public JifCategoria getVista() {
        return vista;
    }

    public void setVista(JifCategoria vista) {
        this.vista = vista;
    }
    // metodos de utileria
    
    private void guardarDatos(){
        categoria.setFolio(vista.txtFolio.getText());
        categoria.setNombre(vista.txtNombre.getText());
        categoria.setDescripcion(vista.txtDescripcion.getText());
               

        /*categoria.setFecha(this.fechaMysql());*/
        
   Date fecha = vista.jdcFecha.getDate();
    if (fecha != null) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
        categoria.setFecha(sdf.format(fecha)); // ✅ Ahora se guarda en el objeto
    } else {
        JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha");
    }

            
        }
    
    private void MostrarDatos()
    {
        vista.txtFolio.setText(String.valueOf(categoria.getFolio()));
        vista.txtNombre.setText(categoria.getNombre());
         vista.txtDescripcion.setText(categoria.getDescripcion());
        //mostrar tabla
        vista.tblCategoria.setModel(db.mostrarTabla());
        // fecha pendiente
        //convertir fecha
        try{
            SimpleDateFormat formato = new SimpleDateFormat("yyy-MM-dd");
            Date fecha = formato.parse(categoria.getFecha());
            vista.jdcFecha.setDate(fecha); // Asignar al JDateChooser
        }catch(Exception e){
            JOptionPane.showMessageDialog(vista, 
                    "Surgio un error al convertir fecha",
                    "Categoria",JOptionPane.ERROR_MESSAGE);
        }  
    }
    
    private boolean cerrarVista(){
    boolean exito = true;
    int opcion = JOptionPane.showConfirmDialog(vista, 
            "Deseas cerrar la vista ?", "Categoria", 
            JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
    
    if (opcion == JOptionPane.YES_OPTION){
        return exito;
    }
    return !exito;
    }
    
  private boolean validar(){
    boolean exito = true;

    if (vista.txtDescripcion.getText().trim().isEmpty()
            || vista.txtFolio.getText().trim().isEmpty()
            || vista.txtNombre.getText().trim().isEmpty()
            || vista.jdcFecha.getDate() == null) { // <- ahora verificamos null
        return false;
    }

    return exito;
}

  
      
    
    private void habilitar(){
        vista.txtFolio.setEnabled(true);
        vista.txtNombre.setEnabled(true);
        vista.txtDescripcion.setEnabled(true);
        vista.jdcFecha.setEnabled(true);
        vista.btnGuardar.setEnabled(true);
          vista.btnCancelar.setEnabled(true);
        vista.btnBorrar.setEnabled(true);
        vista.btnLimpiar.setEnabled(true);
        
    }
    
    private void deshabilitar(){
        vista.txtFolio.setEnabled(!true);
        vista.txtNombre.setEnabled(!true);
        vista.txtDescripcion.setEnabled(!true);
        vista.jdcFecha.setEnabled(!true);
        vista.btnGuardar.setEnabled(!true);
         vista.btnCancelar.setEnabled(!true);
        vista.btnBorrar.setEnabled(!true);
        vista.btnLimpiar.setEnabled(!true);
        
    }
    
    private void limpiar(){
     vista.txtFolio.setText("");
    vista.txtNombre.setText("");
    vista.txtDescripcion.setText("");
    vista.jdcFecha.setDate(null); // borrar fecha

    // Si quieres que después de limpiar el usuario pueda seguir escribiendo:
    vista.txtFolio.setEnabled(true);
    vista.txtNombre.setEnabled(true);
    vista.txtDescripcion.setEnabled(true);
    vista.jdcFecha.setEnabled(true);
    vista.btnGuardar.setEnabled(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() == vista.btnLimpiar){
            limpiar();
        }
        if(e.getSource() == vista.btnCancelar){
            this.limpiar();
            this.deshabilitar();
        }
        if(e.getSource() == vista.btnCerrar){
            if(this.cerrarVista())vista.dispose();
        }
        if(e.getSource() == vista.btnNuevo){
            this.habilitar();
            vista.txtFolio.requestFocus();
        }
        if(e.getSource() == vista.btnGuardar){
            Categoria cot = null;
            
            if(this.validar()){
                this.guardarDatos();
                cot = (Categoria) db.consultar(categoria);
                
                if( cot == null){
                    if( db.registrar(categoria)>0){
                        
                        JOptionPane.showMessageDialog(vista, "Se registro la categoria con folio "
                        +  categoria.getFolio() +
                                " 7500326382017"
                                        + "Con exito", "Categoria",JOptionPane.INFORMATION_MESSAGE);
                        vista.tblCategoria.setModel(db.mostrarTabla());
                    } else JOptionPane.showMessageDialog(vista, "No fue posible guardarse la categoria ",
                            "Categoria", JOptionPane.ERROR_MESSAGE);
                    
                } else{
                    
                    if(JOptionPane.showConfirmDialog(vista, "El folio ya existe " +
                            vista.txtFolio.getText() + "Deseas Actualizar ?", "Categorias",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                        this.guardarDatos();
                        if(db.actualizar(categoria)>0){
                            
                            JOptionPane.showMessageDialog(vista, "Se actualizo la categoria con folio " +
                                    categoria.getFolio() + categoria.getNombre() + 
                                    "Con exito", "Categoria",JOptionPane.INFORMATION_MESSAGE);
                            vista.tblCategoria.setModel(db.mostrarTabla());
                        } else JOptionPane.showMessageDialog(vista, "No fue posible actualizar la categoria ",
                            "Categoria", JOptionPane.ERROR_MESSAGE);
                    }
                }
                this.limpiar();
                this.deshabilitar();
            } else JOptionPane.showMessageDialog(vista, "Falto captar informacion");
            
        }
        
      if (e.getSource() == vista.btnBuscar) {
    String folio = vista.txtFolio.getText().trim();

    if (folio.isEmpty()) {
        JOptionPane.showMessageDialog(vista, "Falta capturar el folio",
                                      "Categoria", JOptionPane.ERROR_MESSAGE);
        vista.txtFolio.requestFocus();
        return;
    }

    Categoria c = new Categoria();
    c.setFolio(folio);

    c = (Categoria) db.consultar(c); // ✅ usar el objeto correcto
    if (c != null) {
        this.categoria = c;           // ✅ guardar resultado en el atributo
        MostrarDatos();               // ✅ llenar la vista con la info
        vista.btnBorrar.setEnabled(true);
    } else {
        JOptionPane.showMessageDialog(vista,
                                      "No se encontró la categoría con folio: " + folio,
                                      "Categoria", JOptionPane.INFORMATION_MESSAGE);
    }
}           
            
            
            
            
        
      if (e.getSource() == vista.btnBorrar) {
    String folio = vista.txtFolio.getText().trim();
    if (folio.isEmpty()) {
        JOptionPane.showMessageDialog(vista, "Escribe/selecciona un folio para borrar");
        return;
    }
    categoria.setFolio(folio); // <- clave

    if (JOptionPane.showConfirmDialog(
            vista, "Desea deshabilitar el folio " + folio + "?",
            "Categoria", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE
        ) == JOptionPane.YES_OPTION) {

        int filas = db.desActivar(categoria);
        if (filas > 0) {
            JOptionPane.showMessageDialog(vista, "Folio " + folio + " deshabilitado.");
            vista.tblCategoria.setModel(db.mostrarTabla()); // refrescar
            limpiar();
        } else {
            JOptionPane.showMessageDialog(vista, "No se encontró el folio " + folio,
                                          "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    
        
    }
        
    }   
        
        
        
        
    
    private String fechaMysql(){
        String fec = null;
        Date fechaSeleccionada = vista.jdcFecha.getDate();
        
        if(fechaSeleccionada != null){
            SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");
            fec = formato.format(fechaSeleccionada);
        }
        else JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha",
                "Cotizacion", JOptionPane.INFORMATION_MESSAGE);
        return fec;
    }

    private Categoria Categoria() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
}

