package maratonajava.java.javacore.Qstring.test;

public class StringTest02 {
    public static void main(String[] args) {
        String nome = "   Guilherme";
        String numeros = "1234589";
        System.out.println(nome.charAt(0));//pega o primeiro caractere da string
        System.out.println(nome.length());//pega o tamanho da string
        System.out.println(nome.replace("i", "u"));//faz a troca de caractere
        System.out.println(nome.toLowerCase());
        System.out.println(nome.toUpperCase());
        System.out.println(numeros.length());
        System.out.println(numeros.substring(2, numeros.length()));
        System.out.println(nome.trim());//tira o espaço em branco

    }
}
