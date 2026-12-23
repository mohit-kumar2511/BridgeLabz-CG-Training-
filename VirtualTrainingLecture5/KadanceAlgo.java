import java.util.Scanner;

public class KadanceAlgo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int curr=arr[0];
        for(int i=1;i<n;i++){
            if(curr<0)curr=arr[i];
            else curr+=arr[i];
            max=Math.max(curr,max);
        }
        System.out.println(max);
    }
}
