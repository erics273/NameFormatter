package com.pluralsight;

public class NameFormatter {

    //private constructor so we can't instantiate the class
    private NameFormatter() {
    }

    //first method to format just first and last
    public static String format(String firstName, String lastName) {
        return lastName + ", " + firstName;
    }

    //method to process individual name parts
    public static String format(String prefix, String firstName, String middleName,
                                String lastName, String suffix) {
        StringBuilder sb = new StringBuilder();
        sb.append(lastName).append(", ");

        if (!prefix.isEmpty()) {
            sb.append(prefix).append(" ");
        }

        sb.append(firstName);

        if (!middleName.isEmpty()) {
            sb.append(" ").append(middleName);
        }

        //first issue fixed
        if(!suffix.isEmpty()){
            sb.append(", ").append(suffix);
        }


        return sb.toString();
    }

    //method to format from a string
    public static String format(String fullName) {
        //split on the comma if there
        String[] parts = fullName.split(",", 2);
        //grab the first item in the list and remove spaces
        String namePart = parts[0].trim();
        //if the length of parts is greater that one we know we had a suffix becauswe we split on the ,
        String suffix = parts.length > 1 ? parts[1].trim() : "";

        //split the rest of the name on the space
        String[] nameTokens = namePart.split(" ");
        String prefix = "";
        String firstName = "";
        String middleName = "";
        String lastName = "";

        //depending on the length of the array we know what name parts we have
        if (nameTokens.length == 4) {
            //fix 2
            firstName = nameTokens[1];
            prefix = nameTokens[0];
            middleName = nameTokens[2];
            lastName = nameTokens[3];
        } else if (nameTokens.length == 3) {
            firstName = nameTokens[0];
            middleName = nameTokens[1];
            lastName = nameTokens[2];
        } else if (nameTokens.length == 2) {
            firstName = nameTokens[0];
            lastName = nameTokens[1];
        }

        //call the format function above with the parts
        return format(prefix, firstName, middleName, lastName, suffix);
    }
}