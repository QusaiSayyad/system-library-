public class Book
{
    private String title;
    private String author;
    private double price;
    private int pages;


    public Book(String title, String author, double price, int pages)
    {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
    }


    public String getTitle()
    {
        return title;
    }

    public String getAuthor()
    {
        return author;
    }

    public double getPrice()
    {
        return price;
    }

    public int getPages()
    {
        return pages;
    }


    public void setTitle(String title)
    {
        this.title = title;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public void setPages(int pages)
    {
        this.pages = pages;
    }


    public void printDetails()
    {
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("Price: " + getPrice());
        System.out.println("Pages: " + getPages());
    }
}