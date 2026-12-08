import java.util.Scanner;

public class prob23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long l = sc.nextLong();
        long r = sc.nextLong();
        long k = sc.nextLong();
        int count = 0;
        for (long i = l; i <= r; i++) {
            if (i % k == 0) {
                count++;
            }

        }
        System.out.println(count);
        sc.close();
    }
}
