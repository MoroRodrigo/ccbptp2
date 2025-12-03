package org.example.ex8;

public class ContaBancaria {

    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    // Consulta — apenas verifica sem modificar estado
    public boolean podeComprar(double valor) {
        return saldo >= valor;
    }

    // Comando — altera o estado da conta
    public void realizarCompra(double valor) {
        if (!podeComprar(valor)) {
            throw new IllegalArgumentException("Saldo insuficiente para realizar a compra.");
        }
        this.saldo -= valor;
    }

    public double getSaldo() {
        return saldo;
    }
}