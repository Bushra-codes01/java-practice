import java.util.Scanner;

public class prob19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int emergency_level = sc.nextInt();
        int depot_Availability = sc.nextInt();
        int flood_Risk = sc.nextInt();
        int priority_pass = sc.nextInt();
        if (emergency_level < 1 || emergency_level > 5) {
            System.out.println("INVALID_REQUEST");
        } else if (depot_Availability == 0) {
            System.out.println("DEPOT_UNAVAILABLE");
        } else if (emergency_level == 5) {
            System.out.println("CRITICAL_RESPONSE");

        } else if (flood_Risk == 1) {
            System.out.println("FLOOD_RESPONSE");

        } else if (emergency_level >= 3 && priority_pass == 1) {
            System.out.println("PRIORITY_RESPONSE");
        } else {
            System.out.println("STANDARD_RESPONSE");

        }

        sc.close();
    }
}
