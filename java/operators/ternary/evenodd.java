public class evenodd {
    public static void main(String[] args) {
    int num1 = 10;
    int num2 = 11;
    if (num1%2==0 && num2%2==0){
        System.out.println("both numbers are even");
    }else if (num1%2==0){
        System.out.println("num1 is even");
    }
    else if (num2%2==0){
        System.out.println("num2 is even");
    }
    else{
        System.out.println("both numbers are odd");
}
    }
}