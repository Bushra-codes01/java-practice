import java.util.Scanner;

public class prob52 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int r = sc.nextInt();
        boolean found = false;
        for (int i = l; i <= r; i++) {
            int sum = 0;
            for (int j = 1; j <= i / 2; j++) {
                if (i % j == 0) {
                    sum += j;
                }
            }
            if (sum == i && i > 1) {
                System.out.print(i + " ");
                found = true;
            }

        }
        if (found == false) {
            System.out.println("NONE");
        }
        sc.close();

    }
}
