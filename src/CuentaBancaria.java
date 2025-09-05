public class CuentaBancaria {
    private double saldo; // atributo encapsulado

    // Constructor: saldo inicial = 0
    public CuentaBancaria() {
        this.saldo = 0.0;
    }

    // Método para depositar dinero
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Se depositaron $" + cantidad);
        } else {
            System.out.println("Cantidad inválida para depositar.");
        }
    }

    // Método para retirar dinero (con validación)
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Se retiraron $" + cantidad);
        } else {
            System.out.println("Fondos insuficientes o cantidad inválida.");
        }
    }

    // Método getter para consultar saldo
    public double getSaldo() {
        return saldo;
    }
}

