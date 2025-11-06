package maratonajava.java.javacore.Rdates.test;

import java.time.LocalDate;
import java.time.Period;

public class PeriodTest01 {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        LocalDate nowAfterTwoYears = LocalDate.now().plusYears(2).plusDays(5);
        Period p1 = Period.between(now, nowAfterTwoYears);
        Period p2 = Period.ofWeeks(28);
        Period p3 = Period.ofMonths(11);
        Period p4 = Period.ofYears(10);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        System.out.println(p4);
    }
}
