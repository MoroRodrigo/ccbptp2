package org.example.ex12;

// TipoNotificacao.java
public enum TipoNotificacao {
    EMAIL {
        @Override
        public void enviar(String mensagem) {
            // aqui poderia haver lógica real (SMTP, template, etc.)
            System.out.println("[EMAIL] " + mensagem);
        }
    },
    SMS {
        @Override
        public void enviar(String mensagem) {
            // lógica de envio de SMS
            System.out.println("[SMS] " + mensagem);
        }
    },
    PUSH {
        @Override
        public void enviar(String mensagem) {
            // lógica de envio push
            System.out.println("[PUSH] " + mensagem);
        }
    };

    // contrato: cada tipo sabe como enviar sua mensagem
    public abstract void enviar(String mensagem);
}


