import java.util.Scanner;

public class A3_Q1 {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 3
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    // This program will read out a student id making sure that it is 8 digits long and starts with either 2 or 4 as well will tell you how many merit points can be earned in total for every given course
    public static void main(String[] args) {
        //Display welcome message
        System.out.println("____****_______****________****_______****_______****_______****___");
        System.out.println("   Welcome to Concordia mid-degree Meritas Program");
        System.out.println("____****_______****________****_______****_______****_______****___");
        // bring in a scanner
        Scanner scanner = new Scanner(System.in);
        //Prompt the user to enter their student ID
        System.out.println("Enter your student ID: ");
        //Create variable for ID
        int studentID = scanner.nextInt();
        // Create equation for 2 and 4
        int equation = studentID/10000000;
        // create a while loop for error codes if original entry is not valid
        while ((equation!=2)&&(equation!=4))
        {
            System.out.println("Error: Your input/entry is not a valid student ID. Kindly retry again!");
            System.out.println("Enter your student ID: ");
            studentID= scanner.nextInt();
            equation =studentID/10000000;
        }
        System.out.println(" ");
// create a welcome message for jackpot for concoridia
        System.out.println("----$$$$-------$$$$-------$$$$-------$$$$-------$$$$----$$$$----");
        System.out.println("   Your Jackpot for Concordia mid-degree Meritas Program is:");
        System.out.println("----$$$$-------$$$$-------$$$$-------$$$$-------$$$$----$$$$----");
        //create space
        System.out.println(" ");
        // create variable to increment for 232
        int category232 =1;
        int remainder232 =0;
        int value232;
        int meritPoints232 =0;
        // talk sbout merit points for comp 232
        System.out.println("In the merit points of Comp 232, the numbers that are multiple of category 1 are:");
        // create a for loop
        for (value232 =1; (value232 <=8); value232++)
        {
            //make the remainder a function of the value and the category as it is a multiple of it
            remainder232 = value232 % category232;
            // make sure that you only make operations if the remainder is 0
            if (remainder232==0)
            {
                // show if the value is valid
                System.out.print(value232 +",");
                // make sure to add the valid values to the merit points
                meritPoints232 += value232;
            }
        }
        // print out how much the value is
        System.out.print("==> The CryptoSkill value "+ meritPoints232);
        // do the same as above for each class
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category248 =2;
        int remainder248 =0;
        int value248;
        int meritPoints248 =0;
        // talk sbout merit points for comp 248
        System.out.println("In the merit points of Comp 248, the numbers that are multiple of category 2 are:");
        // create a for loop making sure that
        for (value248 =1; (value248 <=15); value248++)
        {
            remainder248 = value248 % category248;
            if (remainder248==0)
            {
                System.out.print(value248 +",");
                meritPoints248 += value248;
            }
        }
        // add the merit points of the previous courses to the next do this for every class
        meritPoints248 +=meritPoints232;
        System.out.print("==> The CryptoSkill value "+ meritPoints248);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        // create variables for each class you mmust do this for each class
        int category228 =3;
        int remainder228 =0;
        int value228;
        int meritPoints228 =0;
        // talk sbout merit points for comp 228
        System.out.println("In the merit points of Comp 228, the numbers that are multiple of category 3 are:");
        // create a for loop making sure that all values are valid
        for (value228 =1; (value228 <=24); value228++)
        {
            remainder228 = value228 % category228;
            if (remainder228==0)
            {
                System.out.print(value228 +",");
                meritPoints228 += value228;
            }
        }
        meritPoints228 +=meritPoints248;
        System.out.print("==> The CryptoSkill value "+ meritPoints228);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category233 =4;
        int remainder233 =0;
        int value233;
        int meritPoints233 =0;
        // talk sbout merit points for comp 233
        System.out.println("In the merit points of Comp 233, the numbers that are multiple of category 4 are:");
        // create a for loop making sure that all values are valid
        for (value233 =1; (value233 <=31); value233++)
        {
            remainder233 = value233 % category233;
            if (remainder233==0)
            {
                System.out.print(value233 +",");
                meritPoints233 += value233;
            }
        }
        meritPoints233 +=meritPoints228;
        System.out.print("==> The CryptoSkill value "+ meritPoints233);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category249 =5;
        int remainder249 =0;
        int value249;
        int meritPoints249 =0;
        // talk sbout merit points for comp 249
        System.out.println("In the merit points of Comp 249, the numbers that are multiple of category 5 are:");
        // create a for loop making sure that
        for (value249 =1; (value249 <=37); value249++)
        {
            remainder249 = value249 % category249;
            if (remainder249==0)
            {
                System.out.print(value249 +",");
                meritPoints249 += value249;
            }
        }
        meritPoints249 += meritPoints233;
        System.out.print("==> The CryptoSkill value "+ meritPoints249);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category282 =6;
        int remainder282 =0;
        int value282;
        int meritPoints282 =0;
        // talk sbout merit points for encs 282
        System.out.println("In the merit points of Encs 282, the numbers that are multiple of category 6 are:");
        // create a for loop making sure that
        for (value282 =1; (value282 <=49); value282++)
        {
            remainder282 = value282 % category282;
            if (remainder282==0)
            {
                System.out.print(value282 +",");
                meritPoints282 += value282;
            }
        }
        meritPoints282 +=meritPoints249;
        System.out.print("==> The CryptoSkill value "+ meritPoints282);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category348 =7;
        int remainder348 =0;
        int value348;
        int meritPoints348 =0;
        // talk sbout merit points for comp 348
        System.out.println("In the merit points of Comp 348, the numbers that are multiple of category 7 are:");
        // create a for loop making sure that
        for (value348 =1; (value348 <=51); value348++)
        {
            remainder348 = value348 % category348;
            if (remainder348==0)
            {
                System.out.print(value348 +",");
                meritPoints348 += value348;
            }
        }
        meritPoints348 +=meritPoints282;
        System.out.print("==> The CryptoSkill value "+ meritPoints348);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category352 =8;
        int remainder352 =0;
        int value352;
        int meritPoints352 =0;
        // talk sbout merit points for comp 248
        System.out.println("In the merit points of Comp 352, the numbers that are multiple of category 8 are:");
        // create a for loop making sure that
        for (value352 =1; (value352 <=65); value352++)
        {
            remainder352 = value352 % category352;
            if (remainder352==0)
            {
                System.out.print(value352 +",");
                meritPoints352 += value352;
            }
        }
        meritPoints352 +=meritPoints348;
        System.out.print("==> The CryptoSkill value "+ meritPoints352);
        System.out.println(" ");
        System.out.println(" ");
        // the count must match the category of each course
        int category346 =9;
        int remainder346 =0;
        int value346;
        int meritPoints346 =0;
        // talk sbout merit points for comp 248
        System.out.println("In the merit points of Comp 346, the numbers that are multiple of category 9 are:");
        // create a for loop making sure that
        for (value346 =1; (value346 <=79); value346++)
        {
            remainder346 = value346 % category346;
            if (remainder346==0)
            {
                System.out.print(value346 +",");
                meritPoints346 += value346;
            }
        }
        meritPoints346 +=meritPoints352;
        System.out.print("==> The CryptoSkill value "+ meritPoints346);
        // Display Goodbye message
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Thank you for using my bespoke Concordia mid-degree Meritas Program!");
        scanner.close();


    }
}
