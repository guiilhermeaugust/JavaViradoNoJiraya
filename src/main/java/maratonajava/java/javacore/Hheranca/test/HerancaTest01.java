package maratonajava.java.javacore.Hheranca.test;

import maratonajava.java.javacore.Hheranca.dominio.Endereco;
import maratonajava.java.javacore.Hheranca.dominio.Funcionario;
import maratonajava.java.javacore.Hheranca.dominio.Pessoa;

public class HerancaTest01 {
    public static void main(String[] args) {
        Endereco endereco = new Endereco();
        endereco.setRua("Rua juscelino ");
        endereco.setCep("74780-270");
        Pessoa pessoa = new Pessoa("Guilherme");
        pessoa.setCpf("0000000");
        pessoa.setEndereco(endereco);

        pessoa.imprime();

        Funcionario funcionario = new Funcionario("Guilherme");
        funcionario.setCpf("0000000");
        funcionario.setEndereco(endereco);
        funcionario.setSalario(15790.13);
        System.out.println("-------------");

        funcionario.imprime();
    }
}
