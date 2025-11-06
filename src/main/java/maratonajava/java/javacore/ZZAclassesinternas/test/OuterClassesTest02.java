package maratonajava.java.javacore.ZZAclassesinternas.test;

public class OuterClassesTest02 {
    private String name = "TADIN DO";

    void print() { //metodo
        String lastName = "MAKAKOOO"; //essa variavel tem que ser final ou efetivamente final
        class LocalClass { //classe local
            public void printLocal() { //metodo
                System.out.println(name + " " + lastName); //imprimindo as variaveis
            }
        }
        new LocalClass().printLocal(); //instanciando a classe local e chamando o metodo

    }

    public static void main(String[] args) {
        OuterClassesTest02 outer = new OuterClassesTest02();
        outer.print();
    }
}
