import java.util.*;
class BusRoute
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> stops = new LinkedList<String>();
        int ch, pos;
        String name;
        System.out.println("Kruthika Kadam-1WN25CS117");
        System.out.println("\n1. Add Beginning");
        System.out.println("2. Add End");
        System.out.println("3. Add Position");
        System.out.println("4. Remove Name");
        System.out.println("5. Remove Position");
        System.out.println("6. Search");
        System.out.println("7. Display");
        System.out.println("8. Exit");

        while (true)
        {
           
            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch)
            {
                case 1:
                    System.out.print("Enter stop: ");
                    name = sc.nextLine();
                    stops.addFirst(name);
                    System.out.println("Stop added successfully");
                    break;

                case 2:
                    System.out.print("Enter stop: ");
                    name = sc.nextLine();
                    stops.addLast(name);
                    System.out.println("Stop added successfully");
                    break;

                case 3:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter stop: ");
                    name = sc.nextLine();

                    if (pos >= 1 && pos <= stops.size() + 1)
                    {
                        stops.add(pos - 1, name);
                        System.out.println("Stop added successfully");
                    }
                    else
                        System.out.println("Invalid position");
                    break;

                case 4:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();

                    if (stops.remove(name))
                        System.out.println("Stop deleted successfully");
                    else
                        System.out.println("Stop not found");
                    break;

                case 5:
                    System.out.print("Enter position: ");
                    pos = sc.nextInt();

                    if (pos >= 1 && pos <= stops.size())
                    {
                        stops.remove(pos - 1);
                        System.out.println("Stop deleted successfully");
                    }
                    else
                        System.out.println("Invalid position");
                    break;

                case 6:
                    System.out.print("Enter stop name: ");
                    name = sc.nextLine();

                    if (stops.contains(name))
                        System.out.println("Stop found");
                    else
                        System.out.println("Stop not found");
                    break;

                case 7:
                    System.out.println("Bus Route: " + stops);
                    break;

                case 8:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
     }
 }
