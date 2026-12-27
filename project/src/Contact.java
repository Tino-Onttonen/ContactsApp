/** Contact class which has the constructor and validation.
 */
class Contact {

    /** Value which represents the id.
    Each object has a unique finnish ID. */
    private String id;

    /** Value which represents the first name.
    Each object has a first name. */
    private String firstName;

    /** Value which represents the last name.
    Each object has a last name. */
    private String lastName;

    /** Value which represents the phone number.
    Each object has a unique phone number. */
    private String phoneNumber;

    /** Value which represents the email address.
    Each object has a unique email address. */
    private String email;

    /** Value which represents the home address.
    Each object has an address. */
    private String address;

    //Contact-object constructor.
    //Optional attributes are default set as unknown.
    Contact() {
        this.email = "Unknown";
        this.address = "Unknown";
    }

    /*----------------------------
    Attribute getters & setters
    ---------------------------*/

    /**
     * Return the value set with setId().
     * @return the current id.
     */
    public String getId() {
        return this.id;
    }
    /**
     * Return the value set with setFirstName().
     * @return the first name.
     */
    public String getFirstName() {
        return this.firstName;
    }
    /**
     * Return the value set with setLastName().
     * @return the last name.
     */
    public String getLastName() {
        return this.lastName;
    }
    /**
     * Return the value set with setPhoneNumber().
     * @return the current
     */
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    /**
     * Return the value set with setAddress().
     * @return the current address.
     */
    public String getAddress() {
        return this.address;
    }
    /**
     * Return the value set with setEmail().
     * @return the current email.
     */
    public String getEmail() {
        return this.email;
    }
    //----------------------------------------------

    /**
     * Method which gets string as parameter, which will be tested for validity.
     * This method passes the string to the validator method
     * idValidator(), if it passes validation, objects id will be set
     * to input & the method will return true.
     * Input forced into uppercase via toUpperCase().
     * @param input will be stored as the id, if validation is passed.
     * @return true if the string passes validation, else false.
     */
    public boolean setAndValidateId(final String input) {
        // passes the parameter to the validator.
        if (idValidator(input.toUpperCase())) {
        // if validator returns true, set value.
        // Force toUpperCase, incase input was not uppercase.
            this.id = input.toUpperCase();
            //return true & back to main method.
            return true;
            // else print suggestion, and return false.
        } else {
            IO.println("ID must comply with Finnish ID regulations.");
        }
        return false;
    }
    /**
     * Method used to validate the id.
     * This method holds primitive rules for validating.
     * The method only checks if each character in each position,
     * is something a SSN could have, not what it should be.
     * First 6 characters which represent days/months/years must be digits.
     * Century sign must match with [YXWVUA-F-+].
     * Invidual numbers must be a digits.
     * Hash must match with [A-FHJ-NPRSTUVWXY0-9].
     * @param input -> the passed argument used for the validation check.
     * @return true if given string passes validation, else false.
     */
    public boolean idValidator(final String input) {
        // Go into if-statement if the length is correct
        final int validLength = 11;
        if ((input.length() == validLength)) {

            /* SSN "validation" done in a very basic way, substrings
            used to get the parts where digits are entered and then
            charAt's to get the hash & century sign.
            "Validation" via regex, each has its own. */

            /* Referenced as the index when used in substrings */
            final int zero = 0;
            final int two = 2;
            final int four = 4;
            final int six = 6;
            final int seven = 7;
            final int ten = 10;

            // Check if all the dates are valid
            // Days must be less than 31, and bigger than 0
            final int days = 31;
            // Months must be between 01 & 12
            final int months = 12;
            // Years arent needed to be validated

            /* Dates are split with substrings and boolean checks
            the dates are valid. */
            final String dd = input.substring(zero, two);
            final int daysToInt = Integer.parseInt(dd);
            final String mm = input.substring(two, four);
            final int monthToInt = Integer.parseInt(mm);
            final boolean datesAreValid = (
                    (daysToInt > zero && daysToInt <= days)
                    && (monthToInt > zero && monthToInt <= months));


            // Check if the first 6 characters are digits.
            String ddMmYy = input.substring(zero, six);
            final boolean validDaysMonthsYears = (ddMmYy.matches("[0-9]+"));

            String middlePart = "" + input.toUpperCase().charAt(six);
            final boolean validCenturySign =
                    (middlePart.matches("[YXWVUA-F-+]"));

            // Check if the invidual part consists of digits.
            String zzz = input.substring(seven, ten);
            final boolean validInvidualNumber = (zzz.matches("[0-9]+"));

            // Check if the hash is one of the accepted ones.
            String hash = "" + input.toUpperCase().charAt(ten);
            final boolean validHash = (hash.matches("[A-FHJ-NPRSTUVWXY0-9]"));

            // Return true if validation was successful, else false.
            return ((validDaysMonthsYears) && (validHash)
                    && (validCenturySign)
                    && (validInvidualNumber) && (datesAreValid));
        }
        // Default false-return
        return false;
    }

