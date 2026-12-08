import java.util.Scanner;

public class prob24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long l = sc.nextLong();
        long r = sc.nextLong();
        long a = sc.nextLong();
        long b = sc.nextLong();
        int count = 0;
        for (long i = l; i <= r; i++) {
            if (i % a == 0 && i % b == 0) {
                count++;
            }

        }
        System.out.println(count);
        sc.close();
    }
}
