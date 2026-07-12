public class Main {
static int calculate(int a,int b){
return a+b;
}
public static void main(String[]args) {
    int total=calculate(10,20); // calling the method
    int finalResult=total+200;
    System.out.println("Final value: " + finalResult);
    System.out.println("Total value: " + total);
}
    }