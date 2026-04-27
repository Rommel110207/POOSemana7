import services.EmpresaService;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        // Inicializamos el servicio y le damos un nombre a nuestra empresa
        EmpresaService hrService = new EmpresaService("Tech Solutions S.A.");
        int opcion = 0;

        do {
            String menu = "***** SISTEMA DE RECURSOS HUMANOS *****\n\n"
                    + "1. Registrar Nuevo Empleado\n"
                    + "2. Ver Nómina Detallada\n"
                    + "3. Ver Total a Pagar (Finanzas)\n"
                    + "4. Dar de baja a un empleado\n"
                    + "5. Salir\n\n"
                    + "Seleccione una opción:";

            String res = JOptionPane.showInputDialog(null, menu, "Menú Principal", JOptionPane.PLAIN_MESSAGE);

            if (res == null) {
                opcion = 5;
                break;
            }

            try {
                opcion = Integer.parseInt(res);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (opcion) {
                case 1:
                    String nombre = JOptionPane.showInputDialog("Nombre del empleado:");
                    if (nombre == null || nombre.trim().isEmpty()) break;

                    try {
                        String salarioStr = JOptionPane.showInputDialog("Salario Base ($):");
                        if (salarioStr == null) break;
                        double salario = Double.parseDouble(salarioStr);

                        hrService.registrarEmpleado(nombre, salario);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "Monto de salario inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case 2:
                    hrService.mostrarEmpleados();
                    break;

                case 3:
                    hrService.mostrarTotalSalarios();
                    break;

                case 4:
                    try {
                        String idStr = JOptionPane.showInputDialog("Ingrese el ID numérico del empleado a dar de baja:");
                        if (idStr == null) break;
                        int id = Integer.parseInt(idStr);
                        hrService.despedirEmpleado(id);
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "El ID debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Cerrando el sistema RH... ¡Hasta pronto!", "Fin", JOptionPane.INFORMATION_MESSAGE);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Elija un número del 1 al 5.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } while (opcion != 5);
    }
}