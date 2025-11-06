package maratonajava.java.javacore.Oexception.exception.test;

import java.io.File;
import java.io.IOException;

public class ExceptionTest02 {
    public static void main(String[] args) throws IOException{
        // São do tipo checked
        criarNovoArquivo();
    }
    private static void criarNovoArquivo() throws IOException{
        File file = new File("arquivo\\test.txt");
        // tente -> pegue
        try {
           boolean isCriado =  file.createNewFile();
            System.out.println("Arquivo criado: " + isCriado);
        } catch (IOException e){
            // e = exception
            e.printStackTrace();
            throw e;
        }
    }
}
