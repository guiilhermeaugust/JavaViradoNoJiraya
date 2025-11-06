package maratonajava.java.introducao;

public class Aula07Arrays02 {
    public static void main(String[] args) {

        String[] nomes = new String[3];
        nomes[0] = "Guilherme";
        nomes[1] = "Vitoria";
        nomes[2] = "Lara";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
