// Combining Encapsulation and abstraction together 
// Project title : Mini Bank System
// Technologies used : Java [Encapsulation,abstraction,Constructor]
import java.util.*;
abstract class accountdetails{
   private String accountNumber;
   private double balance;
   public accountdetails(String accNumber,double balancee){
      this.accountNumber=accNumber;
      this.balance=balancee;
   }
   public double getBalance(){
      return balance;
   }
   public void setBalance(double balance){
      this.balance=balance;
   }
   abstract void deposit(double amount);
   abstract double withdrawl(double amount);
   
   
}
class checking extends accountdetails{
    public checking(String accountNumber,double balance){
        super(accountNumber,balance);
    }
    public void deposit(double amount){
        if(amount>0){
           setBalance(getBalance()+amount);
           System.out.println("Total Amount in account is "+getBalance()+" Amount deposited in account is "+amount);
        }
        else{
           System.out.println("Entered amount is ineligible to add ");
        }       
    }
    public double withdrawl(double amount ){
         if(amount>0 && amount<=getBalance()){
             setBalance(getBalance()-amount);
             return getBalance();
         }
         else{
             System.out.println("Insufficient funds ");
             return getBalance();
         }
    }
  
}
class bank{
       public static void main(String[] args){
          Scanner in=new Scanner(System.in);
          System.out.print("Enter account number ");
          String accountNumber=in.next();
          System.out.print("Enter account balance ");
          double balance=in.nextDouble();
          checking obj=new checking(accountNumber,balance);
          System.out.println("Enter the amount to be deposited ");
          double deposit=in.nextInt();
          obj.deposit(deposit);
          System.out.println("Enter the amount to be withdrawl ");
          double withdrawlamount=in.nextInt();
          System.out.println("Total account balance after withdrawl "+obj.withdrawl(withdrawlamount));
       }
}
