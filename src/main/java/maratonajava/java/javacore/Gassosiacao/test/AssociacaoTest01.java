package maratonajava.java.javacore.Gassosiacao.test;

import maratonajava.java.javacore.Gassosiacao.dominio.Aluno;
import maratonajava.java.javacore.Gassosiacao.dominio.Local;
import maratonajava.java.javacore.Gassosiacao.dominio.Professor;
import maratonajava.java.javacore.Gassosiacao.dominio.Seminario;

public class AssociacaoTest01 {
    public static void main(String[] args) {
        Local local = new Local("Avenida Bartolomeu");
        Aluno aluno01 = new Aluno("Guilherme", 21);
        Aluno aluno02 = new Aluno("Vitoria", 19);
        Aluno aluno03 = new Aluno("Augusto", 5);
        Aluno[] alunosParaSeminario = {aluno01, aluno02, aluno03};

        Professor professor = new Professor("Amazonas", "História do Brasil");

        Seminario seminario = new Seminario("Vamos saber mais sobre o nosso Brasil!", alunosParaSeminario, local);

        Seminario[] seminariosDisponiveis = {seminario};

        professor.setSeminarios(seminariosDisponiveis);
        professor.imprime();

    }
}
