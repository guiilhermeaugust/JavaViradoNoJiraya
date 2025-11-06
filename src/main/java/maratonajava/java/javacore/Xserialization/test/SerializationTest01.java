
package maratonajava.java.javacore.Xserialization.test;

import maratonajava.java.javacore.Xserialization.domain.Aluno;
import maratonajava.java.javacore.Xserialization.domain.Turma;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SerializationTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno(2024001L, "Guilherme Augusto Lindo", "guigui");
        Turma turma = new Turma("Turma Java Virado No Jiraya");
        aluno.setTurma(turma);
        serializar(aluno);
        deserializar();

    }

    private static void serializar(Aluno aluno) {
        Path path = Paths.get("pasta/alunos.ser");
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) { //ObjectOutputStream = oos
            oos.writeObject(aluno);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deserializar() { //Não usa o construtor na deserialização
        Path path = Paths.get("pasta/alunos.ser");
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) { //ObjectInputStream = ois
            Aluno aluno = (Aluno) ois.readObject();
            System.out.println(aluno);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
