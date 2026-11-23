package LOOPS;

import java.util.Scanner;

public class GuessPassword {
    static void main(String[] args) {

        String password = "asdf1234";
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.print("Enter a 8 size password: ");
            String x = scanner.nextLine();

            if (x.equals(password)) {
                System.out.println("Right guess.");
                break;
            }

            else
                System.out.println("Wrong try again.");
        } while (true);
    }
}