    /**
     * Method which gets string as parameter, which will be tested for validity.
     * This method passes the string to the validator method
     * nameValidator(), if it passes validation, objects first name will
     * be set to input & the method will return true.
     * Method capitalize() used for a capitalization.
     * @param input will be stored as the first name, if validation is passed.
     * @return true if the string passes validation, else false.
     */
    public boolean setAndValidateFirstName(final String input) {
        // passes the parameter to the validator.
        if (nameValidator(input)) {
        // if validator returns true, set value.
            this.firstName = capitalize(input);
            //return true & back to main method.
            return true;
            // else print suggestion, and return false.
        } else {
            IO.println("First name must only consist of characters.");
        }
        return false;
    }

    /**
     * Method which gets string as parameter, which will be tested for validity.
     * This method passes the string to the validator method
     * lastNameValidator(), if it passes validation, objects last name will
     * be set to input & the method will return true.
     * Method capitalize() used for a capitalization.
     * @param input will be stored as the last name, if validation is passed.
     * @return true if the string passes validation, else false.
     */
    public boolean setAndValidateLastName(final String input) {
        // passes the parameter to the validator.
        if (nameValidator(input)) {
            // if validator returns true, set value.
            this.lastName = capitalize(input);
            //return true & back to main method.
            return true;
            // else print suggestion, and return false.
        } else {
            IO.println("Last name must only consist of characters.");
        }
        return false;
    }
    /**
     * Method used to validate last name.
     * This method holds specific rules for validating:
     * The name must be atleast 2 characters in length.
     * The name must consist of letters.
     * @param input -> the passed argument used for the validation check.
     * @return true if given string passes validation, else false.
     */
    public boolean nameValidator(final String input) {
        // Values referenced, to check for correct length.
        final int minLength = 2;
        final int maxLength = 35;

        // Check if input is satisfactory in length.
        final boolean longEnough = (input.length() >= minLength);
        final boolean shortEnough = (input.length() <= maxLength);

        // Check if name contains only letters.
        // Input is made into a char-array.
        int letterCounter = 0;
        for (char c : input.toCharArray()) {
            if (Character.isLetter(c)) {
                letterCounter++;
            }
        }

        // Length of the given string is compared with letter amount.
        final boolean onlyLetters = (letterCounter == input.length());


        // Return true if aforementioned conditions were satisfactory.
        return (shortEnough && longEnough && onlyLetters);
    }

