import java.util.*;
public class Book {
    public int sNo;
    public String bookName;
    public String author;
    public int quantity;
    public int quantityCopy;

    Scanner sc = new Scanner(System.in);
    public Book(){
        System.out.print("Enter Serial No. of Book: ");
        this.sNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Book Name: ");
        this.bookName = sc.nextLine();

        System.out.print("Enter Author Name: ");
        this.author = sc.nextLine();

        System.out.print("Enter Quantity of Books: ");
        this.quantity = sc.nextInt();
        quantityCopy = this.quantity;
    }
}
