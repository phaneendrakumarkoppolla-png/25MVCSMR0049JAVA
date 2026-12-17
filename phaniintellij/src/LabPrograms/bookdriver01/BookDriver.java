package LabPrograms.bookdriver01;
class Book{
    int bookId;
    String bookName;
    String author;
    double price;

    Book(){
        bookId=101;
        bookName="Unknown";
        author="Unknown";
        price=0.0;

    }

    public Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

     Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

     Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }
    void Display(){
        System.out.println("Book ID   : "+ bookId);
        System.out.println("Book Name : "+ bookName);
        System.out.println("Author    : "+ author);
        System.out.println("Price     : "+ price);
        System.out.println("----------------------------");
    }

}
public class BookDriver {
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book(104,"java programming","james gosling",650.50);
        Book b3=new Book(105,"python programming");
        Book b4=new Book(107,"effective java","joshua bloch");
        b1.Display();
        b2.Display();
        b3.Display();
        b4.Display();
    }
}
