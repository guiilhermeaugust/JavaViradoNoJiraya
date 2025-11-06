package maratonajava.java.javacore.URegex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatternMatcherTest05 {
    public static void main(String[] args) {
        // \d = todos os digitos (0123456789)
        // \D = tudo que não for digito (abcdefg....!%@&%&#()*&)
        // \s = Espaços em branco (\t \n \f \r)
        // \S = Tudo que não for espaços em branco
        // \w = a-ZA-Z, dígitos, _
        // \W tudo que não for: a-ZA-Z, dígitos, _
        //[] RANGE (Encontra tudo que está dentro do range)
        //Quantificadores:
        // ? Zero ou uma
        // * Zero ou mais
        // + uma ou mais
        // {n,m} de n até m
        // () Agrupamento
        // | ou -ex: o(v|c)o = ovo/oco
        // $ fim da linha
        // . 1.3 = 123, 153, 1A3, 1@3

        String regex = "([a-zA-Z0-9\\._-])+@([a-zA-Z])+(\\.([a-zA-Z])+)+";
        String texto = "goku" + "@gmail.com, gohan@hotmail.com, #@!picollo@mail.br, teste@gmail.com.br, bulma@mail"; //shift+f6 = muda o nome da variavel em todo código
        System.out.println("Email válido?");
        System.out.println(" " + "#@!picollo@mail.br".matches(regex));
        System.out.println(texto.split(",")[1].trim()); //.trim remove os espaços em branco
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
