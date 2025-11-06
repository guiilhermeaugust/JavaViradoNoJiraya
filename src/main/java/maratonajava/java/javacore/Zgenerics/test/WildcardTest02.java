package maratonajava.java.javacore.Zgenerics.test;


import java.util.List;

public class WildcardTest02 {
    public static void main(String[] args) {
        List<Cachorro> cachorros = List.of(new Cachorro(), new Cachorro());
        List<Gato> gatos = List.of(new Gato(), new Gato());
        printConsulta(cachorros);
        printConsulta(gatos);
    }

    private static void printConsulta(List<? extends Animal> animals) { //PrintConsulta recebe um array de Animal -
        // ? extends Animal é um wildcard que aceita qualquer SUBCLASSE de Animal
        for (Animal animal : animals) {
            animal.consulta();
        }
    }

    private static void printConsultaAnimal(List<? super Animal> animals) {
        // ? super Animal é um wildcard que aceita qualquer SUPERCLASSE de Animal
        animals.add(new Cachorro());
        animals.add(new Gato());
    }
}
