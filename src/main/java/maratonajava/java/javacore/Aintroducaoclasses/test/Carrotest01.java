package maratonajava.java.javacore.Aintroducaoclasses.test;

import maratonajava.java.javacore.Aintroducaoclasses.domain.Carro;

public class Carrotest01 {
    public static void main(String[] args) {
        Carro carro01 = new Carro();
        Carro carro02 = new Carro();

        carro01.nome = "Celta";
        carro01.ano = 2010;
        carro01.placa = "XL4R82";

        carro02.nome = "Gol G5";
        carro02.ano = 2014;
        carro02.placa = "XR4R82";
        //carro01 = carro02
        System.out.println("Nome: " + carro01.nome + " - ano: " + carro01.ano + " - Placa: " + carro01.placa);
        System.out.println("Nome: " + carro02.nome + " - ano: " + carro02.ano + " - Placa: " + carro02.placa);
    }

}
