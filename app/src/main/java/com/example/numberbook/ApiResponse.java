package com.example.numberbook; // Places this response model inside the NumberBook application package.

public class ApiResponse { // Defines the model used to read success messages from the PHP API.
    private boolean success; // Stores whether the API operation succeeded.
    private String message; // Stores the API message returned by the server.

    public boolean isSuccess() { // Opens the getter for the success flag.
        return success; // Returns true when the server says the operation succeeded.
    } // Closes the getter for the success flag.

    public String getMessage() { // Opens the getter for the server message.
        return message; // Returns the human-readable server message.
    } // Closes the getter for the server message.
} // Ends the ApiResponse model class.
