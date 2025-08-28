package Task1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Program1 {

    public static void printCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        System.out.println(formattedDateTime);
    }

    public static void main(String[] args) {
        printCurrentDateTime();
    }
}