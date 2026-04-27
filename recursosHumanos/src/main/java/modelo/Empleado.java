package modelo;

public class Empleado {
    private int id;
    private String nombre;
    private double salarioBase;

    public Empleado() {}

    public Empleado(int id, String nombre, double salarioBase) {
        this.id = id;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }



    public double calcularBono() {
        return this.salarioBase * 0.10;
    }

    public double calcularSalarioTotal() {
        return this.salarioBase + calcularBono();
    }

    // Actividad: Método booleano para descuento
    public boolean aplicaDescuento() {
        return this.salarioBase > 400;
    }

    @Override
    public String toString() {
        // Formateamos para que se vea limpio
        return "[ID: " + id + "] " + nombre + " | Salario Base: $" + salarioBase;
    }
}