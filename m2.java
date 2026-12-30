 public class m2{
    public static void countMethod(int n) {
        int count=0;
        while(n>0){
            
            count++;
            n=n/10;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
       int num=1234;
        countMethod(num );
    }  
        
    
}