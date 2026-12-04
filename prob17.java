import java.util.Scanner;

public class prob17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int BATTERY = sc.nextInt();
        String TERRAIN = sc.next();
        int SENSOR = sc.nextInt();
        if (BATTERY < 20) {
            System.out.println("RETURN_TO_BASE");

        } else if (TERRAIN.equals("STORM")) {
            System.out.println("SHELTER");
        } else if (TERRAIN.equals("ROCKY")) {
            if (SENSOR == 1) {
                System.out.println("PROCEED_SLOWLY");

            } else {
                System.out.println("SHELTER");
            }
        } else {
            if (BATTERY >= 60) {
                System.out.println("EXPLORE");
            } else {
                System.out.println("PROCEED_CAUTIOUSLY");
            }
        }
        sc.close();

    }

}
