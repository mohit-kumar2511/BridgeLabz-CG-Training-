import java.util.*;
class Question1 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        double dis=b*b-4*a*c;
        if(dis==0){
            System.out.println(-b/(2*a));
        }
        if(dis>0){
            System.out.println((-b+Math.sqrt(dis))/(2*a));
            System.out.println((-b-Math.sqrt(dis))/(2*a));
        }
        else{
            System.out.println("COmplex(No real roots)");
        }
    }
}