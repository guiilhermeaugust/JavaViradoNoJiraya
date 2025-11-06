
package maratonajava.java.javacore.Rdates.test;

import java.time.LocalTime;

public class LocalTimeTest01 {
    public static void main(String[] args) {
        LocalTime localTime = LocalTime.of(21, 10, 53);
        LocalTime localTimeNow = LocalTime.now();
        System.out.println(localTime);
        System.out.println(localTimeNow);
    }
}
