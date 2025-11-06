package maratonajava.java.javacore.URegex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherTest03 {
    public static void main(String[] args) {
        // \d = todos os digitos (0123456789)
        // \D = tudo que não for digito (abcdefg....!%@&%&#()*&)
        // \s = Espaços em branco (\t \n \f \r)
        // \S = Tudo que não for espaços em branco
        // \w = a-ZA-Z, dígitos, _
        // \W tudo que não for: a-ZA-Z, dígitos, _
        //[] RANGE (Encontra tudo que está dentro do range)

        String regex = "0[xX][0-9a-fA-F]";
        String texto = "12 0x 0X 0xFFa91 0X110 0x1";
        //Pattern PADRÂO - Matcher ENCONTRA O PADRÂO
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(texto);
        System.out.println("Texto:  " + texto);
        System.out.println("Indice: 0123456789");
        System.out.println("Regex: " + regex);
        System.out.println("Posições encontradas: ");
        while (matcher.find()){
            System.out.print(matcher.start() + " " + matcher.group() + "\n");
        }
//        Numero Hexadecimal para decimal
        int hex = 0x59D86A;
        System.out.println("\nNúmero Decimal:" + hex);


    }
}
