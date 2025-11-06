package maratonajava.java.javacore.Npolimorfismo.test;

import maratonajava.java.javacore.Npolimorfismo.dominio.Computador;
import maratonajava.java.javacore.Npolimorfismo.dominio.Produto;
import maratonajava.java.javacore.Npolimorfismo.dominio.Tomate;
import maratonajava.java.javacore.Npolimorfismo.servico.CalculadoraImposto;

public class ProdutoTest03 {
    public static void main(String[] args) {
        Produto produto = new Computador("Ryzen 9", 3000);


        Tomate tomate = new Tomate("Tomate top", 3);
        tomate.setDataDeValidade("03/11/2024");

        CalculadoraImposto.calcularImposto(tomate);
        System.out.println("-------------------");
        CalculadoraImposto.calcularImposto(produto);

    }
}
