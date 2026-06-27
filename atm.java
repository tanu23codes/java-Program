import java.util.*;

import javax.xml.transform.Source;

public class atm {
    private int ano;
    private int pin;
    public void  setdeposite (){
        pin=1234;
    }
    void getdeposite(){
        int amount;
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter deposite value: ");
       amount=sc.nextInt();
       ano=ano+amount;
       System.out.println("Balance= "+ano);
    }
    void getwithdraw(){
        int amount;
       Scanner sc=new Scanner(System.in);
       System.out.println("Enter withdraw value: ");
       amount=sc.nextInt();
       ano=ano-amount;
       System.out.println("Balance= "+ano);
    }   
}
    
        public static void main(String x[]){
            char ch;
            int atm ;
            int pin;
            
            System.out.println("");

        }




