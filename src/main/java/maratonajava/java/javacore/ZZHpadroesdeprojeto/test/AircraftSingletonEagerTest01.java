package maratonajava.java.javacore.ZZHpadroesdeprojeto.test;

import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.AirCraftSingletonEager;
import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.Aircraft;

public class AircraftSingletonEagerTest01 {
    public static void main(String[] args) {
        bookSeat("1A");
        bookSeat("1A");

    }

    private static void bookSeat(String seat) {
        AirCraftSingletonEager aircraft = AirCraftSingletonEager.getINSTANCE();
        System.out.println(aircraft.bookSeat(seat));
    }

}


