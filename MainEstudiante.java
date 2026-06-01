// Clase base
class Persona {
    protected String nombre;
    protected int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}

// Clase derivada
class Estudiante extends Persona {
    private String matricula;

    public Estudiante(String nombre, int edad, String matricula) {
        super(nombre, edad);
        this.matricula = matricula;
    }

    // Sobrescritura de método siguiendo la sintaxis exacta del taller
    @Override
    public void mostrarDetalles() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad + ", Matrícula: " + matricula);
    }
}

// Clase de prueba
public class MainEstudiante {
    public static void main(String[] args) {
        // Instanciar objeto de Estudiante
        Estudiante est = new Estudiante("Alejandro", 19, "2026-UTB01");
        
        // Utilizar su método sobrescrito
        est.mostrarDetalles();
    }
}
