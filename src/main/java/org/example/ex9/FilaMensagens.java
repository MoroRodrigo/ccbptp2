package org.example.ex9;

import java.util.LinkedList;
import java.util.Queue;

public class FilaMensagens {

    private Queue<String> mensagens = new LinkedList<>();

    // Query — apenas consulta
    public String visualizarProximaMensagem() {
        return mensagens.peek(); // Não remove
    }

    // Command — modifica o estado
    public String removerProximaMensagem() {
        return mensagens.poll(); // Remove
    }

    public void adicionarMensagem(String mensagem) {
        mensagens.add(mensagem);
    }

    public boolean estaVazia() {
        return mensagens.isEmpty();
    }
}

