package maratonajava.java.javacore.Wnio.test;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZipOutputStreamTest01 {
    public static void main(String[] args) {
        Path arquivoZip = Paths.get("pasta/arquivo.zip");
        Path arquivoParaZipar = Paths.get("pasta/subpasta1/subsubpasta1");
        zip(arquivoZip, arquivoParaZipar);
    }

    private static void zip(Path arquivoZip, Path arquivoParaZipar) {
        try (ZipOutputStream zipStream = new ZipOutputStream(Files.newOutputStream(arquivoZip));
             DirectoryStream<Path> directoryStream = Files.newDirectoryStream(arquivoParaZipar)) {
            for (Path file : directoryStream){
                ZipEntry zipEntry  = new ZipEntry(file.getFileName().toString());//Objeto
                //Processo para zipar, primeiro prepara e cria a entrada, depois coloca no zip e por último vc copia
                zipStream.putNextEntry(zipEntry);//Coloca o arquivo para próxima entrada
                Files.copy(file, zipStream);//Copia os dados que tem dentro do arquivo (ex:textos)
                zipStream.closeEntry();//Fecha a entrada
            }
            System.out.println("Arquivo Criado com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
