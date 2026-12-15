package project;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	private ContactService service;
	private Contact contact;
	
	@BeforeEach
	public void setUp() {
		service = new ContactService();
		contact = new Contact("12345", "John", "Doe", "1238675309", "123 Main St");
	}
	
	@Test
	public void testAddContactSuccess() {
		service.addContact(contact);
		Contact retrieved = service.getContact("12345");
		assertNotNull(retrieved);
		assertEquals("John", retrieved.getFirstName());
	}
	
	@Test
	public void testAddDuplicateContactFails() {
		service.addContact(contact);
		Contact duplicate = new Contact("12345", "John", "Doe", "1238675309", "123 Main St");
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(duplicate);
		});
	}
	
	@Test
	public void testAddNullContactFails() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.addContact(null);
		});
	}
	
	@Test
	public void testGetNullContactFails() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.getContact(null);
		});
	}
	
	@Test
	public void testDeleteContactSuccess() {
		service.addContact(contact);
		service.deleteContact("12345");
		assertThrows(IllegalArgumentException.class, () -> {
			service.getContact("12345");
		});
	}
	
	@Test
	public void testDeleteNullConactFails() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact(null);
		});
	}
	
	@Test
	public void testDeleteNonExistentContactFails() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.deleteContact("99999");
		});
	}
	
	@Test
	public void testUpdateContactFieldsSuccess() {
		service.addContact(contact);
		
		service.updateFirstName("12345", "Jane");
		assertEquals("Jane", service.getContact("12345").getFirstName());
		
		service.updateLastName("12345", "Smith");
		assertEquals("Smith", service.getContact("12345").getLastName());
		
		service.updatePhone("12345", "1234567890");
		assertEquals("1234567890", service.getContact("12345").getPhone());
		
		service.updateAddress("12345", "456 Elm St");
		assertEquals("456 Elm St", service.getContact("12345").getAddress());
	}
	
	@Test
	public void testUpdateNonExistentContactFails() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateFirstName("99999", "Jane");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateLastName("99999", "Smith");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			service.updatePhone("99999", "1234567890");
		});
		assertThrows(IllegalArgumentException.class, () -> {
			service.updateAddress("99999", "456 Elm St");
		});
	}
	
	@Test
	public void testUpdateWithInvalidDataFails () {
		service.addContact(contact);
		assertThrows(IllegalArgumentException.class, () -> {
			service.updatePhone("12345", "1123");
		});
	}
}
