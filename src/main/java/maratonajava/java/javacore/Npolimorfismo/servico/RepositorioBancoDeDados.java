package maratonajava.java.javacore.Npolimorfismo.servico;

import maratonajava.java.javacore.Npolimorfismo.repositorio.Repositorio;

public class RepositorioBancoDeDados implements Repositorio {
    @Override
    public void salvar() {
        System.out.println("Salvando em um Banco De Dados");
    }
}
