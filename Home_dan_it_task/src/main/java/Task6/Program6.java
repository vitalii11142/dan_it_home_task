package Task6;

import java.util.Scanner;

public class Program6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter program (IntelliJ IDEA, Git, Java): ");
        String program = scanner.nextLine();

        System.out.print("Enter OS (Linux, MacOS, Windows): ");
        String os = scanner.nextLine();

        switch (program) {
            case "IntelliJ IDEA":
                switch (os) {
                    case "Linux":
                        System.out.println("Download link: https://www.jetbrains.com/idea/download/#section=linux");
                        break;
                    case "MacOS":
                        System.out.println("Download link: https://www.jetbrains.com/idea/download/#section=mac");
                        break;
                    case "Windows":
                        System.out.println("Download link: https://www.jetbrains.com/idea/download/#section=windows");
                        break;
                    default:
                        System.out.println("No such OS exists.");
                }
                break;

            case "Git":
                switch (os) {
                    case "Linux":
                        System.out.println("Download link: https://git-scm.com/download/linux");
                        break;
                    case "MacOS":
                        System.out.println("Download link: https://git-scm.com/download/mac");
                        break;
                    case "Windows":
                        System.out.println("Download link: https://git-scm.com/download/win");
                        break;
                    default:
                        System.out.println("No such OS exists");
                }
                break;
            case "Java":
                switch (os) {
                    case "Linux":
                        System.out.println("Download link: https://www.oracle.com/java/technologies/downloads/#java-linux");
                        break;
                    case "MacOS":
                        System.out.println("Download link: https://www.oracle.com/java/technologies/downloads/#java-mac");
                        break;
                    case "Windows":
                        System.out.println("Download link: https://www.oracle.com/java/technologies/downloads/#java-windows");
                        break;
                    default:
                        System.out.println("No such OS exists.");
                }
                break;

            default:
                System.out.println("No such program exists.");
        }
    }
}
