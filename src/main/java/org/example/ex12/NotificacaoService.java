package org.example.ex12;

// NotificacaoService.java
public class NotificacaoService {
    public void enviarNotificacao(TipoNotificacao tipo) {
        // switch sem default: tratamos explicitamente cada caso conhecido
        switch (tipo) {
            case EMAIL:
                System.out.println("Enviando e-mail...");
                break;
            case SMS:
                System.out.println("Enviando SMS...");
                break;
            case PUSH:
                System.out.println("Enviando notificação push...");
                break;
        }
    }
}

