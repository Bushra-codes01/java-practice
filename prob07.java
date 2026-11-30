import java.util.Scanner;

public class prob07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int speedA = sc.nextInt();
        int speedB = sc.nextInt();
        if (speedA > speedB) {
            System.out.println("ENGINE_A");
        } else if (speedB > speedA) {
            System.out.println("ENGINE_B");
        } else {
            System.out.println("TIE");
        }
        sc.close();
    }
}