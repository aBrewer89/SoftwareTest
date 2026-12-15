package project;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class ContactTest {

	@Test
	public void testValidContactCreation() {
		Contact contact = new Contact("1234567890", "John", "Doe", "1238675309", "123 Main St");
		assertEquals("1234567890", contact.getContactId());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("1238675309", contact.getPhone());
		assertEquals("123 Main St", contact.getAddress());
	}
	
	@Test
	public void testInvalidContactId() {
		// Null ID
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact(null, "John", "Doe", "1238675309", "123 Main St");
		});
		// ID longer than 10 characters
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345678901", "John", "Doe", "1238675309", "123 Main St");
		});
	}
	
	@Test
	public void testInvalidFirstName() {
		// Null firstName
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", null, "Doe", "1238675309", "123 Main St");
		});
		// firstName longer than 10 characters
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "Johnathaniek", "Doe", "1238675309", "123 Main St");
		});
	}
	
	@Test
	public void testInvalidLastName() {
		// Null lastName
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", null, "1238675309", "123 Main St");
		});
		// lastName longer than 10 characters
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doesonville", "1238675309", "123 Main St");
		});
	}
	
	@Test
	public void testInvalidPhone() {
		// Null phone
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", null, "123 Main St");
		});
		// Fewer than 10 digits
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", "123456789", "123 Main St");
		});
		// More than 10 digits
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", "12386753091", "123 Main St");
		});
		// Non-digit characters
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", "123867530a", "123 Main St");
		});
	}
	
	@Test
	public void testInvalidAddress() {
		// Null address
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", "1238675209", null);
		});
		// Address longer than 30 characters
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("12345", "John", "Doe", "1238675309", "1234567890123456789012345678901");
		});
	}
	
	@Test
	public void testValidSetters() {
		Contact contact = new Contact("12345", "John", "Doe", "1238675309", "123 Main St");
		
		contact.setFirstName("Jane");
		assertEquals("Jane", contact.getFirstName());
		
		contact.setLastName("Smith");
		assertEquals("Smith", contact.getLastName());
		
		contact.setPhone("1234567890");
		assertEquals("1234567890", contact.getPhone());
		
		contact.setAddress("456 Elm St");
		assertEquals("456 Elm St", contact.getAddress());
	}

}
