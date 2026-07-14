import java.util.Scanner;
public class details {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your name");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");
        System.out.println("enter your age");
        int age = sc.nextInt();
    System.out.println("You are " + age + " years old.");
    System.out.println("class");
    String classname = sc.next();
    System.out.println("You are in class " + classname + ".");
    }
}