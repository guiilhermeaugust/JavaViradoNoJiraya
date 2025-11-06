package maratonajava.java.javacore.Oexception.exception.test;

import maratonajava.java.javacore.Oexception.exception.dominio.Funcionario;
import maratonajava.java.javacore.Oexception.exception.dominio.LoginInvalidoException;
import maratonajava.java.javacore.Oexception.exception.dominio.Pessoa;

public class SobrescritaComExceptionTest01 {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        Funcionario funcionario = new Funcionario();
        // Podemos colocar 1, 2 ou nenhuma exceções nas classes

        try {
            funcionario.salvar();
        }catch (LoginInvalidoException e){
            e.printStackTrace();
        }
    }
}
