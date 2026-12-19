
import java.util.Scanner;
class HotelRoomTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Room = sc.next();
        int Nights = sc.nextInt();
        int peakSeason = sc.nextInt();
        int Weekend = sc.nextInt();
        int breakfast = sc.nextInt();
        double rate = 0;
        if (Room.equals("S")) {
            rate = 2500;
        }
        else if (Room.equals("D")) {
            rate = 4000;
        }
        else if (Room.equals("U")) {
            rate = 7000;
        }
        if (peakSeason == 1) {
            rate = rate + (rate * 0.25);
        }
        if (Weekend == 1) {
            rate = rate + 500;
        }
        if (breakfast == 1) {
            rate = rate + 350;
        }
        double total = rate * Nights;
        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("%d-Night Total: Rs %.2f%n", Nights, total);
    }
}
