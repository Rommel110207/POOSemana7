import services.TiendaService;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // AHORA SÍ: Instanciamos el servicio correctamente
        TiendaService tiendaService = new TiendaService();
        int opcion = 0;

        do {
            String menu = "*** GESTIÓN TIENDA  ***\n\n"
                    + "1. Nuevo Pedido\n"
                    + "2. Ver Todos\n"
                    + "3. Buscar por Nombre\n"
                    + "4. Modificar Pedido\n"
                    + "5. Borrar Pedido\n"
                    + "6. Salir\n\n"
                    + "Seleccione una opción:";

            String res = JOptionPane.showInputDialog(null, menu, "Menú Principal", JOptionPane.PLAIN_MESSAGE);

            // Si el usuario presiona Cancelar o la X
            if (res == null) {
                opcion = 6;
                break;
            }

            try {
                opcion = Integer.parseInt(res);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un número del 1 al 6.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (opcion) {
                case 1:
                    String n = JOptionPane.showInputDialog("Nombre del cliente:");
                    if (n == null || n.trim().isEmpty()) break; // Cancela la operación si está vacío

                    String a = JOptionPane.showInputDialog("Apellido:");
                    if (a == null || a.trim().isEmpty()) break;

                    String c = JOptionPane.showInputDialog("Correo:");
                    if (c == null || c.trim().isEmpty()) break;

                    String p = JOptionPane.showInputDialog("Producto a comprar:");
                    if (p == null || p.trim().isEmpty()) break;

                    try {
                        String cantStr = JOptionPane.showInputDialog("Cantidad:");
                        if (cantStr == null) break;
                        int cant = Integer.parseInt(cantStr);

                        // Llamamos al SERVICIO
                        tiendaService.agregarPedido(n, a, c, p, cant);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Cantidad inválida. Intente de nuevo.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case 2:
                    tiendaService.verPedidos();
                    break;

                case 3:
                    String bus = JOptionPane.showInputDialog("Ingrese el nombre a buscar :");
                    tiendaService.buscarPedido(bus);
                    break;

                case 4:
                    String mod = JOptionPane.showInputDialog("Ingrese el nombre EXACTO del cliente a modificar su pedido:");
                    tiendaService.modificarPedido(mod);
                    break;

                case 5:
                    String del = JOptionPane.showInputDialog("Ingrese el nombre EXACTO del cliente a borrar su pedido:");
                    tiendaService.borrarPedido(del);
                    break;

                case 6:
                    JOptionPane.showMessageDialog(null, "Cerrando el sistema... ¡Adiós!", "Fin", JOptionPane.INFORMATION_MESSAGE);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Elija un número del 1 al 6.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } while (opcion != 6);
    }
}