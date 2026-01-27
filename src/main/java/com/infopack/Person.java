package com.infopack;


import java.util.ArrayList;
import java.util.Scanner;

public class Person {


    //a person has
    //--------------------------------------------------------------------------------variables
    private String name;
    private int age;
    private String birthday;
    private String phoneNumber;
    private String email;
    private String homeAddress;
    private String allergies;
    private String medication;
    private String specialneedsOrAccomodations;
    private String insuranceCompany;


    //getters
    //-------------------------------------------------------------------------------getters
    public String get_name() {
        return name;
    }

    public int get_age() {
        return age;
    }

    public String get_birthday() {
        return birthday;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public String getAllergies() {
        return allergies;
    }

    public String getMedication() {
        return medication;
    }

    public String getSpecialneedsOrAccomodations() {
        return specialneedsOrAccomodations;
    }

    public String getInsuranceCompany() {
        return insuranceCompany;
    }


    //setters
    //-------------------------------------------------------------------------------setters
    // allows you to make changes to your variables
    //these variables belong to the class - human


    public void set_name(String name) {
        this.name = name;
    }

    public void set_age(int age) {
        this.age = age;
    }

    public void set_birthday(String birthday) {
        this.birthday = birthday;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public void setMedication(String medication) {
        this.medication = medication;
    }

    public void setSpecialneedsOrAccomodations(String specialneedsOrAccomodations) {
        this.specialneedsOrAccomodations = specialneedsOrAccomodations;
    }

    public void setInsuranceCompany(String insuranceCompany) {
        this.insuranceCompany = insuranceCompany;
    }


    //builds a person
    //-------------------------------------------------------------------------------constructor
    //11 paramteres in Person constructor//
    //the constructor will be used when creating a new person
    //the parameters will hold the vaules that will be assigned to the varibles of the human
    Person(String name,
           int age,
           String birthday,
           String phoneNumber,
           String email,
           String homeAddress,
           String allergies,
           String medication,
           String specialneedsOrAccomodations,
           String insuranceCompany) {

        this.name = name;
        this.age = age;
        this.birthday = birthday;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.homeAddress = homeAddress;
        this.allergies = allergies;
        this.medication = medication;
        this.specialneedsOrAccomodations = specialneedsOrAccomodations;
        this.insuranceCompany = insuranceCompany;
    }


    //methods/functions of the class human


    //----------------------------------------------------------------------------------------------------display personInfo DONE!!!
    public void personInfo() {
        System.out.println("this information is for ---> " + name);
        System.out.println("Age: " + age);
        System.out.println("Birthday: " + birthday);
        System.out.println("PhoneNumber: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("HomeAddress: " + homeAddress);
        System.out.println("allergies: " + allergies);
        System.out.println("medication: " + medication);
        System.out.println("SpecialneedsOrAccomodations: " + specialneedsOrAccomodations);
        System.out.println("insuranceCompany: " + insuranceCompany);
        System.out.println(); //just spacing
    }

}