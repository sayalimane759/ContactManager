import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Name: " + name + " | Phone: " + phone + " | Email: " + email;
    }
}

public class ContactManager {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Update Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Search Contact");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addContact();
                case 2 -> viewContacts();
                case 3 -> updateContact();
                case 4 -> deleteContact();
                case 5 -> searchContact();
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    // Add Contact
    static void addContact() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        // Check duplicates
        for (Contact c : contacts) {
            if (c.phone.equals(phone)) {
                System.out.println(" Contact with this phone already exists!");
                return;
            }
        }

        contacts.add(new Contact(name, phone, email));
        System.out.println(" Contact added successfully!");
    }

    // View Contacts
    static void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            System.out.println("\n--- Contact List ---");
            for (int i = 0; i < contacts.size(); i++) {
                System.out.println((i + 1) + ". " + contacts.get(i));
            }
        }
    }

    // Update Contact
    static void updateContact() {
        System.out.print("Enter phone of contact to update: ");
        String phone = sc.nextLine();
        for (Contact c : contacts) {
            if (c.phone.equals(phone)) {
                System.out.print("Enter new name: ");
                c.name = sc.nextLine();
                System.out.print("Enter new email: ");
                c.email = sc.nextLine();
                System.out.println(" Contact updated successfully!");
                return;
            }
        }
        System.out.println(" Contact not found!");
    }

    // Delete Contact
    static void deleteContact() {
        System.out.print("Enter phone of contact to delete: ");
        String phone = sc.nextLine();
        for (Contact c : contacts) {
            if (c.phone.equals(phone)) {
                contacts.remove(c);
                System.out.println(" Contact deleted successfully!");
                return;
            }
        }
        System.out.println(" Contact not found!");
    }

    // Search Contact
    static void searchContact() {
        System.out.print("Enter name keyword: ");
        String keyword = sc.nextLine().toLowerCase();
        boolean found = false;
        for (Contact c : contacts) {
            if (c.name.toLowerCase().contains(keyword)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println(" No contact matched your search.");
        }
    }
}