    /**
     * Method which gets string as parameter, which will be tested for validity.
     * This method passes the string to the validator method
     * setAndValidateNumber(), if it passes validation, objects phonenumber
     * will be set to input & the method will return true.
     * @param input which will be stored as the number, if validation is passed.
     * @return true if the string passes validation, else false.
     */
    public boolean setAndValidateNumber(final String input) {
        // passes the parameter to the validator.
        if (numberValidator(input)) {
            // if validator returns true, set value.
            this.phoneNumber = input;
            //return true & back to main method.
            return true;
            // else print suggestion, and return false.
        } else {
            IO.println("""
            Number must be atleast 7 digits long, only include digits,
            and be in the national format. Example: 05X/04XXXX...""");
        }
        return false;
    }
    /**
     * Method used to validate number.
     * This method holds specific rules for validating:
     * Number must contain atleast 7 digits, starts with "0", has only digits.
     * And the second digit must be either 4 or 5.
     * Length cannot be more than 12 digits.
     * @param input -> the passed argument used for a validation check.
     * @return true if given string passes validation, else false.
     */
    public boolean numberValidator(final String input) {
        // Failsafe which prevents the JVM from crashing due to empty input.
        if (!(input.length() == 0)) {

            // Values used to check if the numbers length is valid.
            final int minDigitAmount = 7;
            final int maxDigitAmount = 12;

            // Boolean used to check if the first digit is a 0.
            final boolean firstDigitIsValid = (input.charAt(0) == '0');

            // Finnish numbers need to have either 4, or 5 as the second digit.
            // Boolean used to check that the second digit is 4.
            final boolean digitTwoIs4 = (input.charAt(1) == '4');
            // Boolean used to check that the second digit is 5.
            final boolean digitTwoIs5 = (input.charAt(1) == '5');

            // Boolean where regex is used to check the input has only digits.
            final boolean hasOnlyDigits = (input.matches("[0-9]+"));

            // Input length is compared against mandatoryDigitAmount.
            final boolean validMinLength = (input.length() >= minDigitAmount);

            /* Input is compared to see that it isnt over 12, which is the
            maximum length a number can have in the national format.*/
            final boolean validMaxLength = (input.length() <= maxDigitAmount);

            // Return's true/passes validation if previous booleans are true.
            return ((validMinLength) && (hasOnlyDigits) && (validMaxLength)
                && (firstDigitIsValid) && ((digitTwoIs4) || (digitTwoIs5)));
        }
        return false;
    }

    /**
     * Method which gets string as parameter, which will be tested for validity.
     * This method passes the string to the validator method
     * setAndValidateAddress(), if it passes validation,
     * objects address will be set to input & the method will return true.
     * @param input which will be stored as the address if validation is passed.
     * @return true if the string passes validation, else false.
     */
    public boolean setAndValidateAddress(final String input) {
        // passes the parameter to the validator.
        if (addressValidator(input)) {
            // if validator returns true, set value.
            this.address = input;
            //return true & back to main method.
            return true;
            // else print suggestion, and return false.
        } else {
            IO.println("""
            Address must have a house number, include a postal code
            & these both need to be separated with ','. Example:
            "Teiskontie 30, 33100 Tampere\"""");
        }
        return false;
    }

    /**
     * Method used to validate address.
     * This method holds specific rules for validating:
     * Address must contain both "," & and a minimum of 6 numbers,
     * [Postal code + address number].
     * @param input -> the passed argument used for a validation check.
     * @return true if given string passes validation, else false.
     */
    public boolean addressValidator(final String input) {
        // Referenced, as the address must have atleast 6 digits.
        // Or a maximum of 12.
        final int requiredDigitAmtnInAddress = 6;
        final int addressMinLength = 15;


        //Counter for the digits
        int digitAmount = 0;
        // Counter for letters
        int letterAmount = 0;
        final int minLetterAmount = 8;
        /* foreach where the input is made into an charArray and the
        counter is increased every iteration where a digit is found */
        for (char c : input.toCharArray()) {
            if (Character.isDigit(c)) {
                digitAmount++;
            } else if (Character.isLetter(c)) {
                letterAmount++;
            }
        }

        // Check if input contains a comma.
        final boolean containsComma = (input.contains(","));

        /*Check if address has enough numbers to cover the house number,
        and the postal code. Also compare agaisnt the required amount doubled
        by two, to make sure the address does not have more than 12 digits.
        Also checks that the address contains atleast 8 letters &
        that the address is atleast 15 characters long. */
        final boolean addressHasValidAmounts = (
                (digitAmount >= requiredDigitAmtnInAddress)
                && (digitAmount <= (requiredDigitAmtnInAddress * 2))
                && (input.length() > addressMinLength)
                && (letterAmount >= minLetterAmount));

        // Returns true, if all booleans are true/input was satisfactory.
        return ((containsComma)
            && (addressHasValidAmounts));
    }

