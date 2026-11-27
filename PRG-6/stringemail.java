import java.util.Scanner;
class stringemail{
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter an email address:");
  String email=sc.nextLine();
  
  System.out.println("Length:"+email.length());
  
  int pos=email.indexOf('@');
  String username=email.substring(0,pos);
  System.out.println("Username:"+username);
  
  String domain=email.substring(pos+1);
  System.out.println("Domain:"+domain);
  
  if(domain.equals("bmsce.ac.in"))
    System.out.println("Email belongs to institution");
  else
   System.out.println("Email does not belong to institution");
   
  System.out.println("Lowercase:"+email.toLowerCase());
  
  System.out.print("Enter a prefix:");
  String prefix=sc.nextLine();
  if(email.startsWith(prefix))
    System.out.println("Email starts with prefix");
  else
   System.out.println("Email does not start with prefix");
  
  if(email.endsWith("bmsce.ac.in"))
    System.out.println("Valid domain");
  else
    System.out.println("Invalid domain");
 
 String updated=email.replace("bmsce.ac.in","cse.bmsce.ac.in");
 System.out.println("Updated email:"+updated);
 
 System.out.print("Enter a sequence:");
 String seq=sc.nextLine();
 if(email.contains(seq))
   System.out.println("Email contains sequence");
 else
  System.out.println("Email does not contain sequence");
  
 System.out.println("Trimmed email:"+email.trim());
 
 System.out.print("Enter another email address:");
 String email2=sc.nextLine();
 if(email.equalsIgnoreCase(email2))
  System.out.println("Both emails are identical");
 else
  System.out.println("Both emails are not identical");
  
 System.out.println("Kruthika Kadam-1WN25CS117");
 
   
 sc.close();
 }
}
  
  

  
  
  




 




