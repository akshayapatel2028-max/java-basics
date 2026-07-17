class student {
    String name;
    int age;
    String branch;
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Branch:"+branch);
    }
}
public class Main{
    public static void main(String[] args) {
        student s1 = new student();
        s1.name = "lucky";
        s1.age = 19;
        s1.branch = "CSE";
        student s2 = new student();
        s2.name = "vishnu";
        s2.age = 21;
        s2.branch = "cse";
        student s3 = new student();
        s3.name = "viyaa";
        s3.age = 143;
        s3.branch = "love";
        s1.display();
        s2.display();
        s3.display();
    System.out.println();
    }
}