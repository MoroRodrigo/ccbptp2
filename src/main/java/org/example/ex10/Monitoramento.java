package org.example.ex10;

public class Monitoramento {
    private int contadorAcessos = 0;

    // Query: apenas consulta
    public int getContadorAcessos() {
        return contadorAcessos;
    }

    // Command: altera estado
    public void registrarAcesso() {
        contadorAcessos++;
    }
}

