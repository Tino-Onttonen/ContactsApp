# ContactsApp

ContactsApp is a command-line application for managing contacts. It supports create, read, update and delete (CRUD) operations and stores contacts in a text file using a custom format.

## Description

I made this project for the course Introduction to Programming (4A00HB30-3005).

With ContactsApp, you can:

- create new contacts, which are saved to an external file
- read all the contacts saved in the file
- update a contact's information one attribute after another, or change only a chosen attribute
- delete a specific contact

## Requirements

This project uses features from Java Development Kit (JDK) 25. Earlier versions are not supported.

You can download the latest JDK from [Oracle's website](https://www.oracle.com/java/technologies/downloads/).

## Installation and Execution

1. Clone the repository:

   ```bash
   git clone https://github.com/Tino-Onttonen/4A00HB30-3005-introduction-to-programming-onttonen-tino.git
   ```

2. Go to the project's `src` directory (see [Project Structure](#project-structure)).

3. Compile and start the application:

   ```bash
   javac *.java && java ContactsApp
   ```

## Project Structure

```
project
└── assignment
    ├── README.md
    └── src
        ├── Contact.java         # Contact object: attributes and validation
        ├── ContactsApp.java     # Main program, including the read and delete methods
        ├── Creation.java        # Creates contacts
        └── Update.java          # Updates contact information
```

## Features

- **Create contacts:** Each contact has four mandatory and two optional attributes, and all input is validated. Optional attributes that are left empty are set to "Unknown".
- **Read contacts:** The application displays all saved contacts and their attributes on the command line. The attributes are clearly separated, so it is easy to copy a contact's ID and use it to update or delete that contact.
- **Update contacts:** Users can find a contact by its ID and change its information.
- **Delete contacts:** Users can find a contact by its ID and delete it from the file.

When a contact is updated or deleted, the application writes the resulting contact list to a temporary file, which then replaces the original.

## How It Works

### Navigation (`ContactsApp.java`)

The main menu uses an enhanced `switch` to call the method for the operation the user selects.

[![Main menu code](https://i.postimg.cc/sD8y73hc/Mainmenu.png)](https://postimg.cc/Vdj3cQ4r)

### Creating contacts (`Creation.java`)

When the main method of this class is called, the application creates a new `Contact` object and asks the user for each attribute.

Each question is asked in a `while` loop, and the answer is passed to a validator. Once the user enters a valid value, the application moves on to the next attribute.

[![Code that asks for an attribute](https://i.postimg.cc/d3YFp35P/Creation1.png)](https://postimg.cc/JDPSBrwP)

*Asking for the email address. The `if` statement is needed because email is an optional attribute.*

After all the attributes have been collected, they are joined with a `;` separator and written to the text file using a `BufferedWriter`.

[![Code that writes a contact to the file](https://i.postimg.cc/m2F9s5Z2/Creation2.png)](https://postimg.cc/Vdmv94b3)

*Writing the attributes to the file.*

### Reading contacts (`ContactsApp.java`)

This method reads every line in the text file and prints it, replacing the `;` separator with ` - ` to make the contacts easier to read.

[![Code that reads and prints contacts](https://i.postimg.cc/Kzy8Lxdz/Reading.png)](https://postimg.cc/gwNpbFcF)

*Reading the file and printing the contacts.*

[![Contact list on the command line](https://i.postimg.cc/ZqGbr4v3/image.png)](https://postimg.cc/R3TxmrRV)

*Example output on the command line.*

### Updating contacts (`Update.java`)

1. The user enters the ID of the contact they want to update.
2. The application reads the file line by line and splits each line into an array with `split(";")`. The first element of the array is the contact's ID.
3. If the ID does not match, the line is written to a temporary file unchanged.
4. If the ID matches, the user enters a `do-while` loop where they can change the contact's attributes. Each new value is validated before it replaces the old one in the array.
5. When the user exits the update menu, the array is joined with `String.join(";", ...)` and written to the temporary file.

[![Code that updates a contact](https://i.postimg.cc/vTNzDgkV/Updating.png)](https://postimg.cc/p5K86T2W)

### Deleting contacts (`ContactsApp.java`)

This method asks the user for the ID of the contact to delete. It then writes every line to a temporary file except the one whose first element matches that ID, which removes the contact.

[![Code that deletes a contact](https://i.postimg.cc/DyYf6q9V/Deletion.png)](https://postimg.cc/F73QsJFG)

*Deleting a contact.*
