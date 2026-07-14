import java.util.Scanner;
public class scan{
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter your name");
        int a = Sc.nextInt();
        System.out.println("enter number");
        int b = Sc.nextInt();
        System.out.println(a+b);
        Sc.close();
    }
}