import java.util.Scanner;

public class prob55 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long A = sc.nextLong();
        long B = sc.nextLong();
        long M = sc.nextLong();
        long result = 1 % M;
        A %= M;
        for (long i = 0; i < B; i++) {
            result = (result * A) % M;
        }
        System.out.println(result);
        sc.close();
    }

}
