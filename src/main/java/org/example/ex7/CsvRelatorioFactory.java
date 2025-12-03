package org.example.ex7;

public class CsvRelatorioFactory implements RelatorioFactory {

    @Override
    public void gerarCabecalho() {
        System.out.println("[CSV] Cabeçalho CSV gerado.");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("[CSV] Corpo CSV gerado.");
    }

    @Override
    public void gerarRodape() {
        System.out.println("[CSV] Rodapé CSV gerado.");
    }
}

