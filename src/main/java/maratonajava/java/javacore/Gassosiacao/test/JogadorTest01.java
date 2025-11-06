package maratonajava.java.javacore.Gassosiacao.test;

import maratonajava.java.javacore.Gassosiacao.dominio.Jogador;

public class JogadorTest01 {
    public static void main(String[] args) {
        Jogador jogador01 = new Jogador("Pelé");
        Jogador jogador02 = new Jogador("Neymar");
        Jogador jogador03 = new Jogador("Chicão");

        Jogador[] jogadores = {jogador01, jogador02, jogador03};

        for (Jogador jogador : jogadores) {
            jogador.imprime();
        }

    }
}
