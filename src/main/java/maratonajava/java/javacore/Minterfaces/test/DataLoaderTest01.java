package maratonajava.java.javacore.Minterfaces.test;

import maratonajava.java.javacore.Minterfaces.dominio.DataBaseLoader;
import maratonajava.java.javacore.Minterfaces.dominio.DataLoader;
import maratonajava.java.javacore.Minterfaces.dominio.FileLoader;

public class DataLoaderTest01 {
    public static void main(String[] args) {
        DataBaseLoader  dataBaseLoader = new DataBaseLoader();
        FileLoader fileLoader = new FileLoader();
        dataBaseLoader.load();
        fileLoader.load();

        dataBaseLoader.remove();
        fileLoader.remove();

        dataBaseLoader.checkPermission();
        fileLoader.checkPermission();

        DataLoader.retriveMaxDataSize();
        DataBaseLoader.retriveMaxDataSize();
    }
}
