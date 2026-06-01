// Clase base
class Vehiculo {
    protected String color; // El modificador protected permite la herencia directa
    protected String marca;
    protected double velocidadMaxima;

    // Constructor de la clase base
    public Vehiculo(String marca, double velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Método para mostrar información del vehículo
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca + ", Velocidad máxima: " + velocidadMaxima + " km/h");
    }
}

// Clase derivada
class Coche extends Vehiculo {
    private int numeroDePuertas;

    // Constructor usando super() tal como lo exige el ejemplo del profesor
    public Coche(String marca, double velocidadMaxima, int numeroDePuertas) {
        super(marca, velocidadMaxima); // Llama al constructor de Vehiculo
        this.numeroDePuertas = numeroDePuertas;
    }

    // Método específico para mostrar la información extendida del coche
    public void mostrarDetallesCoche() {
        mostrarInformacion(); // Reutiliza el método de la clase base
        System.out.println("Número de puertas: " + numeroDePuertas);
    }
}

// Clase de prueba
public class MainVehiculo {
    public static void main(String[] args) {
        Coche miCoche = new Coche("Toyota", 180, 4);
        miCoche.mostrarDetallesCoche();
    }
}