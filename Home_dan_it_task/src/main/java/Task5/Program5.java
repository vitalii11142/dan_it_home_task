package Task5;

import java.time.Duration;
import java.time.LocalDateTime;

public class Program5 {

    public static String calculateDifference(LocalDateTime start, LocalDateTime end) {
        Duration duration = Duration.between(start, end);

        long totalMinutes = duration.toMinutes();
        long days = totalMinutes / (24 * 60);
        long hours = (totalMinutes % (24 * 60)) / 60;
        long minutes = totalMinutes % 60;

        return "Difference: " + days + " days, " + hours + " hours, " + minutes + " minutes";
    }

    public static void main(String[] args) {
        LocalDateTime start = LocalDateTime.of(2023, 10, 25, 14, 30);
        LocalDateTime end = LocalDateTime.of(2023, 10, 28, 16, 45);

        String difference = calculateDifference(start, end);
        System.out.println(difference);
    }
}