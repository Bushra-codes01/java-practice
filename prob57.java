import java.util.Scanner;

public class prob57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long A = sc.nextLong();
        long B = sc.nextLong();
        long a = A;
        long b = B;
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;

        }
        if (a == 1) {
            System.out.println("COPRIME");
        } else {
            System.out.println("NOT COPRIME");
        }
        sc.close();
    }
}
