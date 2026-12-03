import java.util.Scanner;

public class prob13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mass = sc.nextInt();
        int charge;
        if (mass <= 10) {
            charge = 12;
        } else if (mass <= 50) {
            charge = 30;
        } else {
            charge = 65;
        }
        System.out.println(charge);
        sc.close();

    }

}
