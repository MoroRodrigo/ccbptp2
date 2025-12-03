package org.example.ex7;

public class JsonRelatorioFactory implements RelatorioFactory {

    @Override
    public void gerarCabecalho() {
        System.out.println("[JSON] Cabeçalho JSON gerado.");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("[JSON] Corpo JSON gerado.");
    }

    @Override
    public void gerarRodape() {
        System.out.println("[JSON] Rodapé JSON gerado.");
    }
}

