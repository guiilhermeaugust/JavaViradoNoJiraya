package maratonajava.java.javacore.Aintroducaoclasses.test;

import maratonajava.java.javacore.Aintroducaoclasses.domain.Estudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante = new Estudante();
        // Estudante é uma variavel referência do tipo estudante
        // 'new Estudante' é o objeto
        estudante.nome = "Carlos";
        estudante.idade = 19;
        estudante.sexo = 'M';

        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);

    }
}
