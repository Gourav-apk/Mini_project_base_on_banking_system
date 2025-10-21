package Bank_manage;
import java.util.Scanner;
import Widrawal_manager.*;
import Deposite_Manager.*;
import Check_blace_manager.*;
import History_manager.*;

public class Start_bank {

	 public static void main(String []args){
	     int choice;
	     do{
		      System.out.println(".............................*....Banking system....*...........................");
		      
		     System.out.println(".............There are options...............");
		     System.out.println("1.Widrawal");
		     System.out.println("2.Deposite");
		     System.out.println("3.Check blance");
		     System.out.println("4.Deposite history");
		     System.out.println("5.Widrawal history");
		     System.out.println("Enter 6 for closing bank");
		     Scanner sc = new Scanner(System.in);
		     choice = sc.nextInt();
		     switch(choice){
		        case 1:
		               Widrawal obj =new Widrawal();
		               obj.EnterWidrawal();
		      
		        break;  
		        case 2:
		               Deposite obj1 =new Deposite();
		               obj1.Enterdeposite();
		      
		        break;  
		        case 3:
		               Check_blance obj2 =new Check_blance();
		               obj2.ShowBlance();
		               
		        break;

		        case 4:
		               History d =new History();
		               d.getDepositeHistory();
		      
		        break;  
		        case 5:
		                History w = new History();
		                w.getwidrawalHistory();
		               
		        break;        

		        default:
		           System.out.println("Wrong choice. Please Try again");  
		      }
		     
		    }while(choice<6);

	     
    }
}
