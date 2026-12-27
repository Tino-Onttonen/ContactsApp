import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/** Class where contact-objects are created and written. */
public class Creation {
    /** Creates an new object, takes input from the user via query(),
     * uses them as a parameter for object attributes then later
     * calls the set attributes via getters and appends
     * the inserted data to the file created by filewriter.
     */
    public static void contact() {
        // New contact-object creation
        Contact user = new Contact();
        IO.println("""
                    ┌───────────────────────────────────────────┐
                    │               Contacts App                │
                    │               ------------                │
                    │  Contact creation - Prepare for queries!  │
                    ├───────────────────────────────────────────┤
                    │ Contact's information asked down below... │
                    └───────────────────────────────────────────┘""");

        // Contact's Finnish-ID taken here.
        // setter returns true/false based on validation.
        while (true) {
            if (user.setAndValidateId(
                    ContactsApp.query("Enter Finnish ID: "))) {
                break;
            }
        }

        // Contact's first name taken here.
        // setter returns true/false based on validation.
        while (true) {
            if (user.setAndValidateFirstName(
                    ContactsApp.query("Enter first name: "))) {
                break;
            }
        }

        // Contact's last name taken here.
        // setter returns true/false based on validation.
        while (true) {
            if (user.setAndValidateLastName(
                    ContactsApp.query("Enter last name: "))) {
                break;
            }
        }

        // Contact's phone number taken here.
        // setter returns true/false based on validation.
        IO.println("Format example: 0501234567");
        while (true) {
            if (user.setAndValidateNumber(
                    ContactsApp.query(
                    "Enter phone number in national format: "))) {
                break;
            }
        }


        /* OPTIONAL CONTACT INFORMATION
        --------------------------------
        If query equals yes -> go inside else-statement.
        Else -> while loop which lasts until valid input is given.
        Query the user for a string, and pass it onto the validation-class.
        If it comes back as valid/true, break the loop.
        If equals-NOT (!) "yes" ->
        tell the user value will be left as unknown and exit. */



        // Optional - User is queried if address will be entered.
        // If yes -> Contact's home address taken with setAndValidateAddress()
        // setter returns true/false based on validation.
        if (!(ContactsApp.query("Add home address? - Enter 'yes' to add it: ")
                .trim().equalsIgnoreCase("yes"))) {
            IO.println("Address will be left as 'Unknown'");
        } else {
            while (true) {
                IO.println("Format example: Teiskontie 3, 33100 Tampere");
                if (user.setAndValidateAddress(
                        ContactsApp.query("Enter home address address: "))) {
                    break;
                }
            }
        }

        // Optional - User is queried if email will be entered.
        // If yes -> Contact's email address taken here.
        // setter returns true/false based on validation.
        if (!(ContactsApp.query("Add email address? - Enter 'yes' to add it: ")
                .trim().equalsIgnoreCase("yes"))) {
            IO.println("Email will be left as 'Unknown'");
        } else {
            while (true) {
                if (user.setAndValidateEmail(
                        ContactsApp.query("Enter email address: "))) {
                    break;
                }
            }
        }

        /* Writes the information taken earlier with setters.
        New file is created, data gets written thats called and returned
        by using getters. Once each attribute is written, ends with a newline.
        */

        // Try-catch for writing the attributes onto the file, append on.
        File file = new File("Contacts.txt");
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(file, true))) {

            // Joining ";" with the attributes to create the custom format.
            bw.write(String.join(";",
                    user.getId(), user.getFirstName(),
                    user.getLastName(), user.getPhoneNumber(),
                    user.getAddress(), user.getEmail()) + "\n");
                    // Ending with a newline, so contacts are separated.

        // Catching exception & printing error
        } catch (IOException e) {
            IO.println("Error while writing:" + e.getMessage());
        }
    }
}
