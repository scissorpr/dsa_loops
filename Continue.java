package loops;

public class Continue {
    public static void main(String[] args) {
        for (int i=0; i<=100; i++){
            if (i==13){
                continue;
            }
            System.out.print(i);
            System.out.println(" Hello");
        }
    }
}
