import java.util.*;

public class ContactBook {
    public static void main(String args[]) {
        HashMap<String, String> contacts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n1. Add Contact\n2. Search Contact \n3. Display All\n4. Exit");
            System.out.print("Enter choice : ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name : ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone : ");
                    String phone = sc.nextLine();
                    contacts.put(name, phone);
                    System.out.println("Contact added!");
                    break;
                
                case 2:
                    System.out.print("Enter name to search : ");
                    String search = sc.nextLine();
                    if (contacts.containsKey(search)) {
                        System.out.println("Phone : " + contacts.get(search));
                    } else {
                        System.out.println("Contact not found");
                    }
                    break;
                case 3:
                    System.out.println("All contacts");
                    for ( String key : contacts.keySet()) {
                        System.out.println(key + " -> " + contacts.get(key));
                    }
                    break;
                case 4:
                    System.out.println("Exiting ....");
                    sc.close();
                    return;

                default :
                    System.out.println("Invalid choice!");
            }
        }
    }
}