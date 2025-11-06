package maratonajava.java.javacore.Rdates.test;

import java.time.LocalDate;
import java.time.Month;
import java.util.Date;
import java.util.Locale;

public class LocalDatesTest01 {
    public static void main(String[] args) {
        System.out.println(new Date());
        LocalDate date = LocalDate.of(2022, Month.AUGUST, 28);
        LocalDate nowDate = LocalDate.now();
        System.out.print(date.getYear() + " ");
        System.out.print(date.getMonth() + " ");
        System.out.println(date.getDayOfMonth());
        System.out.println(date.isLeapYear());//se é ano bissexto
        System.out.println(date);
        System.out.println(nowDate);


    }
}
