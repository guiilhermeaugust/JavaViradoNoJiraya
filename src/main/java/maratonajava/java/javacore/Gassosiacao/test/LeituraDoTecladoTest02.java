package maratonajava.java.javacore.Gassosiacao.test;

import java.util.Scanner;

public class LeituraDoTecladoTest02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite a sua pergunta e o programa irá responder com SIM ou NÃO!");
        String pergunta = input.nextLine();
        if (pergunta.length() < 30){
            System.out.println("NÃO");
        } else {
            System.out.println("SIM");
        }
    }
}
