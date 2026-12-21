import java.util.*;
public class Smart_Thermostate_Seasonal_Energy_mode {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Write season name");
        String str=sc.next();
        System.out.println("Write temprature in celcius");
        int temp=sc.nextInt();
        if(str.equals("S")){
            System.out.println("Season Summer");
            if(temp>28)System.out.println("High Cool");
            else if(temp>=23&&temp<=28)System.out.println("Eco cool");
            else System.out.println("fan only");
        }
        else{
            System.out.println("Season Winter");
            if(temp<16)System.out.println("High Heat");
            else if(temp>=16&&temp<=22)System.out.println("Eco Heat");
            else System.out.println("fan only");
        }

    }
}
