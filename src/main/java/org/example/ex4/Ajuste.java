package org.example.ex4;

// Ajuste.java
public class Ajuste {

    /**
     * Aplica desconto sem mutar o produto original.
     * Retorna um novo Produto com o preço ajustado.
     */
    public Produto aplicarDesconto(Produto produto, double valorDesconto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }
        return produto.aplicarDescontoValor(valorDesconto);
    }
}

