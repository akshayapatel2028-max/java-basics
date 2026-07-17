public class car {
    String brand;
    String model;
    String color;
}   
class details{ 
    public static void main(String[] args) {
        
        car c1=new car();
        c1.brand="BMW";
        c1.model="X5";
        c1.color="Black";
        car c2 =new car();
        c2.brand="Audi";
        c2.model="A6";
        c2.color="White";
        car c3 =new car();
        c3.brand="Mercedes";
        c3.model="S-Class";
        c3.color="Silver";
        System.out.println("Car 1: " + c1.brand + " " + c1.model + " " + c1.color);
        System.out.println("Car 2: " + c2.brand + " " + c2.model + " " + c2.color);
        System.out.println("Car 3: " + c3.brand + " " + c3.model + " " + c3.color);
    }
}