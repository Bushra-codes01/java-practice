public class m6 {

    public static void digitSum(int n) {

        int sum = 0;
        while (n > 0) {
            int mod = n % 10;
            sum += mod;
            n /= 10;

        }
        System.out.println(sum);
    }

    public static void main(String[] args) {
        digitSum(1234);
    }
}
