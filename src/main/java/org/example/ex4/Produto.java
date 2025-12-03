package org.example.ex4;

// Produto.java
public class Produto {
    private final String nome;
    private final double preco;

    public Produto(String nome, double preco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo.");
        }
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    /**
     * Retorna uma nova instância de Produto com o preço ajustado.
     * Não altera o objeto atual.
     */
    public Produto comPreco(double novoPreco) {
        return new Produto(this.nome, novoPreco);
    }

    /**
     * Conveniência: retorna uma nova instância aplicando um desconto fixo.
     * Garante que o preço final nunca ficará negativo.
     */
    public Produto aplicarDescontoValor(double valorDesconto) {
        if (valorDesconto < 0) {
            throw new IllegalArgumentException("Valor de desconto deve ser positivo.");
        }
        double precoFinal = Math.max(0.0, this.preco - valorDesconto);
        return comPreco(precoFinal);
    }

    @Override
    public String toString() {
        return "Produto{nome='" + nome + "', preco=" + preco + "}";
    }
}

