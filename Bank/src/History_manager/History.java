package History_manager;

public class History {
	 public static int a;
     public static double [] d = new double[20];
     public static double [] w = new double[20];

     public static void DepositeHistory(double dp){
      for(int i=0;i<1;i++){
         d[a] =dp;
         a++;
      }
    }
   
     public static void WidrawalHistory(double wd){
      for(int i=0;i<1;i++){
         w[a] =wd;
         a++;
      }
    }

    public void getDepositeHistory(){
      for(int i=0;i<20;i++){
         System.out.println("Deposite history is: " +  d[i]);
       }
    }
      
     public void getwidrawalHistory(){
      for(int i=0;i<20;i++){
         System.out.println("Widrawal history is: " + w[i]);
       }
    }
}