    /**
     * Method which gets string as parameter, which will be tested for validity.
     * This method passes the string to the validator method
     * setAndValidateEmail(), if it passes validation, objects email will be set
     * to input & the method will return true.
     * @param input which will be stored as the email, if validation is passed.
     * @return true if the string passes validation, else false.
     */
    public boolean setAndValidateEmail(final String input) {
        // passes the parameter to the validator.
        if (emailValidator(input)) {
            // if validator returns true, set value.
            this.email = input;
            //return true & back to main method.
            return true;
            // else print suggestion, and return false.
        } else {
            IO.println("""
            Email must have @, and end with a domain.
            Example: example@example.fi'""");
        }
        return false;
    }

    /**
     * Method used to validate email.
     * This method holds specific rules for validating:
     * Email must contain "@"-sign.
     * Prefix has to be atleast 1 character in length, and contain a letter.
     * Suffix/domain has to be atleast 4 characters long [Prefix, Dot, Domain].
     * @param input -> the passed argument used for the validation check.
     * @return true if given string passes validation, else false.
     */
    public boolean emailValidator(final String input) {
        // Failsafe which prevents JVM from crashing if input doesnt have @.
        if (input.contains("@")) {

            // Value which is compared to check if domain passes minimum length.
            final int domainMinLength = 4;

            // Compared to check if local part is smaller than max length.
            final int localMaxLengthValue = 64;

            // Value is compared to check if email is smaller than max length.
            final int maxLength = 127;

            // Splitting the email with regular expression, to ease validation.
            String[] temp = input.split("@");

            // Boolean checks that the email length is valid.
            final boolean validLength = (input.length() <= maxLength);

            // Boolean checks that the local part is atleast 1 char long.
            final boolean localMinLength = (temp[0].length() >= 1);

            // Boolean checks that the local part is less than 64 char long.
            final boolean localMaxLength =
                    (temp[0].length() <= localMaxLengthValue);

            // Uses regex to check if the contents of the email match a-zA-Z0-9.
            final boolean prefixHasChar =
                    (temp[0].matches("[äöåÄöåa-zA-Z0-9!#$%&'*+-/=?^_`{|}~.]+"));

            /* Domainlength is compared to check that its length is
            satisfactory. Domain should be atleast 4 chars long.
            Example: "z.xy" */
            final boolean domainLength =
                    (temp[1].length() >= domainMinLength
                    && temp[1].length() < maxLength);

            // Check if the second part contains an dot.
            final boolean domainHasDot = (temp[1].contains("."));

            // Check if input contains an @-sign.
            final boolean hasAtSign = input.contains("@");

            // If previous booleans are true, this if-statement returns true.
            return ((validLength) && (localMinLength)
                    && (localMaxLength) && (prefixHasChar)
                    && (domainLength) && (domainHasDot) && (hasAtSign));
        }
        return false;
    }

    /**
     * Helper method which capitalizes the first character.
     * @param input the string where first letter will be capitalized.
     * @return capitalized version of the string.
     * Method takes the first character of the input string and saves
     * it into a new char. Uses toUpperCase() for capitalization.
     * Method then uses replace() to replace original string's
     * letter at index 0 with the capitalized character.
     */
    public String capitalize(final String input) {
        char originalChar = input.charAt(0);
        char capitalLetter = input.toUpperCase().charAt(0);
        return input.replace(originalChar, capitalLetter);
    }
}
