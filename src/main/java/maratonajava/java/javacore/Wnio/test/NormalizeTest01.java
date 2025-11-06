package maratonajava.java.javacore.Wnio.test;

import java.nio.file.Path;
import java.nio.file.Paths;

public class NormalizeTest01 {
    public static void main(String[] args) {
        String diretorioProjeto = "home/guilherme/dev";
        String arquivoTxt = "..//..//arquivo.txt";
        Path path01 = Paths.get(diretorioProjeto, arquivoTxt);
        System.out.println(path01);
        System.out.println(path01.normalize());
        Path path2 = Paths.get("/home/./guilherme/./dev/");
        System.out.println(path2);
        System.out.println(path2.normalize());
    }
}
