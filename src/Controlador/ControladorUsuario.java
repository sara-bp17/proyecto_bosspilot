/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.Usuario;
import Modelo.UsuarioDB;
import Vista.JifUsuario;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;


/**
 *
 * @author javie_
 */
public class ControladorUsuario implements ActionListener{
    
    
    private Usuario usuario;
    private JifUsuario vista;
    private UsuarioDB db = new UsuarioDB();

    public ControladorUsuario(Usuario usuario, JifUsuario vista) {
        this.usuario = usuario;
        this.vista = vista;
        // hacer que el controlador escuche los componentes de la vista que estan publicos (botones)
        vista.btnBorrar.addActionListener(this);
        vista.btnBuscar.addActionListener(this);
        vista.btnCancelar.addActionListener(this);
        vista.btnCerrar.addActionListener(this);
        vista.btnGuardar.addActionListener(this);
        vista.btnLimpiar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);
        
        vista.tblUsuario.setModel(db.mostrarTabla());
                
        
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setCotizacion(Usuario cotizacion) {
        this.usuario = cotizacion;
    }

    public JifUsuario getVista() {
        return vista;
    }

    public void setVista(JifUsuario vista) {
        this.vista = vista;
    }
    
    //metodos de utileria
    
    private void guardarDatos(){
        usuario.setFolio((vista.txtFolio.getText()));
        usuario.setNombreUsuario(vista.txtNombre.getText());
        usuario.setRol((String)vista.cmbRol.getSelectedItem());
        usuario.setContrasena(vista.txtContraseña.getText());
        usuario.setFechaRegistro(this.fechaMysql());
       
    }
    
    private void mostrarDatos(){
        int index =-1;
        
        
         vista.txtFolio.setText((usuario.getFolio()));
        vista.txtNombre.setText(usuario.getNombreUsuario());
        vista.txtContraseña.setText(usuario.getContrasena());
        vista.cmbRol.setSelectedIndex(index);

       switch(usuario.getRol()){
            case "empleado": index=0; break;
            case "administrador": index=1; break;  
        }
        vista.cmbRol.setSelectedIndex(index);
        
        try{
            SimpleDateFormat formato = new SimpleDateFormat("yyy-MM-dd");
            Date fecha = formato.parse(usuario.getFechaRegistro());
            vista.jdcFecha.setDate(fecha);       
        } catch(Exception e){
            JOptionPane.showMessageDialog(vista, "Surgio un error al convertir la fecha ", "Usuario", JOptionPane.ERROR_MESSAGE);    
        }
        vista.tblUsuario.setModel(db.mostrarTabla());
    }
    
    
    private boolean cerrarVista(){
        boolean exito = true;
        
        int opcion = JOptionPane.showConfirmDialog(vista, "¿Deseas cerrar la vista?",
                "Usuario", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if(opcion==JOptionPane.YES_OPTION){
            
            
            return exito;
        }
        
        
        return !exito;
    }
    
    private boolean validar(){
        boolean exito = true;
        if(vista.txtFolio.getText().equals("") 
                || vista.txtNombre.getText().equals("") 
                || vista.txtContraseña.getText().equals("") 
                || vista.jdcFecha.getDate()==null){
            
            
            return !exito;
        }
        
        return exito;
    }
    
    private void deshabilitar(){
        vista.txtFolio.setEnabled(!true);
        vista.txtNombre.setEnabled(!true);
        vista.txtContraseña.setEnabled(!true);
        vista.cmbRol.setEnabled(!true);
        vista.btnGuardar.setEnabled(!true);
        
        
    }
    
    
    private void habilitar(){
        vista.txtFolio.setEnabled(true);
        vista.txtNombre.setEnabled(true);
        vista.txtContraseña.setEnabled(true);
        vista.cmbRol.setEnabled(true);
        vista.btnGuardar.setEnabled(true);
        
        
    }
    
    
    private void limpiar(){
    vista.txtFolio.setText("");
    vista.txtNombre.setText("");
    vista.txtContraseña.setText("");
    vista.cmbRol.setSelectedIndex(0);
   
    // vista.jdcFecha.setDate(new Date());
    
}
    

    @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource()== vista.btnLimpiar){
            
            limpiar();
            
        }
        
