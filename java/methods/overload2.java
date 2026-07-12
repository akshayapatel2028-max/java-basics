public class overload2 {
    static void names(String name,int age){
        System.out.println("my name="+name);
        System.out.println("my age="+age);
    }
    static void names(String name,int age,int marks){
        System.out.println("my name="+name);
        System.out.println("my age="+age);
        System.out.println("my marks="+marks);
    }
    public static void main(String[]args){
        names("Alice", 20, 85);
        names("Bob", 22, 90);
    }
}