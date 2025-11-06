package maratonajava.java.javacore.Hheranca.test;

import maratonajava.java.javacore.Hheranca.dominio.Funcionario;

public class HerancaTeste02 {
    // 0- Bloco de inicialização estático da super classe é executado quando a JVM carregar a classe pai
    // 1- Bloco de inicialização estático da sub classe é executado quando a JVM carregar a classe filha
    // 2- Alocado um espaço em memória para o objeto da classe pai
    // 3- Cada atributo da super classe é criado e inicializado com valores default ou o que for passado
    // 4- Bloco de inicialização da super classe é executado na ordem em que aparece
    // 5- Construtor da super classe é executado
    // 6- Alocado um espaço em memória para o objeto da sub classe
    // 7- Cada atributo da sub classe é criado e inicializado com valores default ou o que for passado
    // 8- Bloco de inicialização da sub classe é executado na ordem em que aparece
    // 9- Construtor da sub classe é executado


    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario("Guilherme");
    }
}
