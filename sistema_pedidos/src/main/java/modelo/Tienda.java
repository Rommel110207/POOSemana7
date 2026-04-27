package modelo;

import java.util.ArrayList;
import java.util.List;

public class Tienda {
    private List<Pedido> listaPedidos;
    private int contadorId;

    public Tienda() {
        this.listaPedidos = new ArrayList<>();
        this.contadorId = 1;
    }

    public List<Pedido> getListaPedidos() { return listaPedidos; }
    public void setListaPedidos(List<Pedido> listaPedidos) { this.listaPedidos = listaPedidos; }

    public int getContadorId() { return contadorId; }
    public void setContadorId(int contadorId) { this.contadorId = contadorId; }
}