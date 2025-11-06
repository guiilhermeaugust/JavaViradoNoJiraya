package maratonajava.java.javacore.Qstring.test;

public class StringTest01 {
    public static void main(String[] args) {
        String nome = "Guilherme";//String Constant Pool
        String nome2 = "Guilherme";
        System.out.println("nome 1: " + nome);
        System.out.println("nome 2: " + nome2);
        System.out.println(nome == nome2);
        nome = nome.concat(" Augusto");
        System.out.println(nome);
        System.out.println(nome == nome2);

        String nome3 = new String("Guilherme");//1 variavel de referencia - 2 objeto tipo string - 3 caso não exista, cria uma string no pool
        System.out.println(nome2 == nome3);
        System.out.println(nome2 == nome3.intern()); //.intern Pegou o "valor" de nome3

    }
}
