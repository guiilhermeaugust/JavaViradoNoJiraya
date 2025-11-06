package maratonajava.java.javacore.Oexception.exception.dominio;

import java.io.FileNotFoundException;

public class Funcionario extends Pessoa {
    //Sobrescrita
    public void salvar() throws LoginInvalidoException{
        System.out.println("Salvando Funcionário");
    }
}
