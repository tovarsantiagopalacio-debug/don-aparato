package modelo.dto;

/**
 * DTO (Data Transfer Object) de la entidad Venta.
 * Agrupa los datos del cliente y del producto en una sola compra.
 * Solo contiene atributos + getters/setters. Sin lógica de negocio.
 */
public class VentaDTO {

    private int    id;
    private String nombre;
    private String apellido;
    private int    edad;
    private String telefono;
    private String tipo;          // "A", "B", "C" o "" = sin tipo
    private String producto;
    private double valorUnitario;
    private int    cantidad;
    private double descuento;
    private double totalFinal;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getProducto() {
        return producto;
    }
    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }
    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getDescuento() {
        return descuento;
    }
    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public double getTotalFinal() {
        return totalFinal;
    }
    public void setTotalFinal(double totalFinal) {
        this.totalFinal = totalFinal;
    }
}
