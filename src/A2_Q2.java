import java.util.Locale;
import java.util.Scanner;

public class A2_Q2 {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 1
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    // This program is a program for a housing rental company that will let you know how much the rental price index will cost
    public static void main(String[] args) {
        //Display welcome message
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("               Welcome to Quebec Housing Rental Price Index Program");
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        //Prompt the user to enter the housing Type and Location
        System.out.print("Please enter a housing Type and Location, respectively: ");
        // bring in scanner
        Scanner scanner = new Scanner(System.in);
        String type = scanner.next();
        String location = scanner.next();
        String typeLowercase = type.toLowerCase();
        String locationLowercase = location.toLowerCase();
        // make variables for each house
        //make a double price
        double price = 0.00;
        //make city and suburb a string
        String city = "city";
        String suburb = "suburb";
        // make city a switch case with all different types of location prices
        if (location.equalsIgnoreCase(city)) {
            switch (typeLowercase) {
                case "detached":
                    price = 69.70;
                    break;
                case "semidetached":
                    price = 68.46;
                    break;
                case "bungalow":
                    price = 28.94;
                    break;
                case "townhouse":
                    price = 42.50;
                    break;
                case "condo":
                    price = 86.10;
                    break;
                case "splitlevel":
                    price = 35.89;
                    break;
                case "duplex":
                    price = 75.90;
                    break;
                case "triplex":
                    price = 76.80;
                    break;
                case "fourplex":
                    price = 85.40;
                    break;
            }
        } else if (location.equalsIgnoreCase(suburb)) {
            // do the same thing for suburb
            switch (typeLowercase){
            case "detached":
                price = 30.30;
                break;
            case "semidetached":
                price = 31.54;
                break;
            case "bungalow":
                price = 71.06;
                break;
            case "townhouse":
                price = 57.50;
                break;
            case "condo":
                price = 13.90;
                break;
            case "splitlevel":
                price = 64.11;
                break;
            case "duplex":
                price = 24.10;
                break;
            case "triplex":
                price = 23.20;
                break;
            case "fourplex":
                price = 14.60;
                break;

        }

    }
        // make an else statement for if the user puts in a wrong statement
        else {
            System.out.println("Error: An invalid value has been entered for the housing 'Location' variable. Please retry again!");
        }
        // make a space inbetween
        System.out.println(" ");
        // MAke C a double constant
        final double C = 2.7593;
        // create equation for your Rental Price Index
        double I = (1.0/15.0)*(price*C);
        System.out.print("The value of the housing Rental Price Index, 'I', is : ");
        //make sure your Rental Price Index is in 2 decimal places
        System.out.printf("%.2f\n",I );
        //Display goodbye message
        System.out.println("Thank you for using Quebec Housing Rental Price Index Program!");
        //close scanner
        scanner.close();

    }
}
