package maratonajava.java.javacore.Lclassesabstratas.test;

import maratonajava.java.javacore.Lclassesabstratas.dominio.Desenvolvedor;
import maratonajava.java.javacore.Lclassesabstratas.dominio.Funcionario;
import maratonajava.java.javacore.Lclassesabstratas.dominio.Gerente;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Vitoria", 25000);
        System.out.println(gerente);
        Desenvolvedor desenvolvedor = new Desenvolvedor("Guilherme", 15000);
        System.out.println(desenvolvedor);


        gerente.imprime();
        desenvolvedor.imprime();
    }
}
