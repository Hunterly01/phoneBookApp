import Exceptions.NoResultFoundException;
import PIA.Contact;
import PIA.Phonebook;
import PIA.Phonebooks;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static  Phonebooks phonebooks = new Phonebooks();

    public static void main(String[] args) {
        System.out.println("Welcome to Phonebook App");
        boolean hunterly = true;
        while (hunterly) {
            menu();
            String option = input.nextLine();
            switch (option) {
                case "1": createPhonebook(); break;
                case "2": addContactToPhonebook(); break;
                case "3": viewPhonebook();  break;
                case "4": searchContact();  break;
                case "5": deleteContactFromPhonebook();  break;
                case "6": displayAllPhonebook();  break;
                case "0": System.out.println("Bye!");
                    hunterly = false;
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        }

    }


    private static void createPhonebook () {
        System.out.println("Enter Phonebook name");
        String name = input.nextLine();
        Phonebook phonebook = new Phonebook();
        phonebook.setName(name);
        phonebooks.addPhonebook(phonebook);
        System.out.println("Phonebook created");
    }

    private static void addContactToPhonebook () {
           try {
               System.out.println("Enter Phonebook name");
               String name = input.nextLine();
               Phonebook phonebook = phonebooks.getPhonebook(name);

               System.out.println("Enter contact name");
               String Contactname = input.nextLine();
               System.out.println("Enter contact Phone number");
               String phoneNumber = input.nextLine();
               System.out.println("Enter contact Email");
               String email = input.nextLine();

               Contact contact = new Contact(Contactname, phoneNumber, email);
               phonebook.addContact(contact);
               System.out.println("contact added successfully");
           } catch (NoResultFoundException e) {
               System.out.println("PhoneBook not found");
           }
    }
    private static void viewPhonebook () {
        try {
            System.out.println("Enter Phonebook name to view");
            String name = input.nextLine();
            Phonebook phonebook = phonebooks.getPhonebook(name);
            phonebook.viewContacts();

        } catch (NoResultFoundException e) {
            System.out.println("No phonebook found");
        }
    }

    private static void searchContact () {
        try {

            System.out.println("Enter Phonebook name");
            String name = input.nextLine();
            Phonebook phonebook = phonebooks.getPhonebook(name);
            System.out.println("Enter contact name to search");
            String contactName = input.nextLine();
            phonebook.searchContact(contactName);
            System.out.println("Contact found");
        } catch (NoResultFoundException e) {
            System.out.println("No contact with the name found");
        }

    }
    private static void deleteContactFromPhonebook () {
        try {
            System.out.println("Enter Phonebook name");
            String name = input.nextLine();
            Phonebook phonebook = phonebooks.getPhonebook(name);
            System.out.println("Enter contact name to delete");
            String contactName = input.nextLine();
            phonebook.deleteContact(contactName);
            System.out.println("Contact deleted successfully");
    } catch (NoResultFoundException e) {
        System.out.println("No contact with the name found");}
    }


    private static void displayAllPhonebook () {
        try {
            System.out.println("All phonebooks");
            phonebooks.displayAllPhonebooks();
        } catch (NoResultFoundException e) {
            System.out.println("No phonebooks found");
        }
    }
    private static void menu() {
        System.out.println("Menu:");
        System.out.println("1. Create a new Phonebook");
        System.out.println("2. Add contact to a Phonebook");
        System.out.println("3. View Phonebook");
        System.out.println("4. Search Phonebook");
        System.out.println("5. Delete a Phonebook");
        System.out.println("6. Display All Phonebook");
        System.out.println("0. Exit");
        System.out.println("Choose Your Choice : ");
    }
}