public class m4{
  
     public static int countMethod(int n,int count) {
       
        while(n>0){
           
             count++;
            n=n/10;
        }
        return count;
     }
   public static void main(String[] args) {
       int result= countMethod(4321,0 );
       System.out.println(result);
     }  
        
    
 }

