package PIA;

import Exceptions.NoResultFoundException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PhonebooksTest {
    @Test
    public void testAddPhonebook() {
        Phonebooks phonebooks = new Phonebooks();
        Phonebook phonebook = new Phonebook();
        phonebook.setName("Hunter");
        phonebooks.addPhonebook(phonebook);
        assertEquals("Hunter", phonebook.getName());
    }
    @Test
    public void testAddGetPhonebook() {
        Phonebooks phonebooks = new Phonebooks();
        Phonebook phonebook = new Phonebook();
        phonebook.setName("Hunter");
        phonebooks.addPhonebook(phonebook);
        phonebooks.getPhonebook("Hunter");
        assertEquals("Hunter", phonebook.getName());

    }
    @Test
    public void testGetPhonebooksToThrowNoResultFoundException() {
        Phonebooks phonebooks = new Phonebooks();
        assertThrows(NoResultFoundException.class, () -> phonebooks.getPhonebook("Hunter"));
    }

    @Test
    public void testToDisplayEmptyPhonebookAndThrowNoResultFoundException() {
        Phonebooks phonebooks = new Phonebooks();
        assertThrows(NoResultFoundException.class, () -> phonebooks.displayAllPhonebooks());
    }
}
