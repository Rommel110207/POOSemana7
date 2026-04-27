package modelo;

public class Pedido {
    private int id;
    private Cliente cliente;
    private String producto;
    private int cantidad;

    public Pedido() {}

    public Pedido(int id, Cliente cliente, String producto, int cantidad) {
        this.id = id;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public String getProducto() { return producto; }
    public void setProducto(String producto) { this.producto = producto; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() {
        return "[ID: " + id + "] Cliente: " + cliente.toString() + " | Producto: " + producto + " | Cant: " + cantidad;
    }
}
