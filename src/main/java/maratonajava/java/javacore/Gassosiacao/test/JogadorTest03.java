package maratonajava.java.javacore.Gassosiacao.test;

import maratonajava.java.javacore.Gassosiacao.dominio.Jogador;
import maratonajava.java.javacore.Gassosiacao.dominio.Time;

public class JogadorTest03 {
    public static void main(String[] args) {
        Jogador jogador01 = new Jogador("Neymar");
        Jogador jogador02 = new Jogador("GabiGordo");
        Jogador jogador03 = new Jogador("GabiGordo");
        Time time = new Time("Brasil");
        Jogador[] jogadores = {jogador01, jogador02};

        jogador01.setTime(time);
        jogador02.setTime(time);
        time.setJogadores(jogadores);

        System.out.println("--- Jogador ---");

        jogador01.imprime();
        jogador02.imprime();

        System.out.println("--- Time ---");

        time.imprime();
    }
}
