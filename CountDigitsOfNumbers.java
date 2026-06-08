package loops;
import java.util.Scanner;

public class CountDigitsOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = sc.nextInt();
        int count = 0;
        if (n==0) n=7;
        while (n!=0){
            n=n/10;
            count+=1;
        }
        System.out.println(count);
    }
}
