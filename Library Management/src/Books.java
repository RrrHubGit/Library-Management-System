import java.util.*;
public class Books {
    Book theBooks[] = new Book[50];
    public static int count;

    Scanner sc = new Scanner(System.in);
    public int compareBookObject(Book b1,Book b2){
        if(b1.bookName.equalsIgnoreCase(b2.bookName)){
            System.out.println("Book of this name Already Exists..");
            return 0;
        }
        if(b1.sNo == b2.sNo){
            System.out.println("Book of this serial No Already Exists...");
            return 0;
        }
        return 1;
    }

    public void addBook(Book b){
        for(int i=0;i<count;i++){
            if(this.compareBookObject(b,this.theBooks[i])==0) return;
        }
        if(count<50){
            theBooks[count] = b;
            count++;
        }else{
            System.out.println("No space to add Books...");
        }
    }

    public void searchBySno(){
        System.out.println("\t\t\t\tSearch By Serial Number\n");

        int sNo;
        System.out.print("Enter Serial No of Book: ");
        sNo = sc.nextInt();
        int flag =0;
        System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");
        for(int i=0;i<count;i++){
            if(sNo==theBooks[i].sNo){
                System.out.println(
                        theBooks[i].sNo+"\t\t"
                        +theBooks[i].bookName+"\t\t"
                        +theBooks[i].author+"\t\t"
                        +theBooks[i].quantityCopy+"\t\t"
                        +theBooks[i].quantity
                );
                flag++;
            }
            if(flag==0) {
                System.out.println("No Book for Serial No " + sNo + " found.");
            }
        }
    }

    public void searchByAuthorName(){
        System.out.println("\t\t\t\tSearch By Serial Number\n");

        sc.nextLine();
        System.out.print("Enter Serial No of Book: ");
        String name = sc.nextLine();
        int flag =0;
        System.out.println("S.No\t\tName\t\tAuthor\t\tAvailable Qty\t\tTotal Qty");
        for(int i=0;i<count;i++){
            if(name.equals(theBooks[i].author)){
                System.out.println(
                        theBooks[i].sNo+"\t\t"
                                +theBooks[i].bookName+"\t\t"
                                +theBooks[i].author+"\t\t"
                                +theBooks[i].quantityCopy+"\t\t"
                                +theBooks[i].quantity
                );
                flag++;
            }
            if(flag==0) {
                System.out.println("No Book for Author name as " + name + " found.");
            }
        }
    }
    public void showAllBooks(){

        System.out.println("\n\t\t\t\tSHOWING ALL BOOKS\n");

        System.out.printf("%-10s %-25s %-25s %-15s %-15s\n",
                "S.No", "Name", "Author", "Avail Qty", "Total Qty");

        System.out.println("---------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < count; i++) {
            System.out.printf("%-10d %-25s %-25s %-15d %-15d\n",
                    theBooks[i].sNo,
                    theBooks[i].bookName,
                    theBooks[i].author,
                    theBooks[i].quantityCopy,
                    theBooks[i].quantity
            );
        }
    }

    public void updateBookQty(){
        System.out.println("\t\t\t\tUPGRADE QUANTITY OF A BOOK\n");
        System.out.println("Enter Serial No of Book");

        int sNo = sc.nextInt();
        for (int i = 0; i < count; i++) {

            if (sNo == theBooks[i].sNo) {
                System.out.println("Enter No of Books to be Added:");

                int add = sc.nextInt();
                theBooks[i].quantity += add;
                theBooks[i].quantityCopy += add;
                return;
            }
        }
    }

    public void dispMenu(){
        System.out.println("========================================================================================================================");
        System.out.println();
        System.out.println("Press 1 to Add New Book....");
        System.out.println("Press 2 to Update Quantity of a Book....");
        System.out.println("Press 3 to to search a Book....");
        System.out.println("Press 4 to show All Books....");
        System.out.println("Press 5 to Register a new Student ....");
        System.out.println("Press 6 to Show All registered Students....");
        System.out.println("Press 7 check Out Book....");
        System.out.println("Press 8 check In Book....");
        System.out.println("Press 0 to Exit Application....");
        System.out.println();
        System.out.println("****************************************************************************************************************************");
        System.out.println();
    }

    public int isAvailable(int sNo){
        for(int i=0;i<count;i++){
            if(sNo==theBooks[i].sNo){
                if(theBooks[i].quantityCopy>0){
                    System.out.println("Book is available");
                    return i;
                }
                System.out.println("Book is Unavailable");
                return -1;
            }
        }
        System.out.println("No Book of serial number" + sNo+" is Available in Library:");
        return -1;
    }

    public Book checkOut(){
        System.out.println("Enter serial Number of Book to be checked out.");
        int sNo = sc.nextInt();
        int idx = isAvailable(sNo);

        if(idx != -1){
            theBooks[idx].quantityCopy--;
            return theBooks[idx];
        }
        return null;
    }

    public void checkIn(Book b){
        for(int i=0;i<count;i++){
            if(b.equals(theBooks[i])){
                theBooks[i].quantityCopy++;
                return;
            }
        }
    }
}
