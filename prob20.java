import java.util.Scanner;

public class prob20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        int zones = sc.nextInt();
        int travel_card_status = sc.nextInt();
        int peak_hour__status = sc.nextInt();

        if (age < 0 || age > 120 || zones < 1 || zones > 4 ||( travel_card_status != 0 && travel_card_status != 1)
                ||( peak_hour__status != 0 && peak_hour__status != 1)) {
            System.out.println("INVALID_JOURNEY");
        } else {
            int baseFare;
            if (zones == 1) {
                baseFare = 10;
            } else if (zones == 2) {
                baseFare = 18;
            } else if (zones == 3) {
                baseFare = 25;
            } else {
                baseFare = 30;
            }
            int fare = baseFare;
            if (age < 12) {
                fare = fare - (fare * 50 / 100);
            } else if (age >= 60) {
                fare = fare - (fare * 30 / 100);
            }
            if (travel_card_status == 1) {
                fare = fare - (fare * 10 / 100);
            }
            if(peak_hour__status==1){
                fare=fare+(baseFare*20/100);
            }
            System.out.println(fare);

        }
        sc.close();
    }
}
