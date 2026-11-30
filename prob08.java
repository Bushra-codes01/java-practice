import java.util.Scanner;
public class prob08 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int scoreA=sc.nextInt();
        int scoreB=sc.nextInt();
        int scoreC=sc.nextInt();
        int highest= scoreA;
        if(scoreB>=highest){
          highest=scoreB;
        }
        if(scoreC>highest){
          highest=scoreC;
        }
        int championcount=0;
        if(scoreA==highest){
            championcount++;
        }
        if(scoreB==highest){
            championcount++;

        }
        if(scoreC==highest){
            championcount++;
        }
        System.out.println(highest);
        System.out.println(championcount);
        sc.close();
    }
}
