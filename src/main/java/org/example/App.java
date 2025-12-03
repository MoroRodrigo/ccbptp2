package org.example;
import org.example.ex1.Calculadora;
import org.example.ex12.NotificacaoService;
import org.example.ex12.NotificacaoServicePolimorfica;
import org.example.ex12.TipoNotificacao;
import org.example.ex2.Desconto;
import org.example.ex3.Cliente;
import org.example.ex3.ClienteReal;
import org.example.ex3.Pedido;
import org.example.ex4.Ajuste;
import org.example.ex4.Produto;
import org.example.ex7.RelatorioService;
import org.example.ex8.ContaBancaria;
import org.example.ex9.FilaMensagens;

public class App {
    public static void main(String[] args) {
        int resultado = Calculadora.somarEDevolverDobro(5, 7);

        //EX2
        System.out.println("Resultado final: " + resultado);
        Desconto desconto = new Desconto();

        double preco1 = 950.0;
        double preco2 = 1000.0;
        double preco3 = 1500.0;

        System.out.println("Preço final (R$ 950): " + desconto.calcular(preco1));
        System.out.println("Preço final (R$ 1000): " + desconto.calcular(preco2));
        System.out.println("Preço final (R$ 1500): " + desconto.calcular(preco3));

        //EX3
        Cliente clienteValido = new ClienteReal("Rodrigo Moro");
        Pedido pedidoComCliente = new Pedido(clienteValido);

        Pedido pedidoSemCliente = new Pedido(null);

        System.out.println("Pedido 1 - Cliente: " + pedidoComCliente.getNomeCliente());
        System.out.println("Pedido 2 - Cliente: " + pedidoSemCliente.getNomeCliente());

        //EX4
        Produto original = new Produto("Cadeira", 200.0);

        Ajuste ajuste = new Ajuste();

        // Aplicando desconto sem mutar o objeto original
        Produto comDesconto = ajuste.aplicarDesconto(original, 10.0);

        System.out.println("Original: " + original);     // preco = 200.0
        System.out.println("Com desconto: " + comDesconto); // preco = 190.0

        // Demonstração do problema antigo (para comparação):
        // Se tivéssemos um objeto mutável e chamássemos produto.preco -= 10;
        // todos os lugares que referenciam 'original' veriam 190.0 — aqui isso não ocorre.

        //EX7
        RelatorioService service = new RelatorioService();

        service.gerarRelatorio("PDF");
        System.out.println("-------------------");

        service.gerarRelatorio("CSV");
        System.out.println("-------------------");

        service.gerarRelatorio("JSON");
        System.out.println("-------------------");

        service.gerarRelatorio("XML"); // Testando tipo inválido

        //EX8
        ContaBancaria conta = new ContaBancaria(500);

        double valorCompra = 200;

        System.out.println("Saldo inicial: " + conta.getSaldo());

        if (conta.podeComprar(valorCompra)) {
            System.out.println("Compra permitida! Realizando compra...");
            conta.realizarCompra(valorCompra);
        } else {
            System.out.println("Compra negada! Saldo insuficiente.");
        }

        System.out.println("Saldo final: " + conta.getSaldo());

        //EX9
        FilaMensagens fila = new FilaMensagens();

        fila.adicionarMensagem("Pedido #123");
        fila.adicionarMensagem("Pedido #456");
        fila.adicionarMensagem("Pedido #789");

        System.out.println("Primeira visualização (peek): " + fila.visualizarProximaMensagem());
        System.out.println("Fila ainda intacta: " + fila.visualizarProximaMensagem());

        System.out.println("Removendo mensagem...");
        System.out.println("Mensagem processada: " + fila.removerProximaMensagem());

        System.out.println("Nova primeira mensagem: " + fila.visualizarProximaMensagem());

        //EX12
        // Teste da refatoração mínima (switch sem default)
        NotificacaoService serviceSimples = new NotificacaoService();
        System.out.println("=== Teste: Switch simples ===");
        serviceSimples.enviarNotificacao(TipoNotificacao.EMAIL);
        serviceSimples.enviarNotificacao(TipoNotificacao.SMS);
        serviceSimples.enviarNotificacao(TipoNotificacao.PUSH);

        System.out.println();

        // Teste da abordagem polimórfica (enum com comportamento)
        NotificacaoServicePolimorfica servicePoli = new NotificacaoServicePolimorfica();
        System.out.println("=== Teste: Enum polimórfico ===");
        servicePoli.enviarNotificacao(TipoNotificacao.EMAIL, "Olá via e-mail");
        servicePoli.enviarNotificacao(TipoNotificacao.SMS, "Olá via SMS");
        servicePoli.enviarNotificacao(TipoNotificacao.PUSH, "Olá via Push");
    }
}
