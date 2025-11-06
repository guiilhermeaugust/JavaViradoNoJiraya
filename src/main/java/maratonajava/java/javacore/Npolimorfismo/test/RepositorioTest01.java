package maratonajava.java.javacore.Npolimorfismo.test;

import maratonajava.java.javacore.Npolimorfismo.repositorio.Repositorio;
import maratonajava.java.javacore.Npolimorfismo.servico.RepositorioBancoDeDados;

import java.net.ResponseCache;
import java.util.LinkedList;
import java.util.List;

public class RepositorioTest01 {
    public static void main(String[] args) {
        Repositorio repositorio = new RepositorioBancoDeDados();
        repositorio.salvar();
        List<String> list = new LinkedList<>();
        list.add("Goku");
        list.add("Freeza");
        list.add("Gohan");
        System.out.println(list);
    }
}
