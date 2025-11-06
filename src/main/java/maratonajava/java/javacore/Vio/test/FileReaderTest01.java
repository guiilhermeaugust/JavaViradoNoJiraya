package maratonajava.java.javacore.Vio.test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderTest01 {
    public static void main(String[] args) {
        File file = new File("file.txt");
        try (FileReader fr = new FileReader(file)) {
//            char[] in = new char[30]; //Aqui sai somente os que colocamos no aray [30]
//            fr.read(in);
//            for(char c : in){
//                System.out.print(c);
//            }
            int i;
            while ((i = fr.read()) != -1) { //Aqui sai todo o texto
                System.out.print((char) i);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
