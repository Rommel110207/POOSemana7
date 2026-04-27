package services;

import modelo.Cliente;
import modelo.Pedido;
import modelo.Tienda;
import javax.swing.JOptionPane;

public class TiendaService {
    // El servicio manipula el modelo de la Tienda
    private Tienda tiendaDatos;

    public TiendaService() {
        this.tiendaDatos = new Tienda(); // Inicializamos nuestra "base de datos"
    }

    // 1. CREATE
    public void agregarPedido(String n, String a, String c, String p, int cant) {
        Cliente nuevoCliente = new Cliente(n, a, c);

        // Obtenemos el ID actual y creamos el pedido
        int idActual = tiendaDatos.getContadorId();
        Pedido nuevoPedido = new Pedido(idActual, nuevoCliente, p, cant);

        // Guardamos y aumentamos el contador
        tiendaDatos.getListaPedidos().add(nuevoPedido);
        tiendaDatos.setContadorId(idActual + 1);

        JOptionPane.showMessageDialog(null, "Pedido #" + nuevoPedido.getId() + " registrado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    // 2. READ
    public void verPedidos() {
        if (tiendaDatos.getListaPedidos().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay pedidos registrados.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder("=== REGISTRO GENERAL ===\n\n");
        for (Pedido p : tiendaDatos.getListaPedidos()) {
            sb.append(p.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Lista de Pedidos", JOptionPane.PLAIN_MESSAGE);
    }

    // 3. SEARCH
    public void buscarPedido(String consulta) {
        if (consulta == null || consulta.trim().isEmpty()) return;

        StringBuilder sb = new StringBuilder("=== RESULTADOS DE BÚSQUEDA ===\n\n");
        boolean hallado = false;

        for (Pedido p : tiendaDatos.getListaPedidos()) {
            if (p.getCliente().getNombre().toLowerCase().contains(consulta.toLowerCase())) {
                sb.append(p.toString()).append("\n");
                hallado = true;
            }
        }
        if (!hallado) {
            sb.append("No se encontró ningún cliente con el nombre: ").append(consulta);
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
    }

    // 4. UPDATE
    public void modificarPedido(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) return;

        for (Pedido p : tiendaDatos.getListaPedidos()) {
            if (p.getCliente().getNombre().equalsIgnoreCase(nombre)) {
                String np = JOptionPane.showInputDialog("Nuevo producto (Actual: " + p.getProducto() + "):", p.getProducto());
                if (np == null || np.trim().isEmpty()) return;

                try {
                    String cantStr = JOptionPane.showInputDialog("Nueva cantidad (Actual: " + p.getCantidad() + "):", p.getCantidad());
                    if(cantStr == null) return;
                    int nc = Integer.parseInt(cantStr);

                    p.setProducto(np);
                    p.setCantidad(nc);
                    JOptionPane.showMessageDialog(null, "Pedido actualizado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Cantidad inválida. Operación cancelada.", "Error", JOptionPane.ERROR_MESSAGE);
                }
                return; // Sale de la función al terminar
            }
        }
        JOptionPane.showMessageDialog(null, "Cliente no encontrado. Debe escribir el nombre exacto.", "Error", JOptionPane.ERROR_MESSAGE);
    }

    // 5. DELETE
    public void borrarPedido(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) return;

        for (int i = 0; i < tiendaDatos.getListaPedidos().size(); i++) {
            if (tiendaDatos.getListaPedidos().get(i).getCliente().getNombre().equalsIgnoreCase(nombre)) {
                tiendaDatos.getListaPedidos().remove(i);
                JOptionPane.showMessageDialog(null, "Pedido eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Cliente no encontrado para borrar. Debe escribir el nombre exacto.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
