package maratonajava.java.javacore.Sformatacao.test;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class NumberFormatTest01 {
    public static void main(String[] args) {
        Locale localeUSA = new Locale("us", "USA");
        Locale localeJP = Locale.JAPAN;
        Locale localeIT = Locale.ITALY;
        NumberFormat[] nfa = new NumberFormat[4];
        nfa[0] = NumberFormat.getInstance();
        nfa[1] = NumberFormat.getInstance(localeJP);
        nfa[2] = NumberFormat.getInstance(localeUSA);
        nfa[3] = NumberFormat.getInstance(localeIT);
        double valor = 1_000.5131;
        for (NumberFormat numberFormat : nfa) {
            numberFormat.setMaximumFractionDigits(2);
            System.out.println(numberFormat.format(valor));
        }
        String valorString = "10000.611";
        try {
            System.out.println(nfa[2].parse(valorString));
        }catch (ParseException e){
            e.printStackTrace();
        }


    }
}
