package maratonajava.java.javacore.ZZHpadroesdeprojeto.test;

import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.AirCraftSingletonLazy;

public class AircraftSingletonLazyTest01 {
    public static void main(String[] args) {
        bookSeat("1A");
        bookSeat("1A");

    }

    private static void bookSeat(String seat) {
        System.out.println(AirCraftSingletonLazy.getINSTANCE());
        AirCraftSingletonLazy aircraft = AirCraftSingletonLazy.getINSTANCE();
        System.out.println(aircraft.bookSeat(seat));
    }

}


