package maratonajava.java.javacore.ZZHpadroesdeprojeto.test;

import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.AircraftSingletonEnum;

public class AircraftSinlgetonEnumTest01 {
    public static void main(String[] args) {
        bookSeat("1A");
        bookSeat("1A");
    }

    private static void bookSeat(String seat) {
        System.out.println(AircraftSingletonEnum.INSTANCE.hashCode());
        AircraftSingletonEnum instance = AircraftSingletonEnum.INSTANCE;
        System.out.println(instance.bookSeat(seat));
    }
}
