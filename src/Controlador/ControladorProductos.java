package Controlador;

import Modelo.Productos;
import Modelo.ProductosDB;
import Vista.JifProductos;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ControladorProductos implements ActionListener {

   private Productos producto;
    private JifProductos vista;
    private ProductosDB db = new ProductosDB();

    
    public ControladorProductos (Productos producto, JifProductos vista) {
        this.producto = producto;
        this.vista = vista;
        // hacer que el controlador escuche los componentes de la vista que estan publicos (botones)
        vista.btnBorrar.addActionListener(this);
        vista.btnBuscar.addActionListener(this);
        vista.btnCancelar.addActionListener(this);
        vista.btnCerrar.addActionListener(this);
        vista.btnGuardar.addActionListener(this);
        vista.btnLimpiar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);
        
        vista.tblProductos.setModel(db.mostrarTabla());
                
        
    }

    public Productos getProducto() {
        return producto;
    }

    public void setCotizacion(Productos producto) {
        this.producto = producto;
    }

    public JifProductos getVista() {
        return vista;
    }

    public void setVista(JifProductos vista) {
        this.vista = vista;
    }
    
    //metodos de utileria
    
    private void guardarDatos(){
        producto.setFolio((vista.txtFolio.getText()));
        producto.setNombre(vista.txtNombre.getText());
        producto.setDescripcion(vista.txtDescripcion.getText());
        producto.setPrecioUnitario((float) Double.parseDouble(vista.txtPrecio.getText()));
        producto.setStockActual(Integer.parseInt(vista.txtStock.getText()));
        producto.setFecha(this.fechaMysql());
        
        
        /*int plazos=0;
        
        switch(vista.cmbPlazos.getSelectedIndex()){
            case 0: plazos=12; break;
            case 1: plazos=24; break;
            case 2: plazos=36; break;
            case 3: plazos=48; break;
            case 4: plazos=60; break;
            
            
        }
            cotizacion.setPlazos(plazos);*/
            // fecha pendiente
            
            
    }
    
    private void mostrarDatos(){
        int index =-1;
        
        
        vista.txtFolio.setText((producto.getFolio()));
        vista.txtNombre.setText((producto.getNombre()));
        vista.txtDescripcion.setText(producto.getDescripcion());
        vista.txtPrecio.setText(String.valueOf(producto.getPrecioUnitario()));
        vista.txtStock.setText(String.valueOf(producto.getStockActual()));
        
        
        
        /*
        switch(cotizacion.getPlazos()){
            case 12: index=0; break;
            case 24: index=1; break;
            case 36: index=2; break;
            case 48: index=3; break;
            case 60: index=4; break;
           
        }
        vista.cmbPlazos.setSelectedIndex(index);*/
        //convertir fecha
        
        try{
            SimpleDateFormat formato = new SimpleDateFormat("yyy-MM-dd");
            Date fecha = formato.parse(producto.getFecha());
            vista.jdcFecha.setDate(fecha); // Asignar el JDateChooser
           
        } catch(Exception e){
            JOptionPane.showMessageDialog(vista, "Surgio un error al convertir la fecha", "Producto", JOptionPane.ERROR_MESSAGE);
            
        }
        
       /* vista.lblPagoInicial.setText(String.valueOf(cotizacion.calcularPagoInicial()));
        vista.lblTotalFin.setText(String.valueOf(cotizacion.calcularTotalFin()));
        vista.lblPagoMensual.setText(String.valueOf(cotizacion.calcularPagoMensual()));
        //mostrar tabla*/
        vista.tblProductos.setModel(db.mostrarTabla());
        
        
    }
    
    
    private boolean cerrarVista(){
        boolean exito = true;
        
        int opcion = JOptionPane.showConfirmDialog(vista, "¿Deseas cerrar la vista?",
                "Producto", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if(opcion==JOptionPane.YES_OPTION){
            
            
            return exito;
        }
        
        
        return !exito;
    }
    
    private boolean validar(){
        boolean exito = true;
        if(vista.txtDescripcion.getText().equals("") 
                || vista.txtFolio.getText().equals("") 
                || vista.txtNombre.getText().equals("") 
                || vista.txtDescripcion.getText().equals("")
                || vista.txtPrecio.getText().equals("")
                || vista.txtStock.getText().equals("")){
            
            
            return !exito;
        }
        
        return exito;
    }
    
    private void deshabilitar(){
        vista.txtFolio.setEnabled(!true);
        vista.txtNombre.setEnabled(!true);
        vista.txtDescripcion.setEnabled(!true);
        vista.txtPrecio.setEnabled(!true);
        vista.txtStock.setEnabled(!true);
        vista.btnGuardar.setEnabled(!true);
        
        
    }
    
    
    private void habilitar(){
        vista.txtFolio.setEnabled(true);
        vista.txtNombre.setEnabled(true);
        vista.txtDescripcion.setEnabled(true);
        vista.txtPrecio.setEnabled(true);
        vista.txtStock.setEnabled(true);
        vista.btnGuardar.setEnabled(true);
        
        
    }
    
    
    private void limpiar(){
    vista.txtFolio.setText("");
    vista.txtNombre.setText("");
    vista.txtDescripcion.setText("");
    vista.txtPrecio.setText("");
    vista.txtStock.setText("");
    //vista.cmbPlazos.setSelectedIndex(0);
   
    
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
                JOptionPane.showMessageDialog(vista, "Falto capturar el folio", "Cotizacion",
                        JOptionPane.ERROR_MESSAGE);
                vista.txtFolio.requestFocus();
                
            }
            else{
                
                producto = new Productos();
                producto.setFolio(vista.txtFolio.getText());
                producto = (Productos) db.consultar(producto);
                
                if(producto !=null){
                    this.mostrarDatos();
                    vista.btnGuardar.setEnabled(true);
                    vista.btnBorrar.setEnabled(true);
                    
                    
                }else{
                    
                    JOptionPane.showMessageDialog(vista, "No se encontro el producto con el folio" ,
                             "Productos", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                
                
            }
             }
            
            if(e.getSource()==vista.btnBorrar){
                
                if(JOptionPane.showConfirmDialog(vista, "Desea deshabilitar el folio" + producto.getFolio(),"Productos",
                        JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION){
                    db.desActivar(producto);
                    vista.tblProductos.setModel(db.mostrarTabla());
                    this.limpiar();
                    
                }
                
                
                
            }
            
            if(e.getSource()==vista.btnGuardar){
                
                 Productos pro = null;
            
            if(this.validar()){
                this.guardarDatos();
                pro = (Productos) db.consultar(producto);
                
                if( pro == null){
                    if( db.registrar(producto)>0){
                        
                        JOptionPane.showMessageDialog(vista, "Se registro el producto con folio "
                        + producto.getFolio() +
                                "Con exito", "Productos",JOptionPane.INFORMATION_MESSAGE);
                        vista.tblProductos.setModel(db.mostrarTabla());
                    } else JOptionPane.showMessageDialog(vista, "No fue posible guardarse el producto ",
                            "Productos", JOptionPane.ERROR_MESSAGE);
                    
                } else{
                    
                    if(JOptionPane.showConfirmDialog(vista, "El folio ya existe " +
                            vista.txtFolio.getText() + " ¿Deseas Actualizar ?", "Productos",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                        this.guardarDatos();
                        if(db.actualizar(producto)>0){
                            
                            JOptionPane.showMessageDialog(vista, "Se actualizo el Productos con folio " +
                                    producto.getFolio() + producto.getDescripcion() + 
                                    "Con exito", "Productos",JOptionPane.INFORMATION_MESSAGE);
                            vista.tblProductos.setModel(db.mostrarTabla());
                        } else JOptionPane.showMessageDialog(vista, "No fue posible actualizar el producto onichan",
                            "Productos", JOptionPane.ERROR_MESSAGE);
                    }
                }
                this.limpiar();
                this.deshabilitar();
            } else JOptionPane.showMessageDialog(vista, "Falto captar informacion");
           
                
            } // termina guardar   
            
 
        
    }
    
    
    private String fechaMysql(){
        
        String fec=null;
        Date fechaSeleccionada = vista.jdcFecha.getDate();
        
        if (fechaSeleccionada != null){
            SimpleDateFormat formato = new SimpleDateFormat("yyyy/MM/dd");
            fec = formato.format(fechaSeleccionada);
            
        }
        else JOptionPane.showMessageDialog(vista, "Es necesario seleccionar una fecha", "Productos",JOptionPane.INFORMATION_MESSAGE);
        return fec;
        
    }
    
    
    
}
