package java_hw_1;

public class Task {
    public static void main(String[] args) {
        int a = 7;
        int b = 9;
        System.out.println("Before: a = " + a + ", b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After: a = " + a + ", b = " + b);

    }
}
