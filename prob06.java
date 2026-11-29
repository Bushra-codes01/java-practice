import java.util.Scanner;
public class prob06 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int l= sc.nextInt();
        int r= sc.nextInt();
        int A=sc.nextInt();
        int B=sc.nextInt();
        boolean found=false;
        for(int i=l; i<=r; i++){
            if(i%A==0 && i%B==0){
                if(found){
                    System.out.println(" ");
                }
                System.out.print(i +" ");
                found=true;
            }
        }
        if(!found)  {
            System.out.println("NONE");
        } else{
            System.out.println();
        }    
        
        sc.close();
    }
}  

    
