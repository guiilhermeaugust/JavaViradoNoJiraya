package maratonajava.java.javacore.Oexception.runtime.test;

public class RuntimeExceptionTest02 {
    public static void main(String[] args) {
        System.out.println(divisao(1, 0));
    }

    /**
     *
     * @param a
     * @param b Divisor não pode ser 0!
     * @return
     * @throws IllegalArgumentException caso B seja 0.
     */
    private static int divisao(int a, int b){
        if (b == 0){
            throw new IllegalArgumentException("Argumento Inválido! O Divisor não pode ser 0");
        }
        try {
            return a/b;
        }catch (RuntimeException e){
            e.printStackTrace();
        }
        return 0;
    }
}
