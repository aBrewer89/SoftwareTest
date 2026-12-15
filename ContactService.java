package project;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
	private final Map<String, Contact> contacts = new HashMap<>();
	
	// Add a new contact if it does not exist
	public void addContact(Contact contact) {
		if (contact == null || contacts.containsKey(contact.getContactId())) {
			throw new IllegalArgumentException("Contact is null or ID already exists");
		}
		contacts.put(contact.getContactId(), contact);
	}
	
	// Delete a contact if it exists
	public void deleteContact(String contactId) {
		if (contactId == null || !contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID not found");
		}
		contacts.remove(contactId);
	}
	
	// Update a contact's first name
	public void updateFirstName(String contactId, String firstName) {
		getContact(contactId).setFirstName(firstName);
	}
	
	// Update a contact's last name
	public void updateLastName(String contactId, String lastName) {
		getContact(contactId).setLastName(lastName);
	}
	
	// Update a contact's phone number
	public void updatePhone(String contactId, String phone) {
		getContact(contactId).setPhone(phone);
	}
	
	// Update a contact's address
	public void updateAddress(String contactId, String address) {
		getContact(contactId).setAddress(address);
	}
	
	// Search for an existing contact to update or delete
	public Contact getContact(String contactId) {
		if (contactId == null || !contacts.containsKey(contactId)) {
			throw new IllegalArgumentException("Contact ID not found");
		}
		return contacts.get(contactId);
	}
}
