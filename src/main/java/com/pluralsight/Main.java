package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String myName1 = NameFormatter.format("Junyong", "Jung");
        String myName2 = NameFormatter.format("Dr.", "Junyong", "C", "Jung", "PhD");
        String myName3 = NameFormatter.format("Dr. Mel B Johnson, PhD");
        String myName4 = NameFormatter.format("", "Junyong", "", "Jung", "");

        System.out.println(myName1);
        System.out.println(myName2);
        System.out.println(myName3);
        System.out.println(myName4);
    }
}