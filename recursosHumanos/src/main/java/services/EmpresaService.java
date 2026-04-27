package services;

import modelo.Empleado;
import modelo.Empresa;
import javax.swing.JOptionPane;

public class EmpresaService {
    private Empresa empresa;

    public EmpresaService(String nombreEmpresa) {
        this.empresa = new Empresa(nombreEmpresa);
    }

    // 1. AGREGAR EMPLEADO
    public void registrarEmpleado(String nombre, double salarioBase) {
        int idActual = empresa.getContadorId();
        Empleado nuevoEmpleado = new Empleado(idActual, nombre, salarioBase);

        empresa.getListaEmpleados().add(nuevoEmpleado);
        empresa.setContadorId(idActual + 1);

        JOptionPane.showMessageDialog(null, "Empleado registrado con éxito. ID: " + idActual, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    // 2. VER TODOS LOS EMPLEADOS Y SUS DETALLES
    public void mostrarEmpleados() {
        if (empresa.getListaEmpleados().isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados en " + empresa.getNombreEmpresa(), "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("=== NÓMINA DE " + empresa.getNombreEmpresa().toUpperCase() + " ===\n\n");

        for (Empleado emp : empresa.getListaEmpleados()) {
            sb.append(emp.toString()).append("\n");
            sb.append("   + Bono (10%): $").append(emp.calcularBono()).append("\n");
            sb.append("   = Salario Total: $").append(emp.calcularSalarioTotal()).append("\n");

            // Evaluamos la condición del descuento (Actividad)
            if (emp.aplicaDescuento()) {
                sb.append("   * NOTA: Aplica para descuento de ley (Salario > $400).\n");
            } else {
                sb.append("   * NOTA: Libre de descuentos especiales.\n");
            }
            sb.append("-----------------------------------\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Lista de Empleados", JOptionPane.PLAIN_MESSAGE);
    }

    // 3. CALCULAR TOTAL DE SALARIOS (Reto adicional)
    public void mostrarTotalSalarios() {
        if (empresa.getListaEmpleados().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La nómina está vacía.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double totalBase = 0;
        double totalConBonos = 0;

        for (Empleado emp : empresa.getListaEmpleados()) {
            totalBase += emp.getSalarioBase();
            totalConBonos += emp.calcularSalarioTotal();
        }

        String mensaje = "=== RESUMEN FINANCIERO: " + empresa.getNombreEmpresa() + " ===\n\n"
                + "Total Empleados: " + empresa.getListaEmpleados().size() + "\n"
                + "Total Salarios Base: $" + totalBase + "\n"
                + "Total a Pagar (Con Bonos): $" + totalConBonos;

        JOptionPane.showMessageDialog(null, mensaje, "Total de Nómina", JOptionPane.INFORMATION_MESSAGE);
    }

    // 4. ELIMINAR EMPLEADO
    public void despedirEmpleado(int id) {
        for (int i = 0; i < empresa.getListaEmpleados().size(); i++) {
            if (empresa.getListaEmpleados().get(i).getId() == id) {
                String nombreDespedido = empresa.getListaEmpleados().get(i).getNombre();
                empresa.getListaEmpleados().remove(i);
                JOptionPane.showMessageDialog(null, "El empleado " + nombreDespedido + " ha sido dado de baja.", "Operación Exitosa", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "No se encontró ningún empleado con el ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
