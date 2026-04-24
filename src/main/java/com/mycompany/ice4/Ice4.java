
package com.mycompany.ice4;
import java.util.Scanner;

public class Ice4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = new String[7];

        System.out.println("Enter 7 names:");
        for (int i = 0 ; i < names.length; i++) {   
            System.out.print("Name " + (i + 1) + ": ");
            names[i] = input.nextLine();
        }

        String result = checkSeventhValue(names);
        System.out.println(result);

        input.close();
    }

    public static String checkSeventhValue(String[] arr) {
        if (arr[6].equalsIgnoreCase("Jack")) {
            return "There is Jack in the seventh index.";
        } else {
            return "There is no Jack in the seventh index.";
        }
    }
}
