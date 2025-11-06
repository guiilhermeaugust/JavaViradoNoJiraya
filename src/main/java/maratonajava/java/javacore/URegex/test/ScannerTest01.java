package maratonajava.java.javacore.URegex.test;

import java.util.Scanner;

public class ScannerTest01 {
    public static void main(String[] args) {
        String texto = "Levi,Eren,Mikasa,vitoria,28,true,3u t3 4m0";
//        String[] nomes = texto.split(","); //Split pega os tokens
//        for (String nome : nomes) {
//            System.out.println(nome.trim()); //Trim tira o espaço em branco
//        }
        Scanner scanner = new Scanner(texto);
        scanner.useDelimiter(",");
        while (scanner.hasNext()){
            if (scanner.hasNextInt()){
                int i = scanner.nextInt();
                System.out.println("Int " +  i);
            } else if (scanner.hasNextBoolean()) {
                boolean b = scanner.nextBoolean();
                System.out.println("Boolean " + b);
            }else {
                System.out.println(scanner.next());
            }
        }


    }
}
