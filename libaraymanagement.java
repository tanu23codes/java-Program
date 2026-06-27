
import java.util.*;
class bookmanagement{
    private String bookname;
    private String bookauthor;
    private int bookid;
    void addnewlibaraymanagement(String bookname,String bookauthor,int bookid ){
        this.bookname=bookname;
        this.bookauthor=bookauthor;
        this.bookid=bookid;
    }
    void getbookdetail(){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter Bookname: ");
        bookname=sc.nextLine();
        System.out.println("Enter BookAuthor Name: ");
        bookauthor=sc.nextLine();
        System.out.println("Enter BookId: ");
        bookid=sc.nextInt();
    }
    void displaybookdetail(){
        System.out.println("    BOOK DETAILS     ");
        System.out.println("BOOK NAME:  "+bookname);
        System.out.println("BOOK AUTHOR NAME:  "+bookauthor);
        System.out.println("BOOK ID:  "+bookid);
    }
}
 class book{
    public static void main(String x[]) {
    bookmanagement b=new bookmanagement();
    b.getbookdetail();
    b.displaybookdetail();        
    }
}
