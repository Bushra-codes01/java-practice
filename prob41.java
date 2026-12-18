import java.util.Scanner;

public class prob41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isPrime = true;
        if (n <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if (isPrime == true) {
            System.out.println("PRIME");
        } else {
            System.out.println("NOT PRIME");
        }
        sc.close();
    }
}