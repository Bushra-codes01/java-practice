import java.util.Scanner;

public class prob18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int status = sc.nextInt();
        int overSized = sc.nextInt();
        String destination = sc.next();
        int fragile = sc.nextInt();
        if (status == 0) {
            System.out.println("MANUAL_INSPECTION");
        } else if (overSized == 1) {
            System.out.println("SPECIAL_BELT");
        } else if (destination.equals("INTERNATIONAL")) {
            System.out.println("CUSTOM BELT");
        } else {
            if (fragile == 1) {
                System.out.println("CARE_HANDLING_BELT");
            } else {
                System.out.println("STANDARD_BELT");
            }

        }
        sc.close();
    }
}
