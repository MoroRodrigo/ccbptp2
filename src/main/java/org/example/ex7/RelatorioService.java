package org.example.ex7;

public class RelatorioService {

    public void gerarRelatorio(String tipo) {

        RelatorioFactory factory = switch (tipo.toUpperCase()) {
            case "PDF" -> new PdfRelatorioFactory();
            case "CSV" -> new CsvRelatorioFactory();
            case "JSON" -> new JsonRelatorioFactory();
            default -> null;
        };

        if (factory == null) {
            System.out.println("Tipo de relatório desconhecido!");
            return;
        }

        System.out.println("Gerando relatório em " + tipo.toUpperCase() + "...");

        factory.gerarCabecalho();
        factory.gerarCorpo();
        factory.gerarRodape();
    }
}

