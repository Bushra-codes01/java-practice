import java.util.Scanner;

public class prob05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int k = sc.nextInt();
        boolean compatible = true;
        for (int i = 0; i < k; i++) {
            int div = sc.nextInt();

            if (number % div != 0) {
                compatible = false;
            }
        }
        if (compatible) {
            System.out.println("COMPATIBLE");
        } else {
            System.out.println("NOT_COMPATIBLE");
        }
        sc.close();
    }
}
