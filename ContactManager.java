import java.util.LinkedList;
import java.util.Scanner;

/*
LinkedList is used because contacts can be
inserted and deleted dynamically.
*/

public class ContactManager {

    static LinkedList<String> contacts = new LinkedList<>();

    public static void manageContacts(){

        Scanner sc = new Scanner(System.in);

        System.out.println("\n--- CONTACT MANAGER ---");
        System.out.println("1. Add Contact");
        System.out.println("2. View Contacts");

        int choice = sc.nextInt();
        sc.nextLine();

        if(choice == 1){

            System.out.print("Enter Contact Name: ");
            String name = sc.nextLine();

            contacts.add(name);

            System.out.println("Contact Added!");

        }

        else if(choice == 2){

            System.out.println("\nSaved Contacts:");

            for(String c : contacts){

                System.out.println(c);

            }

        }

    }

}