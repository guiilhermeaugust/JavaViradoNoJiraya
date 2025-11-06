package maratonajava.java.javacore.Gassosiacao.test;

import maratonajava.java.javacore.Gassosiacao.dominio.Jogador;
import maratonajava.java.javacore.Gassosiacao.dominio.Time;

public class JogadorTest02 {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("Pelé");
        Time time = new Time("Brasil");

        jogador1.setTime(time);
        jogador1.imprime();

    }
}
