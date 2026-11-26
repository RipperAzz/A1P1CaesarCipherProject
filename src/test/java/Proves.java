import java.util.Scanner;

public class Proves {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.next();
        text = text.toLowerCase().strip();
        boolean bool = text.matches("[A-Za-z0-9]+");
        System.out.print(bool);
        }
    }

