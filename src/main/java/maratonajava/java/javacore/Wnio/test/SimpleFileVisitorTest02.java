package maratonajava.java.javacore.Wnio.test;


import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

class ListAllFiles extends SimpleFileVisitor<Path> {

    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
        System.out.println(file.getFileName());
        return FileVisitResult.CONTINUE;
    }

    @Override
    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
        System.out.println("pre visit: " + dir.getFileName());
        return FileVisitResult.CONTINUE;
        //CONTINUE ele continua mostrando todas as pastas
        //SKIP_SIBLINGS / SKIP_SUBTREE - mostra só a primeira e pula o resto
    }

    @Override
    public FileVisitResult visitFileFailed(Path file, IOException exc) throws IOException {
        return super.visitFileFailed(file, exc);
    }

    @Override
    public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
        System.out.println("post visit: " + dir.getFileName());
        return FileVisitResult.CONTINUE;
        //CONTINUE ele continua mostrando todas as pastas
        //SKIP_SIBLINGS / SKIP_SUBTREE - nao fuciona para o post, só o continue
    }
}

public class SimpleFileVisitorTest02 {
    public static void main(String[] args) throws IOException {
        Path root = Paths.get("pasta");
        Files.walkFileTree(root, new ListAllFiles());
    }
}
