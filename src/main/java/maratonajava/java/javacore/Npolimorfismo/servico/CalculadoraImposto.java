package maratonajava.java.javacore.Npolimorfismo.servico;

import maratonajava.java.javacore.Npolimorfismo.dominio.Computador;
import maratonajava.java.javacore.Npolimorfismo.dominio.Produto;
import maratonajava.java.javacore.Npolimorfismo.dominio.Tomate;

public class CalculadoraImposto {

    public static void calcularImposto(Produto produto){
        System.out.println("Relatório de Imposto");
        double imposto = produto.calcularImposto();
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Preço: " + produto.getValor());
        System.out.println("Imposto a ser pago: " + imposto);
        if (produto instanceof Tomate){
            Tomate tomate = (Tomate) produto;
            System.out.println(tomate.getDataDeValidade());
        }
    }
}
