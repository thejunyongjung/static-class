package com.pluralsight;

public class NameFormatter {

    // constructor
    private NameFormatter() {}

    /**
     *
     * [lastName,][ prefix][ firstName][ middleName][, suffix]
     */

    // STANDARD - 5 args
    public static String format(String prefix,
                                String firstName,
                                String middleName,
                                String lastName,
                                String suffix) {

        StringBuilder sb = new StringBuilder();

        sb.append(lastName).append(",");
        if (isPresent(prefix)) sb.append(" ").append(prefix);
        sb.append(" " ).append(firstName);
        if (isPresent(middleName)) sb.append(" ").append(middleName);
        if (isPresent(suffix)) sb.append(", ").append(suffix);

        return sb.toString();
    }

    // 2 args
    public static String format(String firstName,
                                String lastName) {
        return format("", firstName, "", lastName, "");
    }

    /**
     *
     * [prefix ][firstName ][middleName ][lastName, ][suffix]
     */
    // FULL NAME
    public static String format(String fullName) {
        String prefix = "";
        String middleName = "";
        String suffix = "";
        String mainPart = fullName;

        String[] commaSplit = fullName.split(", ");

        if (commaSplit.length == 2) {
            mainPart = commaSplit[0];
            suffix = commaSplit[1];
        }

        String[] words = mainPart.split(" ");

        int firstNameIndex = 0;
        int lastNameIndex = words.length - 1;

        if (words[0].endsWith(".")) {
            prefix = words[0];
            firstNameIndex = 1;
        }

        String firstName = words[firstNameIndex];
        String lastName = words[lastNameIndex];

        if (lastNameIndex - firstNameIndex == 2) {
            middleName = words[firstNameIndex + 1];
        }

        return format(prefix, firstName, middleName, lastName, suffix);
    }


    // HELPER METHOD: isPresent
    private static boolean isPresent(String s) {
        return s != null && !s.isEmpty();
    }
}