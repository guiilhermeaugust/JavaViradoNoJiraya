package maratonajava.java.javacore.Gassosiacao.test;

import maratonajava.java.javacore.Gassosiacao.dominio.Escola;
import maratonajava.java.javacore.Gassosiacao.dominio.Professor;

public class EscolaTest01 {
    public static void main(String[] args) {
        Professor professor01 = new Professor("Lucas");
        Professor professor02 = new Professor("Amazonas");
        Professor[] professores = {professor01, professor02};
        Escola escola = new Escola("BioClass", professores);

        escola.imprime();
    }
}
