package org.example.ex7;

public class PdfRelatorioFactory implements RelatorioFactory {

    @Override
    public void gerarCabecalho() {
        System.out.println("[PDF] Cabeçalho PDF gerado.");
    }

    @Override
    public void gerarCorpo() {
        System.out.println("[PDF] Corpo PDF gerado.");
    }

    @Override
    public void gerarRodape() {
        System.out.println("[PDF] Rodapé PDF gerado.");
    }
}
