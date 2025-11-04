package PIA;
import Exceptions.EmptyContactException;
import Exceptions.NoResultFoundException;

import java.util.ArrayList;
import java.util.List;


public class Phonebook {
    private List<Contact> contacts;
    private String name;

    public Phonebook() {
        this.contacts = new ArrayList<>();
        this.name = "";

    }
    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void addContact(Contact contact) {
        contacts.add(contact);

    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void viewContacts() {
        valid();
        for (Contact contact : contacts) {
            System.out.println(contact);
        }


    }

    private void valid() {
        if (contacts.isEmpty()) {
            throw new EmptyContactException("No contacts found");
        }
    }

    public void searchContact(String name){
        boolean found = false;
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + contact);
                found = true;
            }
        }
        if (!found) {
            throw new NoResultFoundException("No results found");
        }
    }

    public void deleteContact(String name){
            boolean found = false;
            for (int count = 0; count < contacts.size(); count++) {
                Contact contact = contacts.get(count);
                if (contact.getName().equalsIgnoreCase(name)) {
                    contacts.remove(count);
                    found = true;
                    break;
                }
            }
            if (!found) {
                throw new NoResultFoundException("No results found");
            }
        }


}
