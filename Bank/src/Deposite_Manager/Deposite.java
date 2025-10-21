package Deposite_Manager;
import Mony_details.*;
import java.util.Scanner;
import History_manager.*;
public class Deposite extends Mony {

	   public void Enterdeposite(){
	   Deposite obj = new Deposite();
	   
	   Scanner sc = new Scanner(System.in);
	   double d;
	   System.out.println("Enter the deposite amount");
	   d =sc.nextDouble();
	   obj.setD(d);
	   System.out.println("Deposite anount is: " + d);
	   History.DepositeHistory(d);
	   
	   
	   }

}
