package Task3;

public class Program3 {
    public static void main(String[] args) {
        String text = "Completely random text in English. In it, we just need to determine how man times the character 'a' occurs there. And we can use the split method and the length method.";

        String[] splitLower = text.split("a");
        int countLower = splitLower.length - 1;

        String[] splitUpper = text.split("A");
        int countUpper = splitUpper.length - 1;

        int totalCount = countLower + countUpper;

        System.out.println("The character 'a' (case insensitive) occurs " + totalCount + "times.");

    }
}
