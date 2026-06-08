package loops;

import java.util.Scanner;

public class AP {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter value of n term: ");
        int n = input.nextInt();
        int a = 4, d = 6;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            a += d;
        }
    }
}
