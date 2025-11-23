import java.util.*;
public class Students {
    Scanner sc = new Scanner(System.in);
    Student[] theStudents = new Student[100];
    public static int count=0;

    public void register(Student s){
        for(int i=0;i<count;i++){
            if(s.regNum.equalsIgnoreCase(theStudents[i].regNum)){
                System.out.println("Student of Reg. Num "+s.regNum+" is Already registerd.");
                return;
            }
        }
        if(count<100){
            theStudents[count] = s;
            count++;
        }
    }

    public void showAllStudents(){
        System.out.println("Student Name\t\tReg Number");
        for (int i = 0; i < count; i++) {
            System.out.println(theStudents[i].studentName
                    + "\t\t" + theStudents[i].regNum
            );
        }
    }

    public int isStudent(){
        System.out.print("Enter Reg. Number : ");
        String regNum = sc.nextLine();

        for(int i=0;i<count;i++){
            if(regNum.equalsIgnoreCase(theStudents[i].regNum)){
                return i;
            }
        }

        System.out.println("Student is not registered ..");
        System.out.println("Get registered first..");
        return -1;
    }

    public void checkOutBook(Books book){
        int id = this.isStudent();

        if(id != -1){
            System.out.println("Checking out..");
            book.showAllBooks();
            Book b = book.checkOut();
            System.out.println("checking out...");
            if(b!=null){
                if(theStudents[id].booksCount<=3){
                    System.out.println("adding Book");
                    theStudents[id].borrowedBooks[theStudents[id].booksCount] = b;
                    theStudents[id].booksCount++;
                    return;
                }else{
                    System.out.println("Student can't borrow more than 3 Books.");
                    return;
                }
            }
            System.out.println("Book is not Available..");
        }
    }

    public void checkInBook(Books book){
        int id = this.isStudent();
        if(id != -1){
            System.out.println("S.No\t\t\tBook Name\t\t\tAuthor Name");

            Student s = theStudents[id];
            for(int i=0;i<s.booksCount;i++){
                System.out.println(s.borrowedBooks[i].sNo + "\t\t\t"
                                + s.borrowedBooks[i].bookName + "\t\t\t"
                                + s.borrowedBooks[i].author
                );
            }
            System.out.println(
                    "Enter Serial Number of Book to be Checked In:");

            int sNo = sc.nextInt();

            for (int i = 0; i < s.booksCount; i++) {
                if (sNo == s.borrowedBooks[i].sNo) {
                    book.checkIn(s.borrowedBooks[i]);
                    s.borrowedBooks[i] = null;
                    return;
                }
            }

            System.out.println("Book of Serial No " + sNo + "not Found");
        }
    }
}
