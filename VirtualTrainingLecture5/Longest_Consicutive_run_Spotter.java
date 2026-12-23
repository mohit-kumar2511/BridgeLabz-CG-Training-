import java.util.Arrays;
import java.util.Scanner;

public class Longest_Consicutive_run_Spotter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)arr[i]=sc.nextInt();
        Arrays.sort(arr);
        int ans=1;
        int curr=1;
        for(int i=1;i<n;i++){
            if(arr[i]==arr[i-1])continue;
            if(arr[i]==arr[i-1]+1)curr++;
            ans=Math.max(ans,curr);
        }
        System.out.println(ans);
    }
}
