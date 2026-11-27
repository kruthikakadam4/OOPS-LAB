package transaction;
public class Account
{
 int accountnumber;
 double balance;
 public Account(int number,double bal)
 {
 accountnumber=number;
 balance=bal;
}
public void deposit(double amount)
{
 balance=balance+amount;
 System.out.println("Deposited Amount:"+amount);
}
public void withdraw(double amount)
{
if(amount<=balance)
{
 balance=balance-amount;
 System.out.println("Withdrawn Amount:"+amount);
}
else
  System.out.println("Insufficient balance.");
}
public double getbalance()
{
 return balance;
}
public int getaccountnumber()
{
 return accountnumber;
 }
}  
 
