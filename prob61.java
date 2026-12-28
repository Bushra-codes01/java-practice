import java.util.Scanner;
public class prob61 {
    public static boolean isPrime(int num) {
        if(num<2){
            return false;
        }
        for(int divisor=2; divisor<=num/divisor; divisor++){
            if(num % divisor==0){
                return false;
            }
        }
        return true;
    }
    public static int reverseNumber(int num) {
      int reversed=0;
      while(num>0){
        int dig=num%10;
        reversed=reversed*10+dig;
        num/=10;
        
    }
    return reversed;
}
    public static boolean isEmirp(int num){
        if(! isPrime(num)){
            return false;
        }
        int reversed=reverseNumber(num);
            if(reversed==num){
                return false;
            }
            return isPrime(reversed);
        }
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
        
        int L=sc.nextInt();
        int R=sc.nextInt();
        StringBuilder result=new StringBuilder();
        for(int i=L; i<=R; i++){
            if(isEmirp(i)){
                if(result.length()>0){
                    result.append(" ");
                }
                result.append(i);
            }
        }
        if(result.length()==0){
        System.out.println(-1);
        }else{
            System.out.println(result);
        }
        sc.close();

        
    }
}
