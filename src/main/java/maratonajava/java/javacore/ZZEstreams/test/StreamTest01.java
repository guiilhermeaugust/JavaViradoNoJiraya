package maratonajava.java.javacore.ZZEstreams.test;

import maratonajava.java.javacore.ZZEstreams.dominio.LightNovel;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

//1. order LightNovel by title
//2. Retrieve the first 3 LightNovels with price less than 4
public class StreamTest01 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shittara", 8.99),
            new LightNovel("Overlord", 3.99),
            new LightNovel("Violet", 5.99),
            new LightNovel("No Game No Life", 2.99),
            new LightNovel("Fullmetal Alchemist", 5.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Monogatari", 4)));

    public static void main(String[] args) {
        lightNovels.sort(Comparator.comparing(LightNovel::getTitle)); //Organiza por título
        List<String> titles = new ArrayList<>(); //Lista de títulos
        for (LightNovel lightNovel : lightNovels) { //Percorre a lista
            if (lightNovel.getPrice() < 4) {  //Pega os 3 primeiros com preço menor que 4
                titles.add(lightNovel.getTitle()); //Adiciona o título
            }
            if(titles.size() >= 3){ //Se tiver 3 títulos, para
                break;
            }
        }
        System.out.println(lightNovels);
        System.out.println(titles);
    }
}
