import java.util.Scanner;

public class Combined_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Write Permission Code:");
        int num=sc.nextInt();
        if(num==1){
            System.out.print("View: Yes | ");
            System.out.print("Edit: No | ");
            System.out.println("Delete: No");
        }
        else if(num==2){
            System.out.print("View: No | ");
            System.out.print("Edit: Yes | ");
            System.out.println("Delete: No");
        }
        else if(num==4){
            System.out.print("View: No | ");
            System.out.print("Edit: No | ");
            System.out.println("Delete: Yes");
        }
        else if(num==3){
            System.out.print("View: Yes | ");
            System.out.print("Edit: Yes | ");
            System.out.println("Delete: No");
        }
        else if(num==5){
            System.out.print("View: Yes | ");
            System.out.print("Edit: No | ");
            System.out.println("Delete: Yes");
        }
        else if(num==6){
            System.out.print("View: No | ");
            System.out.print("Edit: Yes | ");
            System.out.println("Delete: Yes");
        }
        else if(num==7){
            System.out.print("View: Yes | ");
            System.out.print("Edit: Yes | ");
            System.out.println("Delete: Yes");
        }
        else{
            System.out.print("View: No | ");
            System.out.print("Edit: No |  ");
            System.out.println("Delete: No");
        }
    }
}
