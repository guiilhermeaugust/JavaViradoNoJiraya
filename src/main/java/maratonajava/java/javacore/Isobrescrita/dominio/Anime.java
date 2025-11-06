package maratonajava.java.javacore.Isobrescrita.dominio;

public class Anime {
    private String nome;
    private String produtora;

    @Override
    public String toString() {
        return "Anime: " + this.nome
                + " / Produtora:  " + this.produtora;
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public Anime(String nome, String produtora) {
        this(nome);
        this.produtora = produtora;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
