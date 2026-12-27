import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/** Class where contact information is updated onto the text-file. */
public class Update {
    /**
     * Method where contact information gets modified.
     * Creates a temporary file-object and original which refers
     * to the file created by the program. Reads data from the original file
     * and writes it onto the temporary one. Once updating is finished, deletes
     * the original file and renames & replaces it with the temporary.
     */
    public static void contact() {
        File original = new File("Contacts.txt");
        File temp = new File("temp.txt");
        String row;
        // Toggling this to true -> exits update-menu
        boolean exitMenu = false;
        String entry;

        // Try-catch / Creating the reader & scanner
        try (Scanner reader = new Scanner(original);
                BufferedWriter bw = new BufferedWriter(new FileWriter(temp))) {

            // Constructor
            Contact user = new Contact();
            IO.println("""
                    ┌───────────────────────────────────────────┐
                    │               Contacts App                │
                    │               ------------                │
                    │   Update contact - Enter Contact ID...    │
                    ├───────────────────────────────────────────┤
                    │  Press enter to return if accidental...   │
                    └───────────────────────────────────────────┘""");
            // User is queried for the ID which should be modified
            String selectId = ContactsApp.query("Enter Contact ID to update: ");

            // While-loop through the files lines
            while (reader.hasNextLine()) {
                // Row becomes the nextLine on each iteration
                row = reader.nextLine();
                // Creates a contact array from each line, split by ';'-sign
                String[] contact = row.split(";");
                // Equals-NOT > writes to temp file what was in original file
                if (!(contact[ContactsApp.ID].equalsIgnoreCase(selectId))) {
                    bw.write(row + "\n");
                } else {
                /* Else > ID matches and starts modifying menu.
                Uses the constructed contact array, which has the
                contacts previous information */
                    do {
                        IO.println("""
                        ┌───────────────────────────────────────────┐
                        │               Contacts App                │
                        │               ------------                │
                        │  Which action do you wish to perform?     │
                        ├───────────────────────────────────────────┤
                        │  1. Update contact's finnish id...        │
                        ├───────────────────────────────────────────┤
                        │  2. Update contact's first name...        │
                        ├───────────────────────────────────────────┤
                        │  3. Update contact's last name...         │
                        ├───────────────────────────────────────────┤
                        │  4. Update contact's phone number...      │
                        ├───────────────────────────────────────────┤
                        │  5. Update contact's home address...      │
                        ├───────────────────────────────────────────┤
                        │  6. Update contact's email address...     │
                        ├───────────────────────────────────────────┤
                        │  7. Exit 'Update contact' menu...         │
                        └───────────────────────────────────────────┘""");
                        // User is queried for what to update here
                        String choice = ContactsApp.query(
                                    "Enter a number to select option (1-7): ");

                        /* Switch case for all attributes, every string
                        goes through validation before set, and if it is
                        incorrectly set, user will return to switch case.
                        User is queried for input, and entry will hold the value
                        Entry is passed to validator and set or denied. */

                        switch (choice) {
                            case "1" -> {
                                entry = ContactsApp.query(
                                        "Enter new ID: ");
                                if (user.setAndValidateId(entry)) {
                                    IO.println("ID accepted and set.");
                                    contact[ContactsApp.ID] = entry;
                                } else {
                                    IO.println("Entry not valid, try again.");
                                }
                            }
                            case "2" -> {
                                entry = ContactsApp.query(
                                        "Enter new first name: ");
                                if (user.setAndValidateFirstName(entry)) {
                                    IO.println("First name accepted and set.");
                                    contact[ContactsApp.FIRST_NAME] = entry;
                                } else {
                                    IO.println("Entry not valid, try again.");
                                }
                            }
                            case "3" -> {
                                entry = ContactsApp.query(
                                        "Enter new last name: ");
                                if (user.setAndValidateLastName(entry)) {
                                    IO.println("Last name accepted and set.");
                                    contact[ContactsApp.LAST_NAME] = entry;
                                } else {
                                    IO.println("Entry not valid, try again.");
                                }
                            }
                            case "4" -> {
                                entry = ContactsApp.query(
                                        "Enter new number: ");
                                if (user.setAndValidateNumber(entry)) {
                                    IO.println("Number accepted and set.");
                                    contact[ContactsApp.NUMBER] = entry;
                                } else {
                                    IO.println("Entry not valid, try again.");
                                }
                            }
                            case "5" -> {
                                entry = ContactsApp.query(
                                        "Enter new address: ");
                                if (user.setAndValidateAddress(entry)) {
                                    IO.println("Address accepted and set.");
                                    contact[ContactsApp.ADDRESS] = entry;
                                } else {
                                    IO.println("Entry not valid, try again.");
                                }
                            }
                            case "6" -> {
                                entry = ContactsApp.query(
                                            "Enter new email: ");
                                if (user.setAndValidateEmail(entry)) {
                                    IO.println("Email accepted and set.");
                                    contact[ContactsApp.EMAIL] = entry;
                                } else {
                                    IO.println("Entry not valid, try again.");
                                }
                            }
                            case "7" -> {
                                // Modified array written to temp
                                bw.write(String.join(";", contact) + "\n");
                                // exitMenu true > shuts switch case
                                exitMenu = true;
                            }
                            default -> IO.println("Invalid input..");
                        }
                    } while (!(exitMenu));
                }
            }
            // Deleting the original file, and replacing it
            original.delete();
            // with the renamed temp file
            temp.renameTo(new File("Contacts.txt"));
        // Catch & print exception
        } catch (IOException e) {
            IO.println("Error while reading:" + e.getMessage());
        }
    }
}
