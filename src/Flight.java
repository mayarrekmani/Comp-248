public class Flight {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 4
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    //Create private files for each flight
    private String flightName;
    private String flightCode;
    private String flightPermit;
    private Person pilot;
    private Person[] flightAttend;
    private Person[] passenger;
    // make getter() to return back the attribute of each
    public String getFlightName() {
        return flightName;
    }
    public String getFlightCode() {
        return flightCode;
    }
    public String getFlightPermit(){
        return flightPermit;
    }
    public Person getPilot(){
        return pilot;
    }
    public Person[] getFlightAttend(){
        return flightAttend;
    }
    public Person[] getPassenger(){
        return passenger;
    }
    // make setter() to set the attribute
    //make sure the flight name is always in upper case
    public void setFlightName(String inFlightName) {
        this.flightName = Person.upperCase(inFlightName);
    }
// make sure the flight code is in uppercase
    public void setFlightCode(String inFlightCode) {
        this.flightCode = Person.upperCase(inFlightCode);
    }
    //make sure the flight permit is in camel case
    public void setFlightPermit(String inFlightPermit) {
        this.flightPermit = Person.upperCamelCase(inFlightPermit);
    }
    public void setPilot(Person inPilot) {
        this.pilot = inPilot;
    }

    public void setFlightAttend(Person[] inFlightAttend) {
        this.flightAttend = inFlightAttend;
    }

    public void setPassenger(Person[] inPerson) {
        this.passenger = inPerson;
    }
    //make an empty constructor to store the calues
    public Flight(){
        flightName = null;
        flightCode = null;
        flightPermit= null;
        pilot = null;
        flightAttend = new Person[20];
        passenger = new Person[20];
    }
    // make a constructor that has all attributes
    public Flight(String inFlightName, String inFlightCode, String inFlightPermit, Person inPilot, Person[] inFlightAttend, Person[] inPerson){
        flightName = inFlightName;
        flightCode = inFlightCode;
        flightPermit = inFlightPermit;
        pilot = inPilot;
        flightAttend = inFlightAttend;
        passenger = inPerson;
    }
    //create a tostring method to return back according to the appropriate manner
    public String toString(){
        return (Person.upperCase(flightName)+Person.multiUpperCamelCase(flightCode)+Person.upperCamelCase(flightPermit)+pilot+ flightAttend.length +passenger.length);
    }
    //make a method to add people to the array
public void  appendToPersonArr(Person[] chrArr, int mode){
        // dependong on if the user wants to add to flight attendants(103) or to passengers(104) make if statements
        if (mode==103){
            //create a for loop that is less than the chr array
            for (int i=0;i< chrArr.length;i++){
                // make a boolean to make sure that teh person exists
                boolean doesPersonExist = false;
                //create an empty int d
                int d = 0;
                //create another for loop the length of flight attend to see see whether at flight attend it is empty breaking out from the loop
                for(int j=0; j< flightAttend.length;j++){
                    if (flightAttend[j]==null){
                        // make d = j so that you can later add it to the array
                        d=j;
                        break;
                    }
                    //if it is not empty try to see if it already exists and let the user know it already exists
                    else if (chrArr[i].equals(flightAttend[j])){
                        // print already exists chrArr[i].toString
                        System.out.println("Already exists: "+chrArr[i]);
                        // doesPersonExist = true
                        doesPersonExist=true;
                    }

                }
                //make if statemnt for when the person does not exist
                if (!doesPersonExist){
                    //add person and print message
                    System.out.println("Succesfully Added: "+chrArr[i]);
                    //add to flight attendant using the int d stored from before
                    this.flightAttend[d]= chrArr[i];
                }
                }
            }

            // do the exact same as when mode is 103 to 104
        if(mode==104){
            {
                //create a for loop that is less than the chr array
                for (int i=0;i< chrArr.length;i++){
                    // make a boolean to make sure that teh person exists
                    boolean doesPersonExist = false;
                    //create an empty int d
                int d = 0;
                    //create another for loop the length of flight attend to see see whether at flight attend it is empty breaking out from the loop
                for(int j=0; j< passenger.length;j++){
                    if (passenger[j]==null){
                        // make d = j so that you can later add it to the array
                        d=j;
                        break;
                    }
                    //if it is not empty try to see if it already exists and let the user know it already exists
                    else if (chrArr[i].equals(passenger[j])){
                        // print already exists chrArr[i].toString?
                        System.out.println("Already exists: "+chrArr[i]);
                        // doesPersonExist = true
                        doesPersonExist=true;
                    }

                }
                    //make if statemnt for when the person does not exist
                if (!doesPersonExist){
                    //add person and print message
                    System.out.println("Succesfully Added: "+chrArr[i]);
                    //add to passengers using the d integer stored from before
                    this.passenger[d]= chrArr[i];
                }
            }
        }
        }
}
// make a method to delete people from the array
    public void deleteToPersonArr(String inStr, int mode) {
        //create if statements for 103 and 104
        if (mode == 103) {
            //split the passenger entities by ;
            String[] passengerEntities = inStr.split(";");
            // make a boolean for when the berson was deleted
            boolean wasPersonDeleted = false;
            // make int a
            int a = 0;
            int x =0;
            // make a for loop to see if the flight attend is null
            // if it is null make sure that the passenger knows that they cant delete from an empty array
            for (int i=0;i<flightAttend.length;i++) {
                if (flightAttend[i] == null) {
                    x++;
                }
            }
            if (x== flightAttend.length){
                for (int i = 0;i<passengerEntities.length;i++) {
                    System.out.println("You cannot delete any entity from an empty array");
                }
                return;
            }

            for (int i = 0; i < passengerEntities.length; i++) {
                // make a for loop to see if they are getting deleted according to what the user gives you usinng int x as your way of knowing how many to compare too
                for (int j = 0; j < flightAttend.length; j++) {
                    wasPersonDeleted =false;
                    // see if the passenger entities equals using equals method the different id lettting the person know it was deleted and waspersondeleted will be true
                    if(flightAttend[j]!=null) {
                        if (passengerEntities[i].equals(flightAttend[j].getEntityID())) {
                            System.out.println("Succesfully Deleted: " + flightAttend[j]);
                            wasPersonDeleted = true;
                            flightAttend[j] = null;
                        }
                        // break the for loop
                        if (wasPersonDeleted == true) {
                            break;
                        }
                        // store int a to i
                        a = i;
                    }
                }
                // if the boolean is false print out a statement that prints out that the entities that wanted to be deleted was not found
                if (wasPersonDeleted == false) {
                    System.out.println("Entity not found: " + passengerEntities[a]);
                }
            }

        }
        // do same for 104 except for passenger
        if (mode == 104) {
            //split the passenger entities by ;
            String[] passengerEntities = inStr.split(";");
            // make a boolean for when the berson was deleted
            boolean wasPersonDeleted = false;
            // make int x and a
            int x = 0;
            int a = 0;
            // make a for loop to see if the flight attend is null
            for (int i=0;i<passenger.length;i++) {
                if (passenger[i] == null) {
                    x++;
                }
            }
            if (x== passenger.length){
                for (int i = 0;i<passengerEntities.length;i++) {
                    System.out.println("You cannot delete any entity from an empty array");
                }
                return;
            }

            for (int i = 0; i < passengerEntities.length; i++) {
                // make a for loop to figure out how many spaces are taken in flight attend
                // make a for loop to see if they are getting deleted according to what the user gives you usinng int x as your way of knowing how many to compare too
                for (int j = 0; j < passenger.length; j++) {
                    //reinitialize wasPerson deleted to false
                    wasPersonDeleted =false;
                    // see if the passenger entities equals using equals method the different id lettting the person know it was deleted and waspersondeleted will be true
                    if (passenger[j]!=null) {
                        if (passengerEntities[i].equals(passenger[j].getEntityID())) {
                            System.out.println("Succesfully Deleted: " + passenger[j]);
                            wasPersonDeleted = true;
                            passenger[j]=null;
                        }
                    }
                    // if it is true take it out fron the array by moving all other id
                    if(wasPersonDeleted==true){
                        break;
                    }
                    // store int a to i
                    a=i;
                }
                // if the boolean is false print out a statement that prints out that the entities that wanted to be deleted was not found
                if (wasPersonDeleted == false) {
                    System.out.println("Entity not found: " + passengerEntities[a]);
                }
            }
        }
    }
// update the passengers charges
    public void updatePersonCharge(String inStr){
        //split the array by ;
        String[] passengerCharges = inStr.split(";");
        // make sure that they are not adding or updating from an empty array
        int b = 0;
        for (int i=0;i<passenger.length;i++) {
            if (passenger[i] == null) {
                b++;
            }
        }

        if (b == passenger.length) {
                System.out.println("You cannot add/update charge using an EMPTY Array.");
                return;
            }

        // make a string that holds passengerID and charges
        String[] passengersIDandCharges;
        // make a boolean to see if the entity exists
            boolean doesEntityExist = false;
        // make a for loop that splits the array by a , as well reinitializes the boolean
            for (int i = 0; i < passengerCharges.length; i++) {
                passengersIDandCharges = passengerCharges[i].split(",");
                // make variable s
                String s =" ";
                // make a for loop that seperates the , making sure the first part is the entityID figure out who that it is
                for (int j = 0; j < passenger.length; j++) {
                    doesEntityExist = false;
                    // make if statement to see if their is an entity with the same ID and present the passenger as well as making sure the boolean is true
                    if(passenger[j]!=null) {
                        if (passengersIDandCharges[0].equals(passenger[j].getEntityID())) {
                            System.out.println("Succesfully Added/Updated: Charge for " + passenger[j]);
                            double chargePercent = Double.parseDouble(passengersIDandCharges[1]);
                            passenger[j].setChargePercent(chargePercent);
                            doesEntityExist = true;
                        }
                    }
                    if (doesEntityExist==true){
                        break;
                    }
                    // make s into the entity that was not found
                    s= passengersIDandCharges[0];
                    }
                // if boolean is false print out that the entity was not found
                    if (doesEntityExist==false){
                        System.out.println("Entity NOT found: "+s);
                }
            }
    }
    // make a method to present the passenger statistcs
    public void passengerStatistics(){
        // print out the flight name the code and the permit by getting them
        System.out.println(getFlightName()+" "+getFlightCode()+": "+getFlightPermit());
        //print out the pilot by getting the pilot
        System.out.println("pilot: Capt. "+getPilot());
        //initialize varibale x
        int x=0;
        // make a for loop to figure out the length of flight attend
        for (int z = 0; z < flightAttend.length; z++) {
            if (flightAttend[z] == null) {
                // x will hold how many flight attendants ther are
                x = z;
                break;
            }
        }
        // print out how many flight attendants there are
        System.out.println("Flight Attendants: "+x+" Flight Attendant(s)");
        //initialize variable g
        int g =0;
        // make a for loop to figure out the length of passengees
        for (int z = 0; z < passenger.length; z++) {
            if (passenger[z] == null) {
                // g will hold how many passengers ther are
                g = z;
                break;
            }
        }
        // present how many passengers there are
        System.out.println("The number of passengers registered with the flight: "+g+" passengers");
        System.out.println(".................................");
        // make a for loop to present each individual passenger
        for (int n = 0; n<g;n++){
            System.out.println((n+1)+". "+passenger[n]);
        }
        System.out.println(".................................");
    }
    // make a for loop for the flight stats
    public void flightStats(){
        //write flight name and bring it in
        System.out.println("Flight Name"+"\t"+":"+getFlightName());
        //write flight code and bring it in
        System.out.println("Flight Code"+"\t"+":"+getFlightCode());
        // write permit and bring it in
        System.out.println("Permit"+"\t"+":"+getFlightPermit());
        //write pilot and bring it in
        System.out.println("pilot Name"+"\t"+":"+getPilot());
        //write out Flight Attendants first figuring out how many flight attendants you have
        int x=0;
        // figure out how many flight attendants you have
        for (int z = 0; z < flightAttend.length; z++) {
            if (flightAttend[z] == null) {
                // make x the amount of flight attendants you have
                x = z;
                break;
            }
        }
        // make a for loop to present the flight attendants you have
        for (int n = 0; n<x;n++){
            System.out.println("Flight Attendant"+"\t"+(n+1)+" : "+flightAttend[n]);
        }
        // initialize variable g to see how many passengers there are
        int g = 0;
        // make a for loop to see how many passengers you have
        for (int z = 0; z < passenger.length; z++) {
            if (passenger[z] == null) {
                g = z;
                break;
            }
        }
        // print out how many passenges you have
        System.out.println("Registered passengers: "+g);
        System.out.println(".................................");

    }
    // make a method to present your charge sheet
    public void chargeSheet() {
        // make variable g to see how many passengers you have
        int g = 0;
        for (int z = 0; z < passenger.length; z++) {
            if (passenger[z] == null) {
                g = z;
                break;
            }
        }
        // for each passenger you have print out the id last name first name and their charge
            {
            for (int i = 0; i < g; i++) {
                System.out.println(".   " + (i + 1) + ". " + passenger[i].getEntityID() + " " + passenger[i].getLastName() + "\t"+"\t" + passenger[i].getFirstName() + "\t" + passenger[i].getChargePercent());
            }
            System.out.println(".................................");
        }
    }

}
