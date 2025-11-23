import java.sql.SQLOutput;
import java.util.*;
public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("======================================================Welcome to Library================================================");
        System.out.println();
        System.out.println();
        System.out.println("                                                   Select from Given options                                            ");

        Books book = new Books();
        Students student = new Students();

        int choice1;
        int choice2;

        do{
            book.dispMenu();
            choice1 = sc.nextInt();

            switch(choice1){
                case 1:
                    Book b = new Book();
                    book.addBook(b);
                    break;

                case 2:
                    book.updateBookQty();
                    break;

                case 3:
                    System.out.println("Press 1 to search with Book Serial Number");
                    System.out.println("Press 2 to search with Book's Author Name.");
                    choice2 = sc.nextInt();
                    switch(choice2){
                        case 1:
                            book.searchBySno();
                            break;

                        case 2:
                            book.searchByAuthorName();
                            break;

                        default:
                            System.out.println("Invalid Press");
                    }

                case 4:
                    book.showAllBooks();
                    break;

                case 5:
                    Student s = new Student();
                    student.register(s);
                    break;

                case 6:
                    student.showAllStudents();
                    break;

                case 7:
                    student.checkOutBook(book);
                    break;

                case 8:
                    student.checkInBook(book);
                    break;

                default:
                    System.out.println("Enter Between 0 to 8.");
            }
        }
        while(choice1 !=0);
    }
}
