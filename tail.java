public class tail {
    public static int printPalindrome(int i, int reverse) {
        if (i == 0) {
            return reverse;
        }
        int dig = i % 10;
        return printPalindrome(i / 10, reverse * 10 + dig);

    }

    public static void main(String[] args) {
        int i = 565;
        int reverse = 0;
        int result = printPalindrome(i, reverse);
        if (i == result) {
            System.out.println("PALINDROME");
        } else {
            System.out.println("NOT PALINDROME");
        }
    }
}
