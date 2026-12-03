import java.util.Scanner;

public class prob14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int units = sc.nextInt();
        long bill;
        if (units <= 100) {
            bill = (long) 2 * units;
        } else if (units <= 200) {
            bill = 200L + (long) (units - 100) * 3;

        } else {
            bill = 500L + (long) (units - 200) * 5;
        }
        System.out.println(bill);
        sc.close();
    }
}
