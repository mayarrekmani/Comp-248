import java.util.Scanner;

public class FlightDriver {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 4
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    public static void main(String[] args) {
        // display welcome message
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("| Simple Flights Management System (SMFS)                                            |");
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        //bring in scanner
        Scanner scanner = new Scanner(System.in);
        //space
        System.out.println(" ");


        System.out.println("Code - > Description");
        //Write the options the user has
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("101 -> Define the Flight");
        System.out.println("102 -> Add Pilot to the Flight");
        System.out.println("103 -> Add Flight Attendants to the Flight");
        System.out.println("104 -> Register Passengers to the Flight");
        System.out.println("105 -> Deregister Flight Attendant(s) and/or Passenger(s)");
        System.out.println("106 -> Enter/Update Passenger(s) Charges");
        System.out.println("107 -> Display Passengers' Statistics");
        System.out.println("108 -> Display Flight Statistics");
        System.out.println("109 -> Display Chargesheet");
        System.out.println("110 -> Exit");
        //write space
        System.out.println();
        //Prompt user to put an input
        System.out.print("Please enter a Code, from the aforementioned, that corresponds to your task: ");
        int code = scanner.nextInt();
        // clear out the line
         scanner.nextLine();
         // make variable flight which will be where we store all the values making sure it is brought in using FLight
        Flight flight1;
        flight1 = new Flight();
        // int x will control how many times the loop has been run, as the first two times it says succesful operation
        int x = 0;
        // create a while loop to constantly ask the user for their input
        while (code != 110) {
            //Create an if statement for 101
            if (code == 101) {
                // prompt user to define the information
                System.out.println("...Define Flight...");
                System.out.println("......................");
                System.out.println("Enter the Flight information (FlightName FlightCode Permit) as a single-line entry:");
                // Make several scans to grab different variables that must be found
                String flightName = scanner.next();
                String flightCode = scanner.next();
                String flightPermit = scanner.next();
                // set all the variables to the appropriate attribute
                flight1.setFlightName(flightName);
                flight1.setFlightCode(flightCode);
                flight1.setFlightPermit(flightPermit);
                //clear the scanner
                scanner.nextLine();
            }
// Make if statement for 102
        if (code == 102) {
            //Creat welcome message
            System.out.println("...Add the Pilot to the Flight..");
            System.out.println("......................");
            System.out.println("Enter the Pilot's information (EmployeeID FirstName LastName) as a single-line entry:");
            //prompt the user and store the variables using different scanners to set the scanner
            String pilotInformation = scanner.next();
            String pilotFirstName = scanner.next();
            String pilotSeconName = scanner.next();
            //clear the scanner
            scanner.nextLine();
            //Bring in a Person to define pilot
            Person pilot;
            pilot = new Person();
            //Set all appropriate attributes to the pilot
            pilot.setEntityID(pilotInformation);
            pilot.setFirstName(pilotFirstName);
            pilot.setLastName(pilotSeconName);
            //Set the pilot to the first flight
            flight1.setPilot(pilot);
        }
            // make if statement for 103
        if (code==103){
            //display welcome
            System.out.println("...Add the Flight Attendants to Flight..");
            System.out.println("............................................................");
            System.out.println("Enter the Flight Attendant(s) Information (ID1,FirstName1,LastName1;ID2,FirstName2,LastName2) as a single-line entry:");
            //take in input from user
            String attendantsToBeAdded = scanner.next();
            // Bring in the method from person to make the string to array
            Person[] arrayOfAttendantsToBeAdded = Person.inStrToPersonArr(attendantsToBeAdded);
            //bring in the method to add the flight attendants to the flight
            flight1.appendToPersonArr(arrayOfAttendantsToBeAdded,code);
        }
            //make if statement for 104
        if (code==104){
            //display welcome
            System.out.println("...Register Passenger(s) at Flight..");
            System.out.println("............................................................");
            System.out.println("Enter the Passengers Information (ID1,FirstName1,LastName1;ID2,FirstName2,LastName2) as a single-line entry:");
            // take in input from user
            String passengersToBeAdded = scanner.next();
            // Bring in the method from person to make the string to array
            Person[] arrayOfPassengersToBeAdded = Person.inStrToPersonArr(passengersToBeAdded);
            // bring in the method to put passengers in the flight
            flight1.appendToPersonArr(arrayOfPassengersToBeAdded,code);
        }
        //make an if statement for 105
        if (code==105){
            //display welcome
            System.out.println("...Deregister Flight Attendant(s) and/or Passenger(s)..");
            System.out.println("............................................................");
            // ask for user input
            System.out.println("Enter '103' to deregister FLight Attendant(s) and '104' to deregister Passenger(s):");
            int deregister = scanner.nextInt();
            //prompt user for information of the people they want to deregister
            System.out.println("Enter information of entities(ID1;ID2): ");
            String entities = scanner.next();
            // bring in the method to deregister passengers or attendants from the flight
            flight1.deleteToPersonArr(entities,deregister);

        }
        // make an if statement for 106
            if (code==106){
                //display welcome
                System.out.println("...Enter/Update Passenger(s) Charges...");
                System.out.println("............................................................");
                System.out.println("Enter Passengers' Charges (ID1,Charge1;ID2,Charge2) :");
                // ask for user input
                String passengersCharges = scanner.next();
                //put it through the appropriate method to add charges to the passenger
                flight1.updatePersonCharge(passengersCharges);
            }
            //make if statement for 107
            if (code==107){
                //display welcome
                System.out.println("...Display Passengers' Statistics...");
                System.out.println();
                System.out.println("............................................................");
                //call in the method to give passenger statistics
                flight1.passengerStatistics();
            }
            //make if statement for 108
            if (code==108){
                //display welcome
                System.out.println("...................Flight Statistics.........................");
                System.out.println();
                System.out.println("............................................................");
                //call in the method to bring in flight statistsics
                flight1.flightStats();
            }
            // make if statement for 109
            if (code==109){
                //display welcome
                System.out.println("........................Flight Chargesheet.....................");
                System.out.println();
                System.out.println("............................................................................");
                //call in the method to give the chargesheet
                flight1.chargeSheet();
            }
        // re prompt the user to give you different codes
            //make if statement to see how many times the system has been run
            if (x<2){
                System.out.print("Succesful Operation! Kindly continue by entering a Code, from the menu above, that correponds to your task: ");
            }
            //increment x
            x++;
              if (x>=2){
                System.out.print("Kindly continue by entering a Code, from the menu above, that correponds to your task: ");
            }
        code = scanner.nextInt();
    }
        // write exit message
        System.out.println("Simple SFMS >>> Exiting...");
        System.out.println();
        System.out.println("Thank you for fostering our Simple Flights Management System (SFMS).");
        //close scanner and system
        System.exit(0);
        scanner.close();
        }
    }
//Airbus_a320-214 us_airways1549 valid2022-2029
//4011447800,Sarah,Clay;7840114400,Dax,Owen;4020360400,Cole,Blank;40258818900,Adel,Diaz;4022639500,liza,Ross
// 4011447800,201.15;7840114400,108.32;4020360400,75.25;4025818900,74.56;4022639500,99.15
// 226859739,Stephen,Prince;226859739,Stephen,Prince;685973229,Maria,Torre;73226589,Belle,Watts;325972689,Leia,Hull
//226859739;685973229;6;325972689;
//rekmaniboeing767 ca_airway1567 valid2025-2030
//5678236 nauar rekmani
//3745375,mayar,rekmani;55646358,ali,rekmani;3186310,ana,aguiar;572358326,rayan,rekmani;6472546,juan,mendez;5676556,dylan,ribeiro
//163547,alex,pereira;41,declan,rice;34565432,charles,oliveira;56787654,magomed,ankalaev;5678765869,jon,jones;56787654,magomed,ankalaev;163547,alex,pereira