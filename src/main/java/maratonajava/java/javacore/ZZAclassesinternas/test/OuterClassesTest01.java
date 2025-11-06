package maratonajava.java.javacore.ZZAclassesinternas.test;

public class OuterClassesTest01 {
    //Nested classes
    private String name = "MAKAKOOO";

    class Inner { //A classe inner pode acessar os atributos da classe outer
        public void printOuterClassAttribute() {
            System.out.println(name);
        }
    }

    public static void main(String[] args) {
        OuterClassesTest01 outerClass = new OuterClassesTest01(); //Puxando a classe outer
        Inner inner = outerClass.new Inner(); //Puxando a classe inner
        inner.printOuterClassAttribute(); //Chamando o método da classe inner
    }
}
