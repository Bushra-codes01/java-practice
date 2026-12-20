import java.util.Scanner;

public class prob46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int originalA = a;
        int originalB = b;
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;

        }
        int gcd = a;
        int tilesAlongA = originalA / gcd;
        int tilesAlongB = originalB / gcd;
        System.out.println(gcd + " " + tilesAlongA + " " + tilesAlongB);
        sc.close();
    }
}
