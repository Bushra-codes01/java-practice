import java.util.Scanner;
public class prob60 {
  public static long gcd(long A, long B) {
        while (B != 0) {
            long remainder = A % B;
            A = B;
            B = remainder;
        }
        return A;
    }

    public static boolean isPrime(int number) {
        if (number < 2)
            return false;
        for (int div = 2; div <= number / div; div++) {
            if (number % div == 0)
                return false;

        }
        return true;
    }

    public static boolean isPerfect(int number) {
        if (number <= 1)
            return false;
        int sum = 1;
        for (int div = 2; div <= number / div; div++) {
            if (number % div == 0) {
                sum += div;
                int pair = number / div;
                if (pair != div)
                    sum += pair;
            }
        }
        return sum == number;

    }

    public static boolean qualifies(int number, int reference) {
        return isPrime(number) && !isPerfect(number) && gcd(number, reference) == 1;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int left = sc.nextInt();
        int right = sc.nextInt();
        int reference = sc.nextInt();
        int count = 0;
        for (int i = left; i <= right; i++) {
            if ((i%2==0|| i%3==0) && i !=2 && i!=3){
                continue;
        }
        if(qualifies(i, reference))
            count++;
    }
        System.out.println(count);
        sc.close();
    }
}
 

