// Clase Empleado
class Empleado {
    // La propiedad nombre debe ser pública
    public String nombre;
    private double salario;

    // Constructor siguiendo la sintaxis del profesor
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    // Métodos get y set públicos para la propiedad salario
    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        // Validación: el salario debe ser mayor a 0
        if (salario > 0) {
            this.salario = salario;
        }
    }

    // Método para mostrar la información en la clase de prueba
    public void mostrarInformacion() {
        System.out.println("Empleado: " + nombre + ", Salario: " + salario);
    }
}

// 3. Clase de prueba
public class MainEmpleado {
    public static void main(String[] args) {
        // Instanciar objeto de Empleado
        Empleado emp = new Empleado("Juan", 1500000);
        
        // Acceder a la propiedad pública directamente
        emp.nombre = "Juan Carlos";
        
        // Modificar salario usando el método set con validación
        emp.setSalario(1800000);
        
        // Mostrar los datos
        emp.mostrarInformacion();
    }
}