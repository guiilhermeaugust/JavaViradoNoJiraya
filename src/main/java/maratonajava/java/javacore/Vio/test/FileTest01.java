package maratonajava.java.javacore.Vio.test;

import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.ZoneId;

public class FileTest01 {
    public static void main(String[] args) {
        File file = new File("file.txt");
        try {
            boolean isCreated = file.createNewFile();
            System.out.println("Created: " + isCreated);
            System.out.println("Path: " + file.getPath());
            System.out.println("Path Absolute: " + file.getAbsolutePath());
            System.out.println("is Directory: " + file.isDirectory());
            System.out.println("is File: " + file.isFile());
            System.out.println("is Hidden: " + file.isHidden());
            System.out.println("is last Modified: " + Instant.ofEpochMilli(file.lastModified()).atZone(ZoneId.systemDefault()).toLocalDateTime());

            boolean exist = file.exists();
            if (exist) {
                System.out.println("Deleted: " + file.delete());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
