package maratonajava.java.javacore.Bintroducaometodos.dominio;

public class Calculadora {
    //VOID não retorna nada
    //() sem nada significa sem parametros
    public void somaDoisNumeros() {
        System.out.println(10 + 10);
    }

    public void diminuirDoisNumeros() {
        System.out.println(19 - 2);
    }

    public void multiplicarDoisNumeros(int num1, int num2) {
        System.out.println(num1 * num2);
    }

    public double divideDoisNumeros(double num1, double num2) {
        if (num2 == 0) {
            return 0;
        }
        return num1 / num2;
    }

    public void alteraDoisNumeros(int num1, int num2) {
        num1 = 105;
        num2 = 20;
        System.out.println("Número 1: " + num1);
        System.out.println("Número 2: " + num2);
    }

    public void somaArray(int[] numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println(soma);
    }

    public void somaVarArgs(int... numeros) {
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println(soma);
    }
}
