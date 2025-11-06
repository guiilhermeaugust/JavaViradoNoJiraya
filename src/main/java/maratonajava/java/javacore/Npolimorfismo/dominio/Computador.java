package maratonajava.java.javacore.Npolimorfismo.dominio;

public class Computador extends Produto {
    public static final double IMPOSTO_POR_CENTO = 0.90;
    public double valorfinal;

    public Computador(String nome, double valor) {
        super(nome, valor);
    }

    @Override
    public double calcularImposto() {
        System.out.println("Calculando Imposto Do Computador");
        return this.valor * IMPOSTO_POR_CENTO;
    }

    public double valorFinalComputador() {
        System.out.println("Valor Final do Computador: ");
        valorfinal = this.valor + this.valor * IMPOSTO_POR_CENTO;
        return valorfinal;
    }


}
