package maratonajava.java.javacore.Jmodificadorfinal.dominio;

public class Carro {
    private String nome;
    //Modificador estático final, uma constante que não pode ter o valor alterado
    public static final double VELOCIDADE_LIMITE = 250;
    public final Comprador COMPRADOR = new Comprador();



    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
