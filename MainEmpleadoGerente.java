// Clase base
class Empleado {
    protected String nombre;
    protected double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre + ", Salario: " + salario);
    }
}

// Clase derivada
class Gerente extends Empleado {
    private String departamento;

    public Gerente(String nombre, double salario, String departamento) {
        super(nombre, salario);
        this.departamento = departamento;
    }

    // Sobrescritura llamando al método de la clase base con super.
    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // Llama al mostarDetalles de Empleado
        System.out.println("Departamento: " + departamento);
    }
}

// Clase de prueba
public class MainEmpleadoGerente {
    public static void main(String[] args) {
        // Instancia de la clase base
        Empleado emp = new Empleado("Carlos", 1200000);
        System.out.println("--- Detalles del Empleado ---");
        emp.mostrarDetalles();

        // Instancia de la clase derivada
        Gerente ger = new Gerente("Ana", 3500000, "Sistemas");
        System.out.println("\n--- Detalles del Gerente ---");
        ger.mostrarDetalles();
    }
}