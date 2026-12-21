import java.util.Scanner;

public class prob48{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();

        long first = a;
        long second = b;

        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }

        long gcd = first;
        long reducedA = a / gcd;

        if (reducedA > Long.MAX_VALUE / b) {
            System.out.println("OVERFLOW");
            return;
        }

        long lcm = reducedA * b;
        System.out.println(lcm);
        sc.close();
    }
}