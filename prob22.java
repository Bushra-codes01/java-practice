import java.util.Scanner;

public class prob22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        long FormulaSum = (n * (n + 1)) / 2;
        System.out.println(sum);
        System.out.println(FormulaSum);
        if (sum == FormulaSum) {
            System.out.println("MATCH");
        } else {
            System.out.println("MISMATCH");
        }
        sc.close();
    }
}
