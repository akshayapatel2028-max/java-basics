public class Book {
    String title;
    int price;
}
class BookDemo{
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java";
        b1.price = 500;
        System.out.println(b1.title);
        System.out.println(b1.price);
    }
}
