// 1. Clase Utilidades con métodos públicos de operaciones matemáticas básicas
class Utilidades {

    public double suma(double a, double b) {
        return a + b;
    }

    public double resta(double a, double b) {
        return a - b;
    }

    public double multiplicacion(double a, double b) {
        return a * b;
    }

    public double division(double a, double b) {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Error: División por cero.");
            return 0;
        }
    }
}

// 2. Clase de prueba para validar el correcto funcionamiento
public class MainUtilidades {
    public static void main(String[] args) {
        Utilidades calc = new Utilidades();

        // Probando y mostrando el funcionamiento de cada método
        System.out.println("Suma: " + calc.suma(10, 5));
        System.out.println("Resta: " + calc.resta(10, 5));
        System.out.println("Multiplicación: " + calc.multiplicacion(10, 5));
        System.out.println("División: " + calc.division(10, 5));
    }
}