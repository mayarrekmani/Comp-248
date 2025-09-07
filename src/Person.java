public class Person {
    //------------------------------------------------------------------------------------------------------------------
    // Assignment 4
    // Written by: Mayar Rekmani 40309949
    // For COMP 248 Section U - Winter 2025
    //------------------------------------------------------------------------------------------------------------------
    // make attributes making sure they are private
    private String entityID;
    private String firstName;
    private String lastName;
    private double chargePercent;

    // make getter() to return back the attribute of each
    public String getEntityID() {
        return this.entityID;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public double getChargePercent() {
        return this.chargePercent;
    }

    // make setter() to set the attribute
    public void setEntityID(String inEntityID) {
        this.entityID = inEntityID;
    }
// the setter of the first name should have upper camel case so bring in the method to do it
    public void setFirstName(String inFirstName) {
        this.firstName = upperCamelCase(inFirstName);
    }
// make sure that the last name is always in upper case
    public void setLastName(String inLastName) {
        this.lastName = upperCase(inLastName);
    }

    public void setChargePercent(double inChargePercent) {
        this.chargePercent = inChargePercent;
    }

    // make an empty constructor with no values in it
    public Person() {
        entityID = null;
        firstName = null;
        lastName = null;
        chargePercent = 0;
    }
//make a constructor with variables in it
    public Person(String inEntityID, String inFirstName, String inLastName) {
        this.entityID = inEntityID;
        this.firstName = inFirstName;
        this.lastName = inLastName;
        this.chargePercent = 0;
    }

    public Person(Person objPerson) {
        this.entityID = objPerson.getEntityID();
        this.firstName = objPerson.getFirstName();
        this.lastName = objPerson.getLastName();
        this.chargePercent = objPerson.getChargePercent();
    }
// make an equals method to compare two objects
    public boolean equals(Person anotherPerson) {
        return this.entityID.equals(anotherPerson.getEntityID());
    }
// make a to string method to make sure it brings in the appropriate way
    public String toString() {
        return (upperCase(lastName) + " , " + multiUpperCamelCase(firstName)+ " " + "(" + entityID + ")");
    }
// make a method to make things upper camel case
    public static String upperCamelCase(String inStr) {
        // make the first letter uppper case
        String firstLetter = inStr.substring(0, 1).toUpperCase();
        // add the rest of the word
        String restOfWord = inStr.substring(1);
        //bring back the result
        String result = firstLetter + restOfWord;
        return result;
    }
// make a method that does the same as upper camel case for multiple words
    public static String multiUpperCamelCase(String inStr) {
        String[] arrayOfWords = inStr.split(" ");
        String result = "";
        // make a for loop to put a camel case on each word
        for (int i = 0; i < arrayOfWords.length; i++) {
            result += upperCamelCase(arrayOfWords[i]) + " ";
        }
        //return the resulting word
        return result;
    }
//make a method to make it upper case
    public static String upperCase(String inStr) {
        // make the string into upper case
        inStr =inStr.trim();
        String result = inStr.toUpperCase();
        //return the result
        return result;
    }
//make method to put a string into an array of peope
    public static Person[] inStrToPersonArr(String inStr) {
        //seperate the string by;
        String[] arrayOfPeople = inStr.split(";");
       // make an attribute that is the length of the arrays that were split
        Person[] result = new Person[arrayOfPeople.length];
        // make a for loop that grabs the word splits it by comma and seperates it and saves it into the order of the constructor method
        for (int i = 0; i < arrayOfPeople.length; i++) {
            String[] arrayOfAttributes = arrayOfPeople[i].split(",");
            Person person = new Person(arrayOfAttributes[0], upperCamelCase(arrayOfAttributes[1]), upperCase(arrayOfAttributes[2]));
            result[i] = person;
        }
        //return the result
        return result;
    }
}

