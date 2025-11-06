package maratonajava.java.javacore.Rdates.test;

import java.time.*;
import java.time.chrono.JapaneseDate;
import java.util.Map;

public class ZoneTest01 {
    public static void main(String[] args) {
        Map<String, String> shortsIds = ZoneId.SHORT_IDS;
        System.out.println(shortsIds); //Todas as zonas existentes
        System.out.println("-----------------------------");
        System.out.println(ZoneId.systemDefault()); //Mostra a zona default
        ZoneId losAngelesZone = ZoneId.of("America/Los_Angeles");
        System.out.println(losAngelesZone);
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        ZonedDateTime zonedDateTime = now.atZone(losAngelesZone);
        System.out.println(zonedDateTime);

        System.out.println("-----------------------------");

        Instant nowInstant = Instant.now();
        System.out.println(nowInstant); //EM zulu time

        ZonedDateTime zonedDateTime2 = nowInstant.atZone(losAngelesZone);
        System.out.println(zonedDateTime2);

        System.out.println("-----------------------------");

        System.out.println(ZoneOffset.MIN);
        System.out.println(ZoneOffset.MAX);

        System.out.println("-----------------------------");

        ZoneOffset offsetManaus = ZoneOffset.of("-04:00");
        OffsetDateTime offsetDateTime1 = now.atOffset(offsetManaus);
        System.out.println(offsetDateTime1);
        OffsetDateTime offsetDateTime2 = OffsetDateTime.of(now, offsetManaus);
        System.out.println(offsetDateTime2);

        OffsetDateTime offsetDateTime3 = nowInstant.atOffset(offsetManaus);
        System.out.println(offsetDateTime3);

        System.out.println("-----------------------------");

        JapaneseDate japaneseDate = JapaneseDate.from(LocalDate.now());
        System.out.println(japaneseDate);
        LocalDate mejiEraLocalDate = LocalDate.of(1900, 10, 21);
        JapaneseDate mejiEra = JapaneseDate.from(mejiEraLocalDate);
        System.out.println(mejiEra);


    }
}
