package maratonajava.java.introducao;

public class Aula07Arrays03 {
    public static void main(String[] args) {
        // Outra forma de criar um Array
        int[] numeros = {1,2,3,4};

//        for (int i = 0; i < numeros.length; i++) {
//            System.out.println(numeros[i]);
//        }

        // Uma forma de imprimir um array de INTEIROS, sem precisar codar muito
        for (int num : numeros){
            System.out.println(num);
        }
    }
}
