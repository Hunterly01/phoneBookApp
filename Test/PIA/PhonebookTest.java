package PIA;

import Exceptions.EmptyContactException;
import Exceptions.NoResultFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PhonebookTest {
    @Test
    public void testAddContact() {
        Phonebook phonebook = new Phonebook();
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        phonebook.addContact(contact);
        assertEquals(phonebook.getContacts().size(), 1);
    }


    @Test
    public void testViewContacts() {
        Phonebook phonebook = new Phonebook();
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        phonebook.addContact(contact);
        phonebook.viewContacts();
        assertEquals(phonebook.getContacts().size(), 1);
    }

    @Test
    public void testToViewEmptyContactsThrowsEmptyContactsException() {
        Phonebook phonebook = new Phonebook();
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        assertThrows(EmptyContactException.class,() -> phonebook.viewContacts());
    }
    @Test
    public void testSearchContacts() {
        Phonebook phonebook = new Phonebook();
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        phonebook.addContact(contact);
        assertThrows(NoResultFoundException.class, () -> phonebook.searchContact("money"));
    }

    @Test
    public void testDeleteContact() {
        Phonebook phonebook = new Phonebook();
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        phonebook.addContact(contact);
        phonebook.deleteContact("Hunter lee");
        assertTrue(phonebook.getContacts().isEmpty());
    }

    @Test
    public void testSearchDeleteContactsThrowsNoResultFoundException() {
        Phonebook phonebook = new Phonebook();
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        assertThrows(NoResultFoundException.class, () -> phonebook.deleteContact("money"));

    }
}
