import java.util.Scanner;

public class Buy_and_sell {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        int max=0;
        int buy=arr[0];
        int currbuy=arr[0];
        int currsell=-1;
        for(int i=1;i<n;i++){
            if((arr[i]-buy)>max){
                max=arr[i]-buy;
                currbuy=buy;
                currsell=arr[i];
            }
            if(arr[i]<buy)buy=arr[i];
        }
        System.out.println(max+"we buy at: "+currbuy+" and we sell it on:  "+currsell);

    }
}
