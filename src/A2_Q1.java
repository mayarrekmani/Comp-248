import java.util.Scanner;

public class A2_Q1 {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 1
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    // This program is a program for a museum to see depending on the person's age and their status as a student or a veteran
    // the cost of their ticket
    public static void main(String[] args) {
        // Bring in a scanner
        Scanner scanner = new Scanner(System.in);
        // Display Welcome Message
        System.out.println("\\---------------------------------------------------------------------------\\");
        System.out.println("/            Montreal Museum of Fine Arts Tickets                           /");
        System.out.println("\\----------------------------------------------------------------------------\\");
        // Prompt the user to give you his age
        System.out.print("Please, enter your age: ");
        // scan for users age
        int age = scanner.nextInt();
        // Make if statements for under 5
        if (age < 5)
            System.out.println("Your ticket price is: Free");
            //Ask the user if they have a museum membership
        else {
            System.out.print("Do you have a museum membership? (Yes/No): ");
            // Scan for users response
            String answer = scanner.next();
            // Make it so string is always lowercase
            String lower;
            lower = answer.toLowerCase();
            // Creat string for yes
            String yes = "yes";
            //Create Many If statements
            if (lower.equals(yes))
                System.out.println("Your ticket price is: Free");
            else {
                //Ask if they are student
                System.out.print("Are you a student? (Yes/No): ");
                String student = scanner.next();
                //Ask if they are a veteran
                //make sure their answer is in lowercase
                String lowerStudent;
                lowerStudent = student.toLowerCase();
                System.out.print("Are you a veteran?(Yes/No): ");
                String veteran = scanner.next();
                String veteranLower = veteran.toLowerCase();
                // make if statements for both veteran and student
                // make if statemnets for price
                int price = 0;
                if (age < 18)
                    price = 12;

                else if (age < 65) {
                    price = 30;}

                if (age >= 65)
                    price = 15;
// Make equations for if they are a student or a veteran
                if (lowerStudent.equals(yes))
                    price -= 5;
                if (veteranLower.equals(yes))
                    price -= 7;
                //print out how much the ticket price is

                System.out.println("Your ticket price is: $"+price);


            }
        }
//Display Goodbye Message
        System.out.println(" ");
        System.out.println("We hope you enjoy your visit to the Montreal Museum of Fine Arts!");
        // close scanner
        scanner.close();


        // Read users input


    }
}
