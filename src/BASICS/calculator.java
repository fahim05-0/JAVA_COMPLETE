package BASICS;

import java.util.Scanner;

public class calculator {

    static void main(String[] args) {

        System.out.print("Enter 2 numbers :");

        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();

        int b= scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter A to Add them.\nEnter S to substract them.\nEnter M to multiply them. \nEnter D to devide them");
        String x=scanner.nextLine();


        switch (x){

            case "A" :
                System.out.println("Answer of addition is : "+(a+b));
                break;
            case "S" :
                System.out.println("Answer of subtraction is : "+(a-b));
                break;
            case "M" :
                System.out.println("Answer of multiplication is : "+(a*b));
                break;
            case "D" :
                System.out.println("Answer of division is : " + (a > b ? (float) a / b : (float) b / a));
                break;
            default:
                System.out.println("Invalid input");
                break;

        }
    }
}
