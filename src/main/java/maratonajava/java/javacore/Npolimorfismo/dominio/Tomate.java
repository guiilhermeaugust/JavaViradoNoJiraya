package maratonajava.java.javacore.Npolimorfismo.dominio;

import java.sql.SQLOutput;

public class Tomate extends Produto {
    public static final double IMPOSTO_POR_CENTO = 0.15;
    public double valorfinal;
    public String dataDeValidade;

    public Tomate(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando Imposto Do Tomate");
        return this.valor * IMPOSTO_POR_CENTO;
    }

    public double valorFinalTomate() {
        System.out.println("Valor Final do Tomate: ");
        valorfinal = this.valor + this.valor * IMPOSTO_POR_CENTO;
        return valorfinal;
    }

    public void setDataDeValidade(String dataDeValidade) {
        this.dataDeValidade = dataDeValidade;
    }

    public String getDataDeValidade() {
        return dataDeValidade;
    }
}
