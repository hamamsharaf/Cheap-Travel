import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int m=in.nextInt();
        int a=in.nextInt();
        int b=in.nextInt();

        int cost=0;
        if(b<a*m){
            int groupTicket=n/m;
            int rest=n%m;
            cost=groupTicket*b+Math.min(rest*a,b);
        }else{
            cost=n*a;
        }
        System.out.println(cost);
    }
}