package maratonajava.java.javacore.Pwrapper.test;

public class WrapperTest01 {
    public static void main(String[] args) {
        byte byteP = 1;
        short shortP = 1;
        int intP = 1;
        long longP = 10L;
        float floatP = 10F;
        double doubleP = 10D;
        char charP = 'w';
        boolean booleanP = false;

        //Wrappers: (São objetos, ou seja, tem métodos)
        Byte byteW = 1;
        Short shortW = 1;
        Integer intW = 1;
        Long longW = 10L;
        Float floatW = 10F;
        Double doubleW = 10D;
        Character charW = 'w';
        Boolean booleanW = false;

//        booleanW.notifyAll();

        int i = intW; //Unboxing
        Integer int2; //AutoBoxing

        Integer intW2 = Integer.parseInt("1");
        System.out.println(intW2);
        boolean verdadeiro = Boolean.parseBoolean("TRuE");
        System.out.println(verdadeiro);
        System.out.println("---------------------");

        System.out.println(Character.isDigit('A'));
        System.out.println(Character.isDigit('9'));
        System.out.println(Character.isLetterOrDigit('!'));
        System.out.println(Character.isLowerCase('a'));
        System.out.println(Character.isUpperCase('A'));
        System.out.println(Character.toLowerCase('A'));
        System.out.println(Character.toUpperCase('a'));


    }
}
