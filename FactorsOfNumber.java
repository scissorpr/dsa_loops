package Loops;

import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        for (int i=1; i<=Math.sqrt(n); i++){

            System.out.println(i);

            System.out.println(n/i);


        }
    }
}

