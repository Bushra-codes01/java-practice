import java.util.Scanner;

public class prob34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();
        for (int i = 1; i <= R; i++) {
            for (int j = 1; j <= C; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("A");
                } else {
                    System.out.print("S");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
