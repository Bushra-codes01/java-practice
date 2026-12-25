import java.util.Scanner;

public class prob56 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long base = sc.nextLong();
        long exponent = sc.nextLong();
        long modulus = sc.nextLong();
        long result = 1%modulus;
        base %= modulus;
        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result = (result * base) % modulus;
            }
            base = (base * base) % modulus;
            exponent /= 2;
        }
        System.out.println(result);
        sc.close();
    }
}
