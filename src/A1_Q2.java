import java.util.Scanner;

class A1_Q2 {
    //------------------------------------------------------------------------------------------------
    // Assignment 1
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------
    public static void main(String[] args) {
        // Enter Welcome message
        System.out.println("\\-----------------------------------------------------------------------\\");
        System.out.println("/          Simple Concordia Ready-to-Eat Meals Invoice Program          /");
        System.out.println("\\-----------------------------------------------------------------------\\");
        // Bring in Scanner System
        Scanner scanner = new Scanner(System.in);
        // Let the user know that you need the gift card retailer/bank name
        System.out.print("Enter the prepaid gift card retailer/bank name:"+ " ");
        // Let the scanner read the card
        String card = scanner.nextLine();
        // Make card capital letter
        String changeCase = card;
        card = changeCase.toUpperCase();
        // Tell the user which card he will be using to buy his meal
        System.out.println("You will be using"+ " "+card+" "+ "gift card for your meal(s) purchase.");
        // Ask the user for the amount of money in the gift card
        System.out.print("Enter the amount on the gift card:"+" ");
        // Make a scanner to read the money
        double fund = scanner.nextDouble();
        // Let the user know how much money he has on his gift card
        System.out.println("There is a fund of $"+fund+" on your prepaid "+card+" gift card.");
        // Make a figure for the meal price
        double MEALPRICE= 10.75;
        // figure out how much will be left over if all meals are purchased
        double rem =fund % MEALPRICE;
        // make an integer for the amount of meals the user can buy
        int mealsPossible = (int) (fund/MEALPRICE);
        // Let the user know how many meals he can buy and what the balance on the gift card will be
        System.out.print("Using your "+card+" gift card you can purchase "+(mealsPossible)+"  meals and have a balance of $");
        System.out.printf("%.1f", rem);
        System.out.println( " on the gift card.");
        // Ask the user how many meals he wants to eat
        System.out.print("Enter the number of meals you want to purchase: ");
        // Make a scanner to read how many meals the user wants
        int mealsWanted = scanner.nextInt();
        // make a variable for how much the meal will cost
        double mealCost = mealsWanted*MEALPRICE;

        // Make a variable for how much will be leftover after buying the meal;
        double leftoverMoney = fund-mealCost;
        // Let the user know how many meals he will buy and how muh it will cost him
        System.out.println("The purchase of "+ mealsWanted +" meal(s) costs "+ mealCost+".");
        // Let the user know how much money will be left over after buying his meals
        System.out.println("The balance left on your "+ card+" gift card is $"+leftoverMoney);
        //Leave a space
        System.out.println(" ");
        // Tell the user to enter the purchase info and then leave a space
        System.out.println("Please enter your purchase info:");
        System.out.println(" ");
        // Ask the user what day it is
        System.out.print("Day Of purchase (between 1 and 31): ");
        // Make a scanner for the day of purchase make sure to only put scanner of month and year after
        int day = scanner.nextInt();
        // ask the user for the month
        System.out.print("Month of purchase (between 1 and 12): ");
        // Make a scanner for the month
        int month = scanner.nextInt();
        // ask the user what year it is
        System.out.print("Year Of purchase (between 2025 and 2030): ");
        // Make a scanner for the year
        int year = scanner.nextInt();
        // make a line of division
        System.out.println("------------------------------------------------------------------------------------");
        // Input the place where it is being bought and on what day
        System.out.println("         Catering Service Concordia     "+day+"/"+month+"/"+year+"                  ");
        // make some lines off space
        System.out.println(" ");
        System.out.println(" ");
        // make another line of division
        System.out.println("------------------------------------------------------------------------------------");
        // make a space
        System.out.println(" ");
        // let the user know how many meals were bought as well how much it costs
        System.out.println(mealsWanted+" meals"+"                                                   $"+mealCost);
        // let the user know how much was redeemed from their gift card
        System.out.println("$" +mealCost+" was redeemed from "+ card+ " prepayed gift card.");
        // LEt the user know how much is left on the card
        System.out.println(card+ " gift card balance "+"                                                   $");
        System.out.printf("%.1f",leftoverMoney);
        // Make a line of space
        System.out.println(" ");
        System.out.println("--------------------------------------------------------------------------------------");
        // Let the user know that the invoice worked
        System.out.println("Invoice generated successfully.");
        // Some lines of Break
        System.out.println(" ");
        System.out.println(" ");
        // Give a goodbye greeting to the user
        System.out.println("Thank you for using my bespoke Concordia Ready-to-Eat Meals Invoice Program!");
        // close scanner
        scanner.close();
    }
}
