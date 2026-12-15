package project;

public class Contact {
	private final String contactId;
	private String firstName;
	private String lastName;
	private String phone;
	private String address;
	
	// Create a contact if it is valid
	public Contact(String contactId, String firstName, String lastName, String phone, String address) {
		if (contactId == null || contactId.length() > 10) {
			throw new IllegalArgumentException("Invalid Contact ID");
		}
		this.contactId = contactId;
		setFirstName(firstName);
		setLastName(lastName);
		setPhone(phone);
		setAddress(address);
	}
	
	// Retrieve a Contact ID
	public String getContactId() {
		return contactId;
	}
	
	// Retrieve the first name of the contact
	public String getFirstName() {
		return firstName;
	}
	
	// Set the first name of the contact if it is valid
	public void setFirstName(String firstName) {
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First Name");
		}
		this.firstName = firstName;
	}
	
	// Retrieve the last name of the contact
	public String getLastName() {
		return lastName;
	}
	
	// Set the last name of the contact if it is valid
	public void setLastName(String lastName) {
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		this.lastName = lastName;
	}
	
	// Retrieve the phone number of the contact
	public String getPhone() {
		return phone;
	}
	
	// Set the phone number of the contact if it is valid
	public void setPhone(String phone) {
		if (phone == null || !phone.matches("\\d{10}")) {
			throw new IllegalArgumentException("Invalid Phone Number");
		}
		this.phone = phone;
	}
	
	// Retrieve the address of the contact
	public String getAddress() {
		return address;
	}
	
	// Set the address of the contact if it valid
	public void setAddress(String address) {
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address");
		}
		this.address = address;
	}
}
