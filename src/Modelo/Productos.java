package Modelo;

public class Productos {
    private String folio;
    private String nombre;
    private String descripcion;
    private float precio_unitario;
    private int stock_actual;
    private String fecha;

    
    public Productos() {
        this.folio = "";
        this.nombre = "";
        this.descripcion = "";
        this.precio_unitario = 0.0f;
        this.stock_actual = 0;
        this.fecha = "";
    }

    public Productos(String folio, String nombre, String descripcion, float precio_unitario, int stock_actual, String fecha) {
        this.folio = folio;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio_unitario = precio_unitario;
        this.stock_actual = stock_actual;
        this.fecha = fecha;
    }

    public Productos(Productos x) {
        this.folio = x.folio;
        this.nombre = x.nombre;
        this.descripcion = x.descripcion;
        this.precio_unitario = x.precio_unitario;
        this.stock_actual = x.stock_actual;
        this.fecha = x.fecha;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public float getPrecioUnitario() {
        return precio_unitario;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precio_unitario = precioUnitario;
    }

    public int getStockActual() {
        return stock_actual;
    }

    public void setStockActual(int stock_actual) {
        this.stock_actual = stock_actual;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
