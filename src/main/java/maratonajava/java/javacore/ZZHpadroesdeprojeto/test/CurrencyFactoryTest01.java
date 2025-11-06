package maratonajava.java.javacore.ZZHpadroesdeprojeto.test;

import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.Currency;
import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.CurrencyFactory;
import maratonajava.java.javacore.ZZHpadroesdeprojeto.dominio.Country;

public class CurrencyFactoryTest01 {
    public static void main(String[] args) {
        Currency currency1 = CurrencyFactory.newCurrency(Country.BRASIL);
        Currency currency2 = CurrencyFactory.newCurrency(Country.USA);
        System.out.println(currency1.getSymbol());
        System.out.println(currency2.getSymbol());
    }
}
