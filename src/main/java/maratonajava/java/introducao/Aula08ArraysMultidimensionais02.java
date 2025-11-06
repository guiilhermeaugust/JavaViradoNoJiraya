package maratonajava.java.introducao;

public class Aula08ArraysMultidimensionais02 {
    //FORMATAR O CÓDIGO CTRL + ALT + L
    public static void main(String[] args) {
        int[][] arrayInt = new int[3][];

        // O primeiro [] seria um array de 3 posições que irá gerar outros arrays com diferentes/iguais posições
        arrayInt[0] = new int[]{1, 2};
        arrayInt[1] = new int[]{3, 4, 5};
        arrayInt[2] = new int[]{6, 7, 8, 9, 10, 11};

        // Fazendo isso de forma simplificada:
        int[][] arrayInt2 = {{1, 2}, {3, 4, 5}, {6, 7, 8, 9, 10, 99}};

        for (int[] arrayBase : arrayInt) {
            System.out.println("\n-----");
            for (int num : arrayBase) {
                System.out.print(num + " ");
            }
        }
    }
}
