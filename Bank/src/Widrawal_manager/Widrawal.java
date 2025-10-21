package Widrawal_manager;
import java.util.Scanner;
import History_manager.*;
import Mony_details.*;

public class Widrawal  extends Mony{
	
	  public double [] widrawalHistory = new double[20];
	         
	 public void EnterWidrawal(){
	 Scanner sc = new Scanner(System.in);
	   
	  Widrawal wd = new Widrawal();
	   
	  System.out.println("Enter  the amount");
	  double w =sc.nextDouble();
	  System.out.println("Widrawal amount is: " + w);
	  wd.setW(w);
	  History.WidrawalHistory(w);
	 }

}
