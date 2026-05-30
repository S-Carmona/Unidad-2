// Clase CuentaBancaria
class CuentaBancaria {
    
    private String numeroCuenta;
    private double saldo;
    public String tipoCuenta;

    // Constructor
    public CuentaBancaria(String numeroCuenta, double saldo, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.tipoCuenta = tipoCuenta;
    }

    // 1. Métodos públicos get y set para saldo
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // 2. Método público para mostrar los detalles de la cuenta
    public void mostrarDetalles() {
        System.out.println("No. Cuenta: " + numeroCuenta + ", Tipo: " + tipoCuenta + ", Saldo: " + saldo);
    }
}

// 3. Clase de prueba
public class MainCuenta {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("123456789", 50000, "Ahorros");

        // Acceso correcto a la propiedad pública
        cuenta.tipoCuenta = "Corriente";

        // Acceso correcto al saldo mediante métodos públicos
        cuenta.setSaldo(80000);

        // Mostrar detalles
        cuenta.mostrarDetalles();

        // 3. Intento de acceder directamente a numeroCuenta (Genera Error de Compilación)
        // cuenta.numeroCuenta = "987654321"; // <- Si quitas el comentario, dará error: "numeroCuenta has private access"
    }
}