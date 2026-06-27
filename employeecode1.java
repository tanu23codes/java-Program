import java.util.*;
class employeecode1{
    private String name;
    private int id;
    private int sal;
    private String address;
    void addnewemployeecode1(String name,int id,int sal,String address){
        this.name=name;
        this.id=id;
        this.sal=sal;
        this.address=address;
    }    
    
    void getdata(){
    Scanner sc=new Scanner(System.in);

    System.out.println("Enter name of employee: ");
    name=sc.nextLine();

    System.out.println("Enter id of employee: ");
    id=sc.nextInt();

    System.out.println("Enter salary of employee: ");
    sal=sc.nextInt();

    sc.nextLine(); 

    System.out.println("Enter address of employee: ");
    address=sc.nextLine();
}
void displaydata(){
    System.out.println("----- Employee Details -----");
    System.out.println("Name    : " + name);
    System.out.println("ID      : " + id);
    System.out.println("Salary  : " + sal);
    System.out.println("Address : " + address);
}
    public static void main(String x[]){
        employeecode1 emp= new employeecode1();
        emp.getdata();
        emp.displaydata();
    }
}
