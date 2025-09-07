import java.util.Scanner;

public class A3_Q2 {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 3
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    // In this program it will determine how much a movie theatre makes given the amount of theatre rooms used
    public static void main(String[] args){
        // Display Welcome Message
        System.out.println("\\----------------------------------------------------------------------\\");
        System.out.println("/                  Montreal CineFun Bookkeeping Program                  /");
        System.out.println("\\----------------------------------------------------------------------\\");
        //Bring in a scanner
        Scanner scanner = new Scanner(System.in);
        // Prompt the user to enter the theatre room he will use
        System.out.println("Please enter the theatre rooms you are using today (room|revenue and seperated by a semicolon:");
        String cinema = scanner.next();
        // make if statement for 0
        if (cinema.equals("0")) {
            System.out.println("You are not using any theater room today!");
        }
        else {// split the cinema by ;
            String[] cinemaSplit = cinema.split(";");
            // make variables for int and Strings
            char [][] nameOfCinema = new char[cinemaSplit.length][];
            int[] costOfCinema = new int[cinemaSplit.length];
            //String[] nameOfCinema = new String[cinemaSplit.length];
            // make for loop for each cinema
           for (int i = 0; i < cinemaSplit.length; i++) {
               // make k to make the first cinema as a sentence
               String k = cinemaSplit[i];
               // then split the k when a | appears
               String[] cinemaSplitAgain = k.split("\\|");
               // add the part before| to a char array as it is all a string
               nameOfCinema[i] = cinemaSplitAgain[0].toCharArray();
               // add what is after the | whcih will be an int
               costOfCinema[i] = Integer.parseInt(cinemaSplitAgain[1]);
            }
           // List all the list of the theatre rooms
            System.out.println("Here is the list of theater rooms you are using today:");
           System.out.println(" ");
           // make a for loop for the name of the cinema makking sure it lists the first cinema after the other as well making sure to put each char seperate and display the entire word
           for (int j = 0; j< cinemaSplit.length;j++){
               System.out.print("No."+(j+1)+" ");
               //display the String nameOfCinema[j]
               char[] strAux = nameOfCinema[j];
               for(int a = 0; a< strAux.length; a++){
                   System.out.print(strAux[a]);
               }
               System.out.println();
           }
           // make a variable double for sum
           double sum=0;
           // make a sum cost of the cinema by adding all the values in costOfCinema
           for (int z = 0; z< cinemaSplit.length;z++){
               sum+=costOfCinema[z];
           }
           // Make a value for average and a char label
           double avg = (sum/(cinemaSplit.length));
           char label ;
           // Make if statements for all the average of the theatre rooms revenue
           if (avg<300){
               label = 'L';
           }
           else if ((300<=avg)&&(avg<500)) {
               label ='M';
           } else if ((500<=avg)&&(avg<800)) {
               label = 'R';
           } else if ((800<=avg)&&(avg<1000)) {
               label = 'H';
           }
           else{
               label ='V';
           }
           //Display the average of theatre rooms as well as label according to the average
            System.out.println("The average of the theater rooms revenue is $"+(avg)+" and today's average revenue is labeled as: "+ label);
        }
        // Display Goodbye Message
System.out.println(" ");
        System.out.println("Thank you for using Montreal CineFun Bookkeping Program!");
        scanner.close();

    }
}
