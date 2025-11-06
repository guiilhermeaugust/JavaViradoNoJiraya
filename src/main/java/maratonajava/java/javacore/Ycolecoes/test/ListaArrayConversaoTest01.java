package maratonajava.java.javacore.Ycolecoes.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListaArrayConversaoTest01 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        Integer[] ListToArray = numbers.toArray(new Integer[0]); //Passando 0 como argumento, o array é criado com o tamanho da lista
        System.out.println(Arrays.toString(ListToArray));

        System.out.println("-------------");

        Integer[] numbersArray = new Integer[3];
        numbersArray[0] = 1;
        numbersArray[1] = 2;
        numbersArray[2] = 3;

        List<Integer> arrayToList = Arrays.asList(numbersArray);
        arrayToList.set(0, 12); //Aqui ele muda o valor de ambos arrays, pois o arrayToList é uma view do numbersArray
        System.out.println(Arrays.toString(numbersArray));
        System.out.println(arrayToList);

        System.out.println("-------------");

        List<Integer> numbersList = new ArrayList<>(Arrays.asList(numbersArray));
        numbersList.add(4); //Ele adicionou o valor sem mudar o array original
        System.out.println(numbersList);

        List<String> strings = Arrays.asList("1", "2");
    }
}
