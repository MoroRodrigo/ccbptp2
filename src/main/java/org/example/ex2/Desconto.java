package org.example.ex2;

public class Desconto {

    private static final double LIMITE_PARA_DESCONTO = 1000.0;
    private static final double PERCENTUAL_DESCONTO = 0.10;

    public double calcular(double preco) {
        if (preco >= LIMITE_PARA_DESCONTO) {
            return aplicarDesconto(preco);
        }
        return preco;
    }

    private double aplicarDesconto(double preco) {
        return preco * (1 - PERCENTUAL_DESCONTO);
    }
}