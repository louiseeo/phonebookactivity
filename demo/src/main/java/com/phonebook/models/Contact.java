package com.phonebook.models;

public class Contact {
    // Private fields
    private String name;
    private String phoneNumber;
    private String email;

    // Parameterized constructor
    public Contact(String name, String phoneNumber, String email){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // Getters
    public String getName(){
        return name;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public String email(){
        return email;
    }

    // Setters
    public void setName(String name){
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber){
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String toCsvString(){
        return name + "," + phoneNumber + "," + email;
    }
    
}
