package maratonajava.java.javacore.Qstring.test;

public class StringBuilderTest01 {
    public static void main(String[] args) {
        String nome = "Vitoria";
        nome = nome.concat(" Keding Mendes");
        System.out.println(nome);
        StringBuilder sb = new StringBuilder("Vitoria");
        sb.append(" Keding Mendes").append(" Perfeita"); //No StringBuilder/Buffer não precisa adicionar a variavel de referencia para receber o valor concatenado
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        sb.reverse();
        sb.delete(1, 2);
        System.out.println(sb);
    }
}
