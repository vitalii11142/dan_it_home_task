package Task3;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

public class Program3 {

    public static boolean isWeekend(LocalDateTime dateTime) {
        DayOfWeek day = dateTime.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    public static void main(String[] args) {
        LocalDateTime saturday = LocalDateTime.of(2023, 10, 28, 10, 0);
        LocalDateTime monday = LocalDateTime.of(2023, 10, 30, 10, 0);

        System.out.println("2023-10-28 is weekend? " + isWeekend(saturday)); // true
        System.out.println("2023-10-30 is weekend? " + isWeekend(monday));   // false
    }
}