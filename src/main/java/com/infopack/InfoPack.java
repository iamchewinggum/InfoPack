package com.infopack;
/*
this is the app
 */
import java.util.Scanner;
import java.util.ArrayList;
import java.awt.Desktop;
import java.io.File;


public class InfoPack {
    //variables for class InfoPack



    //private boolean - AppIsrunning

    private boolean AppIsrunning;

    //arraylist for objects -> Person
    ArrayList<Person> familyMembers;




    //constructor
    //this is the app

    InfoPack(){
        this.AppIsrunning = true;
        //creating a new instance of familyMembers
        this.familyMembers = new ArrayList<>();

        runInfoPack(); //within runInfoPack.... AppIsrunning is used
    }





    //methods/functions//

    // this is where it all happens

    //methods/function
    //runInfoPack()

    public void runInfoPack(){


        //scanner will be used to get users input
        Scanner scanner = new Scanner(System.in);

        Messages m = new Messages();
        //m.get_hiMessage();
        //System.out.println(m.get_hiMessage());


        //app
        while(AppIsrunning){
            //System.out.println(messages.get_hiMessage());
            System.out.print("Welcome to InfoPack! Please enter your information to get started: ");
            System.out.println("\n");
            displayMenu();

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) { // 💡 Prevents crash when user presses enter
                System.out.println("Please enter a valid option.");
                continue;
            }

            int UserNumber;
            try {
                UserNumber = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }


            switch (UserNumber){

                case 1:
                    //PRINT OUT ABOUTINFOPACK
                    System.out.println(m.get_AboutInfoPack());
                    break;
                case 2:
                    //ADD A PERSON
                    System.out.println("Adding a family member: ");
                    Person newPerson = buildPerson(scanner);
                    addPerson(newPerson);

                    break;
                case 3:
                    //DELETE A PERSON

                    if(familyMembers.isEmpty()){
                        System.out.println("you dont have any family members!");
                        System.out.println("Adding a family member ");
                        break;
                    }

                    System.out.println("Who would you like to remove?");
                    String nameToRemove = scanner.nextLine().trim();
                    removePerson(nameToRemove);

                    break;
                case 4:
                    //UPDATE A PERSON

                    if(familyMembers.isEmpty()){
                        System.out.println("you dont have any family members!");
                        System.out.println("Adding a family member ");
                        break;
                    }

                    System.out.println("Who would you like to update?");
                    String nametoUpdate = scanner.nextLine().trim();
                    updatePerson(scanner,nametoUpdate);
                    break;
                case 5:
                    //VIEW ALL FAMILY MEMBERS
                    if(familyMembers.isEmpty()){
                        System.out.println("you dont have any family members!");
                        System.out.println("Adding a family member ");
                        break;
                    }

                    System.out.println("Viewing all family members information: ");
                    allFamilyMemberInfo();
                    break;
                case 6:
                    //WHO WOULD YOU LIKE TO LOOK AT?

                    if(familyMembers.isEmpty()){
                        System.out.println("you dont have any family members!");
                        System.out.println("Adding a family member ");
                        break;
                    }

                    System.out.println("Who would you like to look at?");
                    String lookfor = scanner.nextLine().trim();
                    lookForPerson(lookfor);
                    break;
                case 7:
                    //PRINTING INFOPACK

                    if(familyMembers.isEmpty()){
                        System.out.println("you dont have any family members!");
                        System.out.println("add a family member ");
                    }



                    System.out.println("Getting your InfoPack");
                    System.out.println("Creating your PDF file...");

                    String pdfContent = "****** InfoPack *******\n\n" + getPersonInfoAsString();

                    // Save to Downloads folder
                    String userHome = System.getProperty("user.home");
                    String downloadsPath = userHome + "/Downloads/infopack.pdf";

                    // Delete old file if it exists (optional but ensures clean overwrite)
                    File oldFile = new File(downloadsPath);
                    if (oldFile.exists()) {
                        oldFile.delete();
                        System.out.println("Old PDF deleted, creating new one...");
                    }

                    TestPDF.createPDF(pdfContent, downloadsPath);

                    // Automatically open the PDF
                    try {
                        File pdfFile = new File(downloadsPath);
                        if (Desktop.isDesktopSupported()) {
                            Desktop.getDesktop().open(pdfFile);
                            System.out.println("PDF saved to Downloads and opened!");
                            System.out.println("Location: " + downloadsPath);
                        }
                    } catch (Exception e) {
                        System.out.println("PDF created at: " + downloadsPath);
                    }
                    break;
                case 8:
                    //EXIT INFOPACK
                    ExitApp();
                    break;
                default:
                    System.out.println("Invalid Option");
            }
        }

    }





    // methods inside of InfoPack
    // methods ----------------------------------------------- functions


    //method used in runInfoPack
    //ExitApp
    private void ExitApp(){
        AppIsrunning = false;
        System.out.println("Exiting App");
    }


    //method used in runInfoPack
    //displayMenu
    private static void displayMenu(){
        System.out.println("1. About InfoPack");
        System.out.println("2. Add");
        System.out.println("3. Delete");
        System.out.println("4. Update a Person");
        System.out.println("5. view all members infomation");
        System.out.println("6. view a member's information");
        System.out.println("7. Download your InfoPack");
        System.out.println("8. Exit Application");

        System.out.println("select a number: ");
    }

    //method used in runInfoPack
    //buildPerson

    // Helper method to build a new Person interactively
    private static Person buildPerson(Scanner scanner) {
        System.out.print("Name: ");        String name = scanner.nextLine().trim();
        System.out.print("Age: ");         int age = safeInt(scanner.nextLine());
        System.out.print("Birthday: ");    String birthday = scanner.nextLine().trim();
        System.out.print("Phone: ");       String phone = scanner.nextLine().trim();
        System.out.print("Email: ");       String email = scanner.nextLine().trim();
        System.out.print("Address: ");     String address = scanner.nextLine().trim();
        System.out.print("Allergies: ");   String allergies = scanner.nextLine().trim();
        System.out.print("Medication: ");  String medication = scanner.nextLine().trim();
        System.out.print("Special Needs/Accommodations: ");
        String needs = scanner.nextLine().trim();
        System.out.print("Insurance Company: ");
        String insurance = scanner.nextLine().trim();

        return new Person(name, age, birthday, phone, email,
                address, allergies, medication, needs, insurance);
    }


    //method in buildPerson
    //safeInt

    private static int safeInt(String input) {
        try { return Integer.parseInt(input.trim()); }
        catch (Exception e) { return 0; }
    }































    //----------------------------------------------------------------------------------------------------display allFamilyMembersInfo DONE!!!
    public void allFamilyMemberInfo() {
        if(familyMembers.size() <= 0){
            System.out.println("you need to add a family member first");
        }

        for (int i = 0; i < familyMembers.size(); i++) {
            System.out.println("family member #" + (i + 1));
            familyMembers.get(i).personInfo();
        }



    }


    //---------------------------------------------------------------------------------------------------AddPerson DONE!!!
    public void addPerson(Person person) {

        if (familyMembers != null) {
            familyMembers.add(person); //adding person to arraylist
            System.out.println("new person was added to your InfoPack!");
            System.out.println("person added: " + person.get_name()); //getting the name of the person added
            System.out.println();
        } else {
            System.out.println("Cannot add family members.");
        }


    }


    //-------------------------------------------------------------------------------------------------removePerson DONE!!!


    public void removePerson(String name) {
        boolean found = false; //boolean, flag

        for (int i = 0; i < familyMembers.size(); i++) {
            if (name.equalsIgnoreCase(familyMembers.get(i).get_name())) { //going through all the family members
                System.out.println("deleting " + familyMembers.get(i).get_name());
                familyMembers.remove(i); //removing
                found = true;//flah
                break;
            }
        }

        if (!found) {
            System.out.println("Person named '" + name + "' not found in your InfoPack."); //if not found
        }
    }



    public void lookForPerson(String name) {
        //loop through arraylist to find this string
        boolean found = false; //flag

        for (int i = 0; i < familyMembers.size(); i++) {
            if (name.equalsIgnoreCase(familyMembers.get(i).get_name())) {
                System.out.println(name + "'s information");
                Person person = familyMembers.get(i);
                person.personInfo();
                found = true;
                break;
            }

        }
        if (!found) {
            System.out.println("Person named '" + name + "' not found in your InfoPack.");
        }

    }


    //------------------------------------------------------------------------------------------------updatePerson DONE!!!
    //what is p and what is it used for?
    //p is a person object
    //this person object can use any public person functions
    //function/methods it can use are:
    //get_name()
    //get_age()
    //get_birthday()
    //getPhoneNumber()
    //getEmail()
    //getHomeAddress()
    //getAllergies()
    //getMedication()
    //getSpecialneedsOrAccomodation()

    public void updatePerson(Scanner scanner, String name) {
        boolean found = false;
        if (familyMembers != null) {
            System.out.println("you need to add a family member first");
            System.out.println("add a family member to your InfoPack");
            return;
        }

        for (int i = 0; i < familyMembers.size(); i++) {
            Person P = familyMembers.get(i);
            if (name.equalsIgnoreCase(familyMembers.get(i).get_name())) {
                found = true;
                System.out.println("updating " + familyMembers.get(i).get_name());
                boolean updating = true;

                while (updating) {
                    update_menu();
                    int UserNumber = Integer.parseInt(scanner.nextLine().trim());

                    switch (UserNumber) {
                        case 1:
                            //Name
                            System.out.println("Enter the new name: ");
                            String newname = scanner.nextLine().trim();
                            P.set_name(newname);

                            System.out.println("The new name is: " + familyMembers.get(i).get_name());

                            break;
                        case 2:
                            //Age
                            System.out.println("Enter the new age: ");
                            int newage = Integer.parseInt(scanner.nextLine().trim());
                            P.set_age(newage);
                            System.out.println("The new age is: " + familyMembers.get(i).get_age());


                            break;
                        case 3:
                            //Birthday
                            System.out.println("Enter the new Birthday: ");
                            String newBirthday = scanner.nextLine().trim();
                            P.set_birthday(newBirthday);
                            System.out.println("The new Birthday is: " + familyMembers.get(i).get_birthday());


                            break;
                        case 4:
                            //PhoneNumber
                            System.out.println("Enter the new PhoneNumber: ");
                            String newPhoneNumber = scanner.nextLine().trim();
                            P.setPhoneNumber(newPhoneNumber);
                            System.out.println("The new PhoneNumber is: " + familyMembers.get(i).getPhoneNumber());
                            break;
                        case 5:
                            //Email
                            System.out.println("Enter the new Email: ");
                            String newEmail = scanner.nextLine().trim();
                            P.setEmail(newEmail);
                            System.out.println("The new Email is: " + familyMembers.get(i).getEmail());


                            break;
                        case 6:
                            //HomeAddress
                            System.out.println("Enter the new HomeAddress: ");
                            String newHomeAddress = scanner.nextLine().trim();
                            P.setHomeAddress(newHomeAddress);
                            System.out.println("The new HomeAddress is: " + familyMembers.get(i).getHomeAddress());

                            break;
                        case 7:
                            //Allergies
                            System.out.println("Enter the new Allergies: ");
                            String newAllergies = scanner.nextLine().trim();
                            P.setAllergies(newAllergies);
                            System.out.println("The new Allergies are: " + familyMembers.get(i).getAllergies());


                            break;
                        case 8:
                            //Medication
                            System.out.println("Enter the new Medication: ");
                            String newMedication = scanner.nextLine().trim();
                            P.setMedication(newMedication);
                            System.out.println("The new Medications are: " + familyMembers.get(i).getMedication());


                            break;
                        case 9:
                            //SpecialneedsOrAccomodations
                            System.out.println("Enter the new SpecialneedsOrAccomodations: ");
                            String newSpecialneedsOrAccomodations = scanner.nextLine().trim();
                            P.setSpecialneedsOrAccomodations(newSpecialneedsOrAccomodations);
                            System.out.println("The new SpecialneedsOrAccomodations are: " + familyMembers.get(i).getSpecialneedsOrAccomodations());


                            break;
                        case 10:
                            //InsuranceCompany
                            System.out.println("Enter the new InsuranceCompany: ");
                            String newInsuranceCompany = scanner.nextLine().trim();
                            P.setInsuranceCompany(newInsuranceCompany);
                            System.out.println("The new InsuranceCompany is: " + familyMembers.get(i).getInsuranceCompany());


                            break;
                        case 11:
                            //Done updating com.infopack.Person
                            updating = false;
                            break;
                    }

                }


            }

        }

        if (!found) {
            System.out.println("Person named '" + name + "' not found in your InfoPack.");
        }

    }








    //method
    //update_menu used in updatePerson method *
    public void update_menu() {
        System.out.println("1. name");
        System.out.println("2. Age");
        System.out.println("3. Birthday ");
        System.out.println("4. PhoneNumber ");
        System.out.println("5. Email ");
        System.out.println("6. HomeAddress ");
        System.out.println("7. allergies ");
        System.out.println("8. medication ");
        System.out.println("9. SpecialneedsOrAccomodations");
        System.out.println("10. insuranceCompany");
        System.out.println("11. Done updating person");

        System.out.println("select a number: ");
    }







    // Returns person info as a String
    // getPersonInfoAsString
    public String getPersonInfoAsString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < familyMembers.size(); i++) {

            sb.append("this information is for ---> ").append(familyMembers.get(i).get_name()).append("\n");
            sb.append("Name: ").append(familyMembers.get(i).get_name()).append("\n");
            sb.append("Age: ").append(familyMembers.get(i).get_age()).append("\n");
            sb.append("Birthday: ").append(familyMembers.get(i).get_birthday()).append("\n");
            sb.append("Phone: ").append(familyMembers.get(i).getPhoneNumber()).append("\n");
            sb.append("Email: ").append(familyMembers.get(i).getEmail()).append("\n");
            sb.append("Address: ").append(familyMembers.get(i).getHomeAddress()).append("\n");
            sb.append("Allergies: ").append(familyMembers.get(i).getAllergies()).append("\n");
            sb.append("Medication: ").append(familyMembers.get(i).getMedication()).append("\n");
            sb.append("Special Needs: ").append(familyMembers.get(i).getSpecialneedsOrAccomodations()).append("\n");
            sb.append("Insurance: ").append(familyMembers.get(i).getInsuranceCompany()).append("\n");
            sb.append("\n");
            sb.append("\n");
        }


        return sb.toString();
    }





}
