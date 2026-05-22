package com.example.numberbook; // Places this class inside the NumberBook application package.

public class Contact { // Defines the model class used for local display and Retrofit JSON.
    private int id; // Stores the database id when a contact comes from MySQL.
    private String name; // Stores the contact display name.
    private String phone; // Stores the contact phone number.
    private String source; // Stores the origin of the contact, such as mobile.
    private String created_at; // Stores the creation date returned by the backend.

    public Contact() { // Creates an empty constructor needed by Gson when reading JSON.
    } // Ends the empty constructor.

    public Contact(String name, String phone) { // Creates a simple constructor for contacts read from the phone.
        this.name = name; // Saves the provided contact name.
        this.phone = phone; // Saves the provided contact phone number.
        this.source = "mobile"; // Marks phone contacts as coming from the mobile device.
    } // Ends the simple constructor.

    public int getId() { // Opens the getter for the database id.
        return id; // Returns the contact id.
    } // Closes the getter for the database id.

    public void setId(int id) { // Opens the setter for the database id.
        this.id = id; // Updates the contact id.
    } // Closes the setter for the database id.

    public String getName() { // Opens the getter for the contact name.
        return name; // Returns the contact name.
    } // Closes the getter for the contact name.

    public void setName(String name) { // Opens the setter for the contact name.
        this.name = name; // Updates the contact name.
    } // Closes the setter for the contact name.

    public String getPhone() { // Opens the getter for the contact phone.
        return phone; // Returns the contact phone number.
    } // Closes the getter for the contact phone.

    public void setPhone(String phone) { // Opens the setter for the contact phone.
        this.phone = phone; // Updates the contact phone number.
    } // Closes the setter for the contact phone.

    public String getSource() { // Opens the getter for the contact source.
        return source; // Returns the contact source.
    } // Closes the getter for the contact source.

    public void setSource(String source) { // Opens the setter for the contact source.
        this.source = source; // Updates the contact source.
    } // Closes the setter for the contact source.

    public String getCreated_at() { // Opens the getter for the backend creation date.
        return created_at; // Returns the creation date string.
    } // Closes the getter for the backend creation date.

    public void setCreated_at(String created_at) { // Opens the setter for the backend creation date.
        this.created_at = created_at; // Updates the creation date string.
    } // Closes the setter for the backend creation date.
} // Ends the Contact model class.
