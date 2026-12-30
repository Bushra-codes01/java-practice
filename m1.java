public class m1 {
    public static void countMethod(){
        int n=1234;
        int count=0;
        while(n>0){
           
            count++;
            n/=10;
        }
        System.out.println(count);
    }
    public static void main(String[] args) {
        countMethod();
    }
    
}


