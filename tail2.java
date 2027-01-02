public class tail2 {
    public static int reverse(int i,int reverse) {
        if(i==0){
            return reverse;

        }
        int dig=i%10;
        return reverse(i/10,reverse*10+dig);
    }

    public static void main(String[] args) {
        int i = 765456;
        int reverse = 0;
        int result = reverse(i, reverse);
        System.out.println(result);
    }
}
