public class automorphic {

    public static void main(String[] args) {
        int total = 0;
        for (int i = 1; i <= 1000; i++) {

            int square = i * i;
            int count = 0;
            int temp = i;

            while (temp > 0) {
                count++;
                temp = temp / 10;
            }

            int mod = (int) Math.pow(10, count);
            if (square % mod == i) {
                System.out.println(i);
                total++;

            }

        }
        System.out.println("Total automorphic no. between 1 to 1000:" + total);
    }
}
