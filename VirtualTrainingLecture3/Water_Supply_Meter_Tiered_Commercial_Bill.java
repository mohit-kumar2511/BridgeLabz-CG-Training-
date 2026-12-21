import java.util.Scanner;

public class Water_Supply_Meter_Tiered_Commercial_Bill {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Usage: ");
        int num=sc.nextInt();
        int total_charge;
        if(num<=15){
            total_charge=num*15;
            if(total_charge>100){
                total_charge-=100;
            }
            System.out.println("Usagee Charge: "+total_charge);
            return;

        }
        else if(num<=20){
            total_charge=num*15;
            System.out.println("Usage Charge: "+total_charge);
            return;
        }
        else if(num<=50){
            total_charge=(num-20)*28+300;
            System.out.println("Usage Charge: "+total_charge);
        }
        else if(num<=60){
            total_charge=(num-50)*42+1140;
            System.out.println("Usage Charge: "+total_charge);
        }
        else{
            total_charge=(num-50)*42+1140;
            System.out.println("Usage Charge: "+total_charge);
            double Levy=total_charge*0.12;
            System.out.println("Levy(12%): Rs "+Levy);
            double total=total_charge+Levy;
            System.out.println("Total Rs: "+total);
        }
    }
}
