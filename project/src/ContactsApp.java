import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;


/**
 * Java project which demonstrates create, read, update and delete operations.
 * This class contains the deletion and reading methods.
 * Checkstyle used in the project for style guidelines.
 * @version 3
 * @author Tino Onttonen
 */

public class ContactsApp {

    /** When contact is constructed into an array, it consists of 6 elements.
     * Holds the value of 0 - First slot. */
    public static final int ID = 0;

    /** When contact is constructed into an array, it consists of 6 elements.
     * Holds the value of 1 - Second slot. */
    public static final int FIRST_NAME = 1;

    /** When contact is constructed into an array, it consists of 6 elements.
     * Holds the value of 2 - Third slot. */
    public static final int LAST_NAME = 2;

    /** When contact is constructed into an array, it consists of 6 elements.
     * Holds the value of 3 - Fourth slot. */
    public static final int NUMBER = 3;

    /** When contact is constructed into an array, it consists of 6 elements.
     * Holds the value of 4 - Fifth slot. */
    public static final int ADDRESS = 4;

    /** When contact is constructed into an array, it consists of 6 elements.
     * Holds the value of 5 - Sixth slot. */
    public static final int EMAIL = 5;

    /** Value which holds the main menu intact.
     * Assigning the value to true shuts down the app. */
    private static boolean exitApp = false;

    /** Imported scanner, which takes the user input via command line. */
    private static Scanner sc = new Scanner(System.in);

    /** This program is able to store, modify, delete or display inserted data.
     * When launched starts the main menu of the application.
     * Contacts.txt file is created and data is stored into the attributes,
     * of a contact-object which can be then later rewritten/read/deleted.
     * @param args command-line arguments, not needed.
     */
    public static void main(final String[] args) {
        // Create the file used as database on the first activation
        File file = new File("Contacts.txt");
        try {
            file.createNewFile();
        } catch (IOException e) {
            IO.println("Error creating file: " + e.getMessage());
        }

        // Variable used to navigate in the menu
        String choice;

        /* Main menu prints visual block that suggests actions.
        User input is taken via @choice, and directed to different
        menu options via enhanced switch-case. Activates a specific
        method for each selection. Do-while loop keeps the main menu
        running, until boolean exitApp is set to true. */
        do {
            IO.println("""
            ┌───────────────────────────────────────────┐
            │              Contacts App                 │
            │              ------------                 │
            │   Which action do you wish to perform?    │
            ├───────────────────────────────────────────┤
            │  1. Create a new contact...               │
            ├───────────────────────────────────────────┤
            │  2. Read existing contact(s)...           │
            ├───────────────────────────────────────────┤
            │  3. Update existing contact(s)...         │
            ├───────────────────────────────────────────┤
            │  4. Delete existing contact(s)...         │
            ├───────────────────────────────────────────┤
            │  5. Exit the app...                       │
            └───────────────────────────────────────────┘""");
            choice = query("Enter a number to select option (1-5): ");

            // Main menu navigation via switch-case.
            switch (choice) {
                case "1" -> Creation.contact();
                case "2" -> readContacts();
                case "3" -> Update.contact();
                case "4" -> deleteContact();
                case "5" -> exitApp();
                default -> IO.println("Invalid input..");
            }
        } while (!(exitApp));
    }

    /** When called, turn's the exitApp value
     * to true, thus exiting the application. */
    public static void exitApp() {
        exitApp = true;
        IO.println("Exiting app...");
    }

    /** Method for taking input.
     * Prints the string given as a parameter,
     * and then utilizes the Scanner class to
     * take input via command line.
     * @param input string given as a parameter.
     * @return nextLine() back. */
    public static String query(final String input) {
        IO.print(input);
        return sc.nextLine();
    }

    /** Read contacts created in Creation.contact() from the file.
     * Try-catch used for reading, catch potential exception.
     * Reader scans each line inside the file, and prints them while replacing
     * separator ";" with " - " for reading clarity. */
    public static void readContacts() {
        // Print title, and order of information.
        IO.println("""
                ┌──────────────────────────────────────────────────────────┐
                │                       Contacts App                       │
                │                      --------------                      │
                │             All contact's displayed down below           │
                │              Contact's shown in the order of:            │
                │  ID - First Name - Last Name - Number - Address - Email  │
                ├──────────────────────────────────────────────────────────┤
                │         Press enter to return to main menu...            │
                └──────────────────────────────────────────────────────────┘
                """);
        // Creating a new file object with pathname.
        File file = new File("Contacts.txt");

        /* Try-catch reading the file. Uses the scanner import to read the file.
        While the file hasNextLine, continue. Prints each line and then switches
        to the next line/row via (IO.println) */
        try (Scanner reader = new Scanner(file)) {
            while (reader.hasNextLine()) {
                IO.println(reader.nextLine().replace(";", " - "));
            }
        // catch exception if file was not found & print error msg.
        } catch (FileNotFoundException e) {
            IO.println("Error while reading:" + e.getMessage());
        }
        // Query implemented so it wont jump straight back to the menu.
        // Requires the user to enter anything.
        query("\nPress enter to return to main menu... ");
    }

    /** Method for contact deletion.
     * Creates a new file called temp, and refer to the contacts.txt
     * file created earlier with new file "original".
     * Try-catch used for reading and writing, catch potential exception.
     * This method reads and writes each line from the original file
     * onto the temp file except for the line where the first "row"
     * separated by ";" matches the queried id. The first row separated
     * by ";" on the file will be compared against contact[ID] -> first element.
     * If the element matches onto an row on the file, the whole line
     * wont be written onto the temp file. Thus achieving "deletion"
     * Once original has no lines left, delete the file and rename the temp
     * file to the original one.
     */
    public static void deleteContact() {
        // Declaring the file objects + empty row-variable.
        File original = new File("Contacts.txt");
        File temp = new File("temp.txt");
        String row;

        // Try-catch - Printing the suggestion
        try (Scanner reader = new Scanner(original);
                BufferedWriter bw = new BufferedWriter(new FileWriter(temp))) {
            IO.println("""
                    ┌───────────────────────────────────────────┐
                    │               Contacts App                │
                    │               ------------                │
                    │   Contact deletion - Enter ID to delete   │
                    ├───────────────────────────────────────────┤
                    │  Press enter to return if accidental...   │
                    └───────────────────────────────────────────┘""");
            // Query the user for a ID which should be deleted.
            String deleteId = query("Enter ID - Contact will be erased: ");
            // Loop until file has no lines left.
            while (reader.hasNextLine()) {
                // row becomes the nextLine on each iteration
                row = reader.nextLine();
                // Splitting the line on the file into a contact array
                String[] contact = row.split(";");
                // If given id matches first row on the file, do nothing.
                if (!(contact[ID].equalsIgnoreCase(deleteId))) {
                    bw.write(row + "\n");
                }
            }
            // Delete original file + rename temp to original
            original.delete();
            temp.renameTo(new File("Contacts.txt"));
            IO.println("Contact deleted.");
        // catch potential exception + print message
        } catch (IOException e) {
            IO.println("Error while deleting:" + e.getMessage());
        }
    }
}
