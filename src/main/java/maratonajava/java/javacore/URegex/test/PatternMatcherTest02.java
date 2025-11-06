package maratonajava.java.javacore.URegex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherTest02 {
    public static void main(String[] args) {
        // \d = todos os digitos (0123456789)
        // \D = tudo que não for digito (abcdefg....!%@&%&#()*&)
        // \s = Espaços em branco (\t \n \f \r)
        // \S = Tudo que não for espaços em branco
        // \w = a-ZA-Z, dígitos, _
        // \W tudo que não for: a-ZA-Z, dígitos, _

        String regex = "\\s";
        String texto2 = "oui12y3eh79)!#";
        //Pattern PADRÂO - Matcher ENCONTRA O PADRÂO
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(texto2);
        System.out.println("Texto:  " + texto2);
        System.out.println("Indice: 0123456789");
        System.out.println("Regex: " + regex);
        System.out.println("Posições encontradas: ");
        while (matcher.find()){
            System.out.print(matcher.start() + " " + matcher.group() + "\n");
        }


    }
}
