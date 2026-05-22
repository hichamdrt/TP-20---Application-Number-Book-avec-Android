package com.example.numberbook; // Places this Retrofit interface inside the NumberBook application package.

import java.util.List; // Imports List so Retrofit can return multiple contacts.
import retrofit2.Call; // Imports Call to represent an asynchronous or synchronous HTTP request.
import retrofit2.http.Body; // Imports Body to send a Contact object as JSON.
import retrofit2.http.GET; // Imports GET for read endpoints.
import retrofit2.http.POST; // Imports POST for insert endpoints.
import retrofit2.http.Query; // Imports Query to send search parameters in the URL.

public interface ContactApi { // Defines all remote PHP API calls used by the app.
    @POST("insertContact.php") // Sends one contact to the insert PHP endpoint with POST.
    Call<ApiResponse> insertContact(@Body Contact contact); // Declares the API method that inserts a contact.

    @GET("getAllContacts.php") // Calls the endpoint that returns every stored contact.
    Call<List<Contact>> getAllContacts(); // Declares the API method that retrieves all contacts.

    @GET("searchContact.php") // Calls the endpoint that searches by name or phone.
    Call<List<Contact>> searchContacts(@Query("keyword") String keyword); // Declares the API method that sends the search keyword.
} // Ends the Retrofit API interface.
