package maratonajava.java.javacore.Bintroducaometodos.test;

import maratonajava.java.javacore.Bintroducaometodos.dominio.Estudante;
import maratonajava.java.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();
        estudante01.nome = "Guilherme";
        estudante01.idade = 20;
        estudante01.sexo = 'M';

        estudante02.nome = "Vitoria";
        estudante02.idade = 19;
        estudante02.sexo = 'F';

        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
    }
}
