package org.example.ex12;

// NotificacaoServicePolimorfica.java
public class NotificacaoServicePolimorfica {
    public void enviarNotificacao(TipoNotificacao tipo, String mensagem) {
        // delega o envio ao próprio enum — sem switch, sem default
        tipo.enviar(mensagem);
    }
}

