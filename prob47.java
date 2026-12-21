import java.util.Scanner;

public class prob47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int first = num1;
        int second = num2;
        while (second != 0) {
            int rem = first % second;
            first = second;
            second = rem;
        }
        int gcd = first;
        long lcm = ((long) (num1 / gcd)) * num2;
        System.out.println(lcm);
        sc.close();
    }
}
