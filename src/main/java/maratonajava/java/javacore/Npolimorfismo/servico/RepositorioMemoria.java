package maratonajava.java.javacore.Npolimorfismo.servico;

import maratonajava.java.javacore.Npolimorfismo.repositorio.Repositorio;

public class RepositorioMemoria implements Repositorio {
    public void salvar() {
        System.out.println("Salvando em uma Memória");
    }
}
