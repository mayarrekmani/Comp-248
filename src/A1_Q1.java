import java.util.Scanner;

public class A1_Q1 {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 1
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    public static void main(String[] args) {
        // Bring in Scanner System
        Scanner scanner = new Scanner(System.in);
        // This program will ask, and receive information from the user , in this case a three digit number
        System.out.println("\\---------------------------------------------------------------------------\\");
        System.out.println("/            Simple Talisman-Land Access Program                             /");

        System.out.println("\\----------------------------------------------------------------------------\\");

        // Make the digits into a variable
        System.out.print("Enter a code as an integer between 0 and 999 (inclusive): ");
        int input= scanner.nextInt();
//        input = 948
        int d1 = input/100;
        // d1=9
        int d2 = (input-(d1*100))/10;
        //d2=4
        int d3 = (input-(d1*100)-(d2*10));
        // Make a space between entering the code and describing what the buttons are
        System.out.println();
        // Say what the first buttons are make sure to leave a space before and after
        System.out.println("     "+"The first button to press is" + " " + d1);
        // Do the same for second button
        System.out.println("     "+"The second button to press is" + " "+ d2);
        // As well for the third button
        System.out.println("     "+"The third button to press is" +" "+ d3);
        // Give a space in between last button and outro
        System.out.println(" ");
        // Do outro message
        System.out.println("At Talisman-Land, we must safeguard the treasure.");
        scanner.close();

    }
}
