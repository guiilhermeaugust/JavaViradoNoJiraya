package maratonajava.java.javacore.Bintroducaometodos.test;

import maratonajava.java.javacore.Bintroducaometodos.dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario01 = new Funcionario();

        funcionario01.setNome("Jorge");
        funcionario01.setIdade(37);
        funcionario01.setSalarios(new double[]{2000, 1634, 891});

        funcionario01.imprime();


    }
}
