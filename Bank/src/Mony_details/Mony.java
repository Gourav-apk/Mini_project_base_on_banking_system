package Mony_details;

public class Mony {
    public static double blance ;  
    public static double deposite;
    public static double wid ; 

    public void setB(double blance){
    this.blance =blance;
    }
    
    public void setD(double deposite){
    this.blance =this.blance+deposite;
    }
  
    public void setW(double wid){
        if(this.blance<=0){
           System.out.println("Your are bank blance is Low");
         }
        else{
             if(this.blance>=wid){  
               this.blance =this.blance -wid;
                 System.out.println("Widrawal successfully");
              }
             else
               System.out.println("Your are bank blance is very low: " + this.blance);
         }
    }

    public double getB(){
    return blance;
    }
    
    public double getD(){
    return deposite;
    }
  
}

