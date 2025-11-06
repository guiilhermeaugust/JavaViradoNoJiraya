package maratonajava.java.javacore.Wnio.test;

import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.Paths;

public class PathMatcherTest01 {
    public static void main(String[] args) {
        Path path1 = Paths.get("pasta/subpasta/amovivi.bkp");
        Path path2 = Paths.get("pasta/subpasta/amovivi.txt");
        Path path3 = Paths.get("pasta/subpasta/file.java");
        matches(path1, "glob:*.bkp");//Procura algo com o fim .bkp - sem importar com o nome da subpasta
        matches(path1, "glob:**/*.bkp");//Procura bkp sem importar com o nome da subpasta e a pasta q ele esta dentro
        matches(path1, "glob:**/*.{bkp,txt,java}");//Procura bkp,txt,java sem importar com o nome da subpasta e a pasta q ele esta dentro
        matches(path2, "glob:**/*.{bkp,txt,java}");
        matches(path3, "glob:**/*.{bkp,txt,java}");
        matches(path1, "glob:**/*.???");//Procura algo que termine com 3 letras sem importar com o nome da subpasta e a pasta q ele esta dentro
        matches(path2, "glob:**/*.???");
        matches(path3, "glob:**/*.???");
        matches(path3, "glob:**/file.????");//Procura algo que termine com 3 letras e que tenha o nome da subpasta 'file' e a pasta q ele esta dentro n importa
    }

    private static void matches(Path path, String glob) {
        PathMatcher matcher = FileSystems.getDefault().getPathMatcher(glob);
        System.out.println(glob + ": " + matcher.matches(path));
    }
}
