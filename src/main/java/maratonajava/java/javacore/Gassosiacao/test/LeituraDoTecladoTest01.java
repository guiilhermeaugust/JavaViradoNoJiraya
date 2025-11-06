package maratonajava.java.javacore.Gassosiacao.test;

import java.util.Scanner;

public class LeituraDoTecladoTest01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nome;

        System.out.println("Digite seu nome: ");
        nome = input.nextLine();
        System.out.println("Digite sua idade: ");
        int idade = input.nextInt();
        System.out.println("Digite M ou F para sexo: ");
        char sexo = input.next().charAt(0);

        System.out.println(nome + " sua idade é " + idade + " anos! O seu sexo é: " + sexo);
    }
}
