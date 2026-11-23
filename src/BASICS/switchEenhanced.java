package BASICS;

import java.util.Scanner;

public class switchEenhanced {

    static void main(String[] args) {
        System.out.print("Enter position num in olympics :");

        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();

        String output = switch(a){

            case 1 -> "First";

            case 2 -> "second";

            case 3 -> "Third";

            default -> "invalid";

        };
        System.out.println(output);
    }
}
