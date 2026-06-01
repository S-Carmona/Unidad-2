// Clases de ejemplo para demostrar errores
class ClaseA {}
class ClaseB {}

// 1. Intento de heredar de múltiples clases (INCORRECTO)
// En Java NO existe la herencia múltiple de clases.
// class ClaseC extends ClaseA, ClaseB { } // <- ERROR DE COMPILACIÓN: Java no admite herencia múltiple.


class VehiculoSecreto {
    private String modeloPrivado = "Prototipo X"; // Atributo privado
}

class Moto extends VehiculoSecreto {
    public void intentarAcceso() {
        // 2. Intento de acceder a atributos privados de la clase base (INCORRECTO)
        // System.out.println(modeloPrivado); //编 <- ERROR DE COMPILACIÓN: modeloPrivado tiene acceso privado en VehiculoSecreto.
    }
}

// Clase de prueba requerida
public class MainErrores {
    public static void main(String[] args) {
        System.out.println("Explicación de Errores en Java:");
        System.out.println("1. No se puede usar 'extends ClaseA, ClaseB' porque genera error por falta de herencia múltiple.");
        System.out.println("2. Los atributos 'private' de una clase padre no se pueden usar directamente en la clase hija.");
    }
}