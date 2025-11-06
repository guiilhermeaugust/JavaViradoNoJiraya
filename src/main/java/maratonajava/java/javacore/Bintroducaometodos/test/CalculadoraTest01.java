package maratonajava.java.javacore.Bintroducaometodos.test;

import maratonajava.java.javacore.Bintroducaometodos.dominio.Calculadora;

public class CalculadoraTest01 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        calculadora.somaDoisNumeros();
        calculadora.diminuirDoisNumeros();
        calculadora.multiplicarDoisNumeros(10, 2);
    }
}
