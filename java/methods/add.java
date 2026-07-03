public class add {
    static void calculate(int a,int b){
        System.out.println("Sum: " + (a+b));
        System.out.println("Difference: " + (a-b));
        System.out.println("Product: " + (a*b));
        System.out.println("Quotient: " + (a/b));
    }
    public static void main(String[]args){
        calculate(10,20);
    }
    // calculate.close(); // This line is not valid for a static method
}
