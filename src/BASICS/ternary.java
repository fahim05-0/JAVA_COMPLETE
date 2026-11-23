package BASICS;

import java.util.Scanner;

public class ternary {

    static void main(String[] args) {

        System.out.print("Enter 2 number :");
        Scanner scanner =new Scanner(System.in);
        int a= scanner.nextInt();
        int b= scanner.nextInt();

        int largest =a > b? a:b;
        System.out.println(largest +" is the largest number ");

    }
}
