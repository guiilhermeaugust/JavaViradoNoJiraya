package maratonajava.java.javacore.Rdates.test;

import java.time.Instant;

public class InstantTest01 {
    public static void main(String[] args) {
        Instant instant = Instant.now();
        System.out.println(instant);
        System.out.println("Ela trabalha com Nanosegundos e no horario ZULUTIME. Um horário neutro!");
    }
}
