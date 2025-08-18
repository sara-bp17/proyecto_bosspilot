package Controlador;

import Modelo.Proveedor;
import Modelo.ProveedorDB;
import Vista.JifProveedor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ControladorProveedor implements ActionListener {
    
    private Proveedor proveedor;
    private JifProveedor vista;
    private ProveedorDB db = new ProveedorDB();

    public ControladorProveedor(Proveedor proveedor, JifProveedor vista) {
        this.proveedor = proveedor;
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
        
        vista.tblProveedor.setModel(db.mostrarTabla());
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public JifProveedor getVista() {
        return vista;
    }

    public void setVista(JifProveedor vista) {
        this.vista = vista;
    }
    // metodos de utileria
    
    private void guardarDatos(){
        proveedor.setFolio(vista.txtFolio.getText());
        proveedor.setNombre(vista.txtNombre.getText());
        proveedor.setDireccion(vista.txtDireccion.getText());
        proveedor.setTelefono(vista.txtTelefono.getText());
        proveedor.setCorreoElectronico(vista.txtCorreo.getText());
        proveedor.setFechaProveedor(this.fechaMysql());
        
  
    }
    
    private void mostrarDatos(){
    vista.txtFolio.setText(proveedor.getFolio());
    vista.txtNombre.setText(proveedor.getNombre());
    vista.txtDireccion.setText(proveedor.getDireccion());
    vista.txtTelefono.setText(proveedor.getTelefono());
    vista.txtCorreo.setText(proveedor.getCorreoElectronico());
        //convertir fecha
        try{
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            Date fecha = formato.parse(proveedor.getFechaProveedor());
            vista.jdcFecha.setDate(fecha); // Asignar al JDateChooser
        }catch(Exception e){
            JOptionPane.showMessageDialog(vista, 
                    "Surgio un error al convertir fecha",
                    "Proveedor",JOptionPane.ERROR_MESSAGE);
        }
        //mostrar tabla
        vista.tblProveedor.setModel(db.mostrarTabla());
    }
    
    private boolean cerrarVista(){
    boolean exito = true;
    int opcion = JOptionPane.showConfirmDialog(vista, 
            " ¿Deseas cerrar la vista ?", "Proveedor", 
            JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
    
    if (opcion == JOptionPane.YES_OPTION){
        return exito;
    }
    return !exito;
    }
    
    private boolean validar(){
        boolean exito = true;
        if(vista.txtNombre.getText().equals("")
                || vista.txtFolio.getText().equals("")
                || vista.txtTelefono.getText().equals("")
                || vista.txtDireccion.getText().equals("")
                || vista.txtCorreo.getText().equals("")
                || vista.jdcFecha.getDate().equals("")){
            return !exito;
        }
        return exito;
    }
    private void habilitar(){
     
        vista.txtFolio.setEnabled(true);
        vista.txtNombre.setEnabled(true);
        vista.txtTelefono.setEnabled(true);
        vista.txtDireccion.setEnabled(true);
        vista.txtCorreo.setEnabled(true);
        vista.btnGuardar.setEnabled(true);
    }
    
    private void deshabilitar(){
         vista.txtFolio.setEnabled(!true);
        vista.txtNombre.setEnabled(!true);
        vista.txtTelefono.setEnabled(!true);
        vista.txtDireccion.setEnabled(!true);
        vista.txtCorreo.setEnabled(!true);
        vista.btnGuardar.setEnabled(!true);
    }
    
    private void limpiar(){
     vista.txtFolio.setText("");
        vista.txtNombre.setText("");
        vista.txtTelefono.setText("");
        vista.txtDireccion.setText("");
        vista.txtCorreo.setText("");
    //vista.jDateChooser1.setDate(new Date());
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
            Proveedor pro = null;
            
            if(this.validar()){
                this.guardarDatos();
                pro = (Proveedor) db.consultar(proveedor);
                
                if( pro == null){
                    if( db.registrar(proveedor)>0){
                        
                        JOptionPane.showMessageDialog(vista, "Se registro al proveedor con folio "
                        + proveedor.getFolio()+
                                "Con exito", "Proveedor",JOptionPane.INFORMATION_MESSAGE);
                        vista.tblProveedor.setModel(db.mostrarTabla());
                    } else JOptionPane.showMessageDialog(vista, "No fue posible guardarse al proveedor ",
                            "Proveedor", JOptionPane.ERROR_MESSAGE);
                    
                } else{
                    
                    if(JOptionPane.showConfirmDialog(vista, "El folio ya existe " +
                            vista.txtFolio.getText() + " ¿Deseas Actualizar ?", "Proveedor",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION)
                    {
                        this.guardarDatos();
                        if(db.actualizar(proveedor)>0){
                            
                            JOptionPane.showMessageDialog(vista, "Se actualizo la proveedor con folio " +
                                    proveedor.getFolio()+ proveedor.getNombre()+ 
                                    " Con exito", "Proveedor",JOptionPane.INFORMATION_MESSAGE);
                            vista.tblProveedor.setModel(db.mostrarTabla());
                        } else 
                            JOptionPane.showMessageDialog(vista, "No fue posible actualizar al proveedor",
                            "Proveedor", JOptionPane.ERROR_MESSAGE);
                    }
                }
                this.limpiar();
                this.deshabilitar();
            } else JOptionPane.showMessageDialog(vista, "Falto captar informacion");
            
        }
        
        if(e.getSource()==vista.btnBuscar){
            //validar
            if(vista.txtFolio.getText().equals("")){
                JOptionPane.showMessageDialog(vista, "Falto capturar el folio ",
                        "Proveedor",JOptionPane.ERROR_MESSAGE);
                vista.txtFolio.requestFocus();
            }
        
        else{
                proveedor = new Proveedor();
                
               proveedor.setFolio(vista.txtFolio.getText());
               proveedor = (Proveedor) db.consultar(proveedor);
                
                if(proveedor!=null){
                    this.mostrarDatos();
                    vista.btnBuscar.setEnabled(true);
                    vista.btnBorrar.setEnabled(true);
                }
                
                else JOptionPane.showMessageDialog(vista,
                        "No se encontro al proveedor con folio: " + vista.txtFolio.getText(),
                        "Proveedor", JOptionPane.INFORMATION_MESSAGE);
            }
        
        }
         //aca va el boton borrar
        if(e.getSource()==vista.btnBorrar){
            if(JOptionPane.showConfirmDialog(vista, "¿Desea deshabilitar el folio? "
            + proveedor.getFolio(), "Proveedor",JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                db.desActivar(proveedor);
                vista.tblProveedor.setModel(db.mostrarTabla());
                this.limpiar();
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
                "Proveedor", JOptionPane.INFORMATION_MESSAGE);
        return fec;
    }

}
    
    
