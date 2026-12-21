
import java.util.Scanner;
public class Train_Arrival_24hours_time_Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your departure time (HH:MM)");
        String Departure = sc.next();
        System.out.println("Enter your travel duration in minutes");
        int min = sc.nextInt();
        String[] time = Departure.split(":");
        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);
        int total = (hour * 60) + minute + min;
        int days = total / 1440;
        int remaining = total % 1440;
        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;
        System.out.println("Arrival Hours"+
                arrivalHour+ "Arrival Minutes "+arrivalMinute+"Arrival Days "+ days);

    }
}
