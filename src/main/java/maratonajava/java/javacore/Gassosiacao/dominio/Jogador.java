package maratonajava.java.javacore.Gassosiacao.dominio;

public class Jogador {
    private String nome;
    private Time time;

    public void imprime() {
        System.out.println("------");
        System.out.println(this.nome);
        if (time != null){
            System.out.println(time.getNome());
        }
    }

    // Construtor:
    public Jogador(String nome) {
        this.nome = nome;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    //Get Set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


}
