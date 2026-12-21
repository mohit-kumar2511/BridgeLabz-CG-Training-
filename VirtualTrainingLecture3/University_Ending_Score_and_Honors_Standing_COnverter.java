import java.util.Scanner;

public class University_Ending_Score_and_Honors_Standing_COnverter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sub1=sc.nextInt();
        int sub2=sc.nextInt();
        int sub3=sc.nextInt();
        double percentage=(sub1+sub2+sub3)/3;
        double score=percentage/10.0;
        if(sub1<40&&sub2<40&&sub3<40){
            System.out.println("Percentage:"+percentage+"%");
            System.out.println("Score: "+score+"/10" );
            System.out.println("fail");
        }
        else if(score>=8.5){
            System.out.println("Percentage:"+percentage+"%");
            System.out.println("Score: "+score+"/10" );
            System.out.println("Standing: First Division with Distinction");

        }
        else if(score>=6.0){
            System.out.println("Percentage:"+percentage+"%");
            System.out.println("Score: "+score+"/10" );
            System.out.println("First Division");
        }
        else if(score>=4.0){
            System.out.println("Percentage:"+percentage+"%");
            System.out.println("Score: "+score+"/10" );
            System.out.println("Pass");
        }

    }
}
