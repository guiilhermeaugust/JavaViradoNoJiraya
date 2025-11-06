package maratonajava.java.javacore.ZZAclassesinternas.test;

class Animal {
    public void walk() {
        System.out.println("Walk It Talk It ");
    }
}

public class AnonymusClassesTest01 {
    public static void main(String[] args) {
        Animal animal = new Animal() { //classe anonima
            @Override
            public void walk() {
                System.out.println("I'm walking");
            }
        };
        animal.walk();
    }
}
