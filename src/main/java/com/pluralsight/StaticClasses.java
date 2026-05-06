package com.pluralsight;

public class StaticClasses {

    private static String prefix;
    private static String firstName;
    private static String middleName;
    private static String lastName;
    private static String suffix;


    public StaticClasses (String prefix, String firstName, String middleName,
                          String lastName, String suffix ) {
        this.prefix = prefix;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.suffix = suffix;


    }
    public static String getPrefix() {
        return prefix;
    }

    public static String getFirstName() {
        return firstName;
    }
    public static String getMiddleName() {
        return middleName;
    }
    public static String getLastName () {
        return lastName;
    }


}
