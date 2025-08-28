package Task2;

import java.time.LocalDateTime;

public class Program2 {

    public static LocalDateTime calculateFutureDateTime(LocalDateTime dateTime, int days, int hours) {
        return dateTime.plusDays(days).plusHours(hours);
    }

    public static void main(String[] args) {
        LocalDateTime original = LocalDateTime.of(2023, 10, 25, 14, 30);

        LocalDateTime future = calculateFutureDateTime(original, 3, 5);
        System.out.println(future); // 2023-10-28T19:30
    }
}