public class Binary {

    public static void main(String[] args) {
        int x = 28;
        int temp = x;
        String binaryNumber = "";
        while (temp != 0) {
            int rem = temp % 2;
            binaryNumber = rem + binaryNumber;
            temp /= 2;
        }
        System.out.println("Binary number=" + binaryNumber);

    }
}
