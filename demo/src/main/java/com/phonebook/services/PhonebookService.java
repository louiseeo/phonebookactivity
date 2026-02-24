package com.phonebook.services;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.phonebook.models.Contact;

public class PhonebookService {
    private Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact c) {
        contacts.put(c.getPhoneNumber(), c);
    }

    public void searchContact(String name) {
        contacts.containsKey(name);
    }

    public void removeContact(String name) {
        contacts.remove(name);
    }

    public void saveToCSV(String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Contact c : contacts.values()) {
                // bw.write(contacts.toCsvString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
