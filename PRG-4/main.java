import transaction.Account;
import reports.TransactionReport;
class main
{
public static void main(String [] args)
{
Account a=new Account(101,5000);
a.deposit(2000);
a.withdraw(1000);
TransactionReport r=new TransactionReport();
r.generatereport(a);
System.out.println("Kruthika Kadam-1WN25CS117");
}
}