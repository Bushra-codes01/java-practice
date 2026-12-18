import java.util.Scanner;

public class prob42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
       if (n <= 1) {
            System.out.println("NOT PRIME");
            return;
        } else {
            int divisor = 2;
            while (divisor <= n / divisor) {
                if (n % divisor == 0) {
                    System.out.println("COMPOSITE");
                    System.out.println(divisor + " " + n / divisor);
                    return;
                }
                divisor++;
            }
        }
        System.out.println("PRIME");
        sc.close();
    }

}
