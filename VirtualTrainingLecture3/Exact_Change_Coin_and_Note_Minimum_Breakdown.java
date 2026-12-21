import java.util.*;
public class Exact_Change_Coin_and_Note_Minimum_Breakdown {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Paid Rs: ");
        int Rs=sc.nextInt();
        System.out.print("Ticket fare: Rs ");
        int price=sc.nextInt();
        int[] Arr={500,200,100,50,20,10,5,2,1};
        int change=Rs-price;
        int idx=0;
        System.out.println("Change Owed: Rs"+change);
        while(change>0){
            if(change>=Arr[idx]){
                int notecount=change/Arr[idx];
                change=change%Arr[idx];
                System.out.print(Arr[idx]+"X"+notecount+" ");
            }
            idx++;
        }

    }
}
