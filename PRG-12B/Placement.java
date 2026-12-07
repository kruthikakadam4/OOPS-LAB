import java.util.*;
class Student
{
    String USN, Name, Branch;
    double CGPA;
    Student(String usn, String name, String branch, double cgpa)
    {
        USN = usn;
        Name = name;
        Branch = branch;
        CGPA = cgpa;
    }
    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println();
    }
}
class Placement
{
    public static void main(String args[])
    {   System.out.println("Kruthika Kadam-1WN25CS117");
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<Student>();
        HashMap<String, Student> map = new HashMap<String, Student>();
        int ch;
        String usn, name, branch;
        double cgpa;
        System.out.println("\n1. Register Student");
        System.out.println("2. Search Student");
        System.out.println("3. Remove Student");
        System.out.println("4. Display Students");
        System.out.println("5. Exit");

        while (true)
        {
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();
            switch (ch)
            {
                case 1:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();
                    if (map.containsKey(usn))
                        System.out.println("Student already registered");
                    else
                    {
                        System.out.print("Enter Name: ");
                        name = sc.nextLine();
                        System.out.print("Enter Branch: ");
                        branch = sc.nextLine();
                        System.out.print("Enter CGPA: ");
                        cgpa = sc.nextDouble();
                        Student s = new Student(usn, name, branch, cgpa);
                        list.add(s);
                        map.put(usn, s);
                        System.out.println("Student registered successfully");
                    }
                    break;
                case 2:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();
                    if (map.containsKey(usn))
                        map.get(usn).display();
                    else
                        System.out.println("Student not found");
                    break;
                case 3:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();
                    if (map.containsKey(usn))
                    {
                        Student s = map.remove(usn);
                        list.remove(s);
                        System.out.println("Student removed successfully");
                    }
                    else
                        System.out.println("Student not found");
                    break;
                case 4:
                    Iterator<Student> it = list.iterator();
                    while (it.hasNext())
                    {
                        Student s = it.next();
                        s.display();
                    }
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