        if(e.getSource()==vista.btnCancelar){
            this.limpiar();
            this.deshabilitar();
        }
        
        
        if(e.getSource()==vista.btnCerrar){
            
            if(this.cerrarVista())vista.dispose();
        }
        
        if(e.getSource()==vista.btnNuevo){
            this.habilitar();
            vista.txtFolio.requestFocus();
        }
        
        
        
        if(e.getSource()==vista.btnBuscar){
            //Validar
            if(vista.txtFolio.getText().equals("")){
                JOptionPane.showMessageDialog(vista, "Falto capturar el folio", "Usuario",
                        JOptionPane.ERROR_MESSAGE);
                vista.txtFolio.requestFocus();
 
            }
            else{
                
                usuario = new Usuario();
                usuario.setFolio(vista.txtFolio.getText());
                usuario = (Usuario) db.consultar(usuario);
                
                if(usuario !=null){
                    this.mostrarDatos();
                    vista.btnGuardar.setEnabled(true);
                    vista.btnBorrar.setEnabled(true);
                    
                    
                }else{
                    
                    JOptionPane.showMessageDialog(vista, "No se encontro el usuario con el folio" ,
                             "Usuario", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                
                
            }
             }
            
            if(e.getSource()==vista.btnBorrar){
                
                if(JOptionPane.showConfirmDialog(vista, "Desea deshabilitar el folio" + usuario.getFolio(),"Usuario",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION){
                    db.desActivar(usuario);
                    vista.tblUsuario.setModel(db.mostrarTabla());
                    this.limpiar();
                    
                }
                
                
                
            }
            
            if(e.getSource()==vista.btnGuardar){
                
                 Usuario cot = null;
            
            if(this.validar()){
                this.guardarDatos();
                cot = (Usuario) db.consultar(usuario);
                
                if( cot == null){
                    if( db.registrar(usuario)>0){
                        
                        JOptionPane.showMessageDialog(vista, "Se registro el usuario con folio "
                        + usuario.getFolio() +
                                "Con exito", "Usuario",JOptionPane.INFORMATION_MESSAGE);
                        vista.tblUsuario.setModel(db.mostrarTabla());
                    } else JOptionPane.showMessageDialog(vista, "No fue posible guardarse el usuario ",
                            "Usuario", JOptionPane.ERROR_MESSAGE);
                    
                } else{
                    
                    if(JOptionPane.showConfirmDialog(vista, "El folio ya existe " +
                            vista.txtFolio.getText() + "Deseas Actualizar ?", "Usuario",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                        
                        this.guardarDatos();
                        if(db.actualizar(usuario)>0){
                            
                            JOptionPane.showMessageDialog(vista, "Se actualizo el usuario con folio " +
                                    usuario.getFolio() + usuario.getNombreUsuario() + 
                                    "Con exito", "Usuario",JOptionPane.INFORMATION_MESSAGE);
                            vista.tblUsuario.setModel(db.mostrarTabla());
                        } else JOptionPane.showMessageDialog(vista, "No fue posible actualizar el usuario ",
                            "Usuario", JOptionPane.ERROR_MESSAGE);
                    }
                }
                this.limpiar();
                this.deshabilitar();
            } else JOptionPane.showMessageDialog(vista, "Falto capturar informacion");
           
                
            } // termina guardar   
            
 
        
    }
    
    
    private String fechaMysql(){
        
        String fec=null;
        Date fechaSeleccionada = vista.jdcFecha.getDate();
        
        if (fechaSeleccionada != null){
            SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");
            fec = formato.format(fechaSeleccionada);
            
        }
        else JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha", "Usuario",JOptionPane.INFORMATION_MESSAGE);
        return fec;
        
    }
}
