public class m3 {

    public static void countMethod(int n, int count) {

        while (n > 0) {

            count++;
            n = n / 10;
        }
        System.out.println(count);
    }

    public static void main(String[] args) {
        int num = 1234;
        int count = 0;
        countMethod(num, count);
    }

}
