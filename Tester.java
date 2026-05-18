
public class Tester
{
    public static void main(String[] args)
    {

        Book book1 = new Book("Harry Potter", "J.K Rowling", 89.9, 500);
        Book book2 = new Book("The Hobbit", "J.R.R Tolkien", 75.5, 320);


        book1.printDetails();
        System.out.println();

        book2.printDetails();
        System.out.println();


        book1.setPrice(99.9);


        book1.printDetails();
    }
}