package PIA;
import Exceptions.NoResultFoundException;

import java.util.List;
import java.util.ArrayList;

public class Phonebooks {
    private List<Phonebook> phonebooks;

    public Phonebooks() {
        this.phonebooks = new ArrayList<>();

    }

    public void addPhonebook(Phonebook phonebook) {
        this.phonebooks.add(phonebook);
    }

    public Phonebook getPhonebook(String name) {
        for (Phonebook phonebook : phonebooks) {
            if (phonebook.getName().equalsIgnoreCase(name)) {
                return phonebook;
            }
        }
        throw new NoResultFoundException("Phonebook with name " + name + " not found");

    }
    public void displayAllPhonebooks(){
        if(phonebooks.isEmpty()){
            throw new NoResultFoundException("No phonebooks found");
        }
        for (Phonebook phonebook : phonebooks) {
            phonebook.viewContacts();
        }
    }
}
