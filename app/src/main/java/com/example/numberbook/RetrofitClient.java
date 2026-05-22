package com.example.numberbook; // Places this Retrofit helper inside the NumberBook application package.

import retrofit2.Retrofit; // Imports Retrofit for creating HTTP API clients.
import retrofit2.converter.gson.GsonConverterFactory; // Imports Gson converter for JSON serialization and parsing.

public class RetrofitClient { // Defines a small singleton helper for Retrofit.
    private static final String BASE_URL = "http://10.0.2.2/numberbook-api/api/"; // Uses 10.0.2.2 so the Android emulator can reach the backend running on this computer.
    private static Retrofit retrofit; // Stores the single Retrofit instance shared by the app.

    public static Retrofit getClient() { // Opens the method that returns the shared Retrofit client.
        if (retrofit == null) { // Checks whether the client has not been created yet.
            retrofit = new Retrofit.Builder() // Starts building a new Retrofit instance.
                    .baseUrl(BASE_URL) // Sets the base URL where the PHP API files are available.
                    .addConverterFactory(GsonConverterFactory.create()) // Adds Gson so Retrofit can convert JSON to Java objects.
                    .build(); // Builds the final Retrofit object.
        } // Ends the check for an existing Retrofit instance.
        return retrofit; // Returns the existing or newly created Retrofit instance.
    } // Closes the method that returns the Retrofit client.
} // Ends the RetrofitClient helper class.
