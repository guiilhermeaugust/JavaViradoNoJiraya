package maratonajava.java.javacore.Vio.test;

import java.io.*;

public class BufferedWriterTest01 {
    public static void main(String[] args) { //BUFFEREDWRITER TEM MELHOR PERFOMANCE POIS UTILIZA DA MEMÓRIA
        File file = new File("file.txt");
        try (FileWriter fw = new FileWriter(file, true); //Utilizamos com o Try with resources para fechar o recurso aberto no SO
             BufferedWriter bw = new BufferedWriter(fw)) { //BufferedWriter encapsula uma FileWriter e uma FileWriter encapsula um File.
            bw.write("Eu amo a vitoria!"); //Escreve
            bw.newLine(); //Pula Linha
            bw.write("Amo muito ela "); //Escreve
            bw.newLine(); //Pula Linha
            bw.flush(); //liberar o fluxo e gravar imediatamente os caracteres salvos em um buffer no destino pretendido
        } catch (IOException ex) {
            throw new RuntimeException();
        }
    }
}

