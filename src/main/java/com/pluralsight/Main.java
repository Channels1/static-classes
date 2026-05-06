package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        StaticClasses person1 = new StaticClasses("Mr.", "Ghansta", "Fero",
                "Stika", "II");
        String name = person1.toString();
        System.out.printf("Hello %s",name);
    }
}
