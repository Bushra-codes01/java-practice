import java.util.Scanner;

public class prob30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int number = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j > 1) {
                    System.out.print(" ");

                }
                System.out.print(number);
                number++;
            }
            System.out.println();

        }
        sc.close();

    }
}
