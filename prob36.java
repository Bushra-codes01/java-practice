
//decimal to octal
public class prob36 {
    public static void main(String[] args) {
        int x=45;
        int temp=x;
        String OctalNumber="";
        while(temp !=0){
            int rem=temp%8;
            OctalNumber=rem+ OctalNumber;
            temp /= 8;
        }
        System.out.println("Octal number="+ OctalNumber);

    }
}
    
