package reports;
import transaction.Account;
public class TransactionReport
{
 public void generatereport(Account a)
 {
  System.out.println("Transaction report:");
  System.out.println("Account number:"+a.getaccountnumber());
  System.out.println("Balance:"+a.getbalance());
 }
}