package Task4;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Program4 {

    public static String formatDateTime(LocalDateTime dateTime, String pattern) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return dateTime.format(formatter);
    }

    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.of(2023, 10, 25, 14, 30);
        String formatted = formatDateTime(dateTime, "dd-MM-yyyy HH:mm");
        System.out.println(formatted); // 25-10-2023 14:30
    }
}