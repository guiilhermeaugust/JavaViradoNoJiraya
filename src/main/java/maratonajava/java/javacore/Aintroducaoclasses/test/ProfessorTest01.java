package maratonajava.java.javacore.Aintroducaoclasses.test;

import maratonajava.java.javacore.Aintroducaoclasses.domain.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor professor = new Professor();
        professor.nome = "Fraga";
        professor.idade = 42;
        professor.sexo = 'M';

        System.out.println("Nome: " + professor.nome + " - idade: " + professor.idade + " anos - sexo: " + professor.sexo);
    }
}
