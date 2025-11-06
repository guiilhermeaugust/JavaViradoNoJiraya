package maratonajava.java.javacore.ZZBcomportamento.interfaces;

import maratonajava.java.javacore.ZZBcomportamento.dominio.Car;

@FunctionalInterface
public interface CarPredicate {
    boolean test(Car car);
    //Lambda = (parametros) -> expressão
    //(cars, car -> car.getColor().equals("green"))
}
