package maratonajava.java.javacore.ZZAclassesinternas.test;

public class OuterClassesTest03 {
    private String name = "TADIN DO";

    static class Nested { //vc não consegue acessar membros da outer class
        private String LastName = "MAKAKOOO";

        void print() {
            System.out.println(new OuterClassesTest03().name + " " + LastName);
        }
    }

    public static void main(String[] args) {
        Nested nested = new Nested();
        nested.print();
    }
}
