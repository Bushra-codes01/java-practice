import java.util.Scanner;

public class prob11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int charge = sc.nextInt();
        int minimumSafe = sc.nextInt();
        int maximumSafe = sc.nextInt();
        if (charge >= minimumSafe && charge <= maximumSafe) {
            System.out.println("LAUNCH");
        } else {
            System.out.println("HOLD");
        }
        sc.close();
    }
}
