package Task2;

public class Program2 {
    public static void main(String[] args) {
        String string = "Testing, is my favourite job";
        String[] words = string.split(" ");

        for (int i = 0; i < words.length; i++) {
            System.out.println("Word" + (i + 1) + " = " + words[i] + ", Length = " + words[i].length());
        }

        boolean firstIsLongest = true;
        for (int i = 1; i < words.length; i++) {
            if (words[0].length() <= words[i].length()) {
                firstIsLongest = false;
                break;
            }
        }
        System.out.println(firstIsLongest);
    }
}
