package PIA;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContactTest {
    @Test
    public void testToGetName() {
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        assertEquals("Hunter lee", contact.getName());
    }
    @Test
    public void testToGetNumber() {
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        assertEquals("09031121718", contact.getNumber());
    }

    @Test
    public void testToGetEmail() {
        Contact contact = new Contact("Hunter lee", "09031121718","hunter@gmail.com");
        assertEquals("hunter@gmail.com", contact.getEmail());
    }




}
