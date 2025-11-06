package maratonajava.java.javacore.ZZHpadroesdeprojeto.test;

import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.Person;

public class BuilderPatternTest01 {
    public static void main(String[] args) {//Utilizando o builder da classe Person (o builder que foi criado automaticamente, usando o alt insert
        Person person1 = Person.PersonBuilder
                .aPerson()
                .firstName("Guilherme")
                .lastName("Mendes")
                .userName("Gui")
                .email("gui@gmail.com")
                .build();

        System.out.println(person1);

    }
}
