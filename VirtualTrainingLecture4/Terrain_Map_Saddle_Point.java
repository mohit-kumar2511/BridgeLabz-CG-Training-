import java.util.Scanner;

public class Terrain_Map_Saddle_Point {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] mat=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                mat[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int idx=-1;
            for(int j=0;j<n;j++){
                if(mat[i][j]<min){
                    idx=j;
                    min=mat[i][j];
                }
            }
            int max=Integer.MIN_VALUE;
            for(int j=0;j<n;j++)max=Math.max(max, mat[j][idx]);
            if(min==max){
                System.out.println(min+" Row "+(i+1)+" Col "+ (idx+1));
                return;
            }
        }
        System.out.println("There is no saddle point");
    }
}
