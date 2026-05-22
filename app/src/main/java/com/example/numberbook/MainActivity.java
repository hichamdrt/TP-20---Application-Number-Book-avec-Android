package com.example.numberbook; // Places MainActivity inside the NumberBook application package.

import android.Manifest; // Imports the READ_CONTACTS permission constant.
import android.content.pm.PackageManager; // Imports PackageManager to check whether permission is granted.
import android.database.Cursor; // Imports Cursor to read rows returned by ContentResolver.
import android.os.Bundle; // Imports Bundle for the activity saved state parameter.
import android.provider.ContactsContract; // Imports ContactsContract to access phone contacts.
import android.widget.Button; // Imports Button for the three action buttons.
import android.widget.EditText; // Imports EditText for the search keyword field.
import android.widget.Toast; // Imports Toast for small user messages.
import androidx.activity.result.ActivityResultLauncher; // Imports ActivityResultLauncher for runtime permission requests.
import androidx.activity.result.contract.ActivityResultContracts; // Imports ActivityResultContracts for the permission request contract.
import androidx.appcompat.app.AppCompatActivity; // Imports AppCompatActivity as the activity base class.
import androidx.core.content.ContextCompat; // Imports ContextCompat for permission checking.
import androidx.recyclerview.widget.LinearLayoutManager; // Imports LinearLayoutManager for a vertical RecyclerView list.
import androidx.recyclerview.widget.RecyclerView; // Imports RecyclerView for displaying contacts.
import java.util.ArrayList; // Imports ArrayList to create a mutable contact list.
import java.util.List; // Imports List to reference contact collections.
import retrofit2.Call; // Imports Call to represent Retrofit requests.
import retrofit2.Callback; // Imports Callback for asynchronous Retrofit responses.
import retrofit2.Response; // Imports Response to inspect Retrofit responses.

public class MainActivity extends AppCompatActivity { // Defines the main Android screen for the NumberBook app.
    private Button btnLoadContacts; // Stores the button that loads local contacts.
    private Button btnSyncContacts; // Stores the button that synchronizes contacts to the server.
    private Button btnSearch; // Stores the button that searches remote contacts.
    private EditText etKeyword; // Stores the text field used for the remote search keyword.
    private RecyclerView recyclerViewContacts; // Stores the RecyclerView that displays contacts.
    private ContactAdapter adapter; // Stores the adapter that connects contacts to RecyclerView rows.
    private List<Contact> contactList = new ArrayList<>(); // Stores contacts loaded from the phone or server.
    private ContactApi contactApi; // Stores the Retrofit API interface for the PHP backend.

    private final ActivityResultLauncher<String> requestPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> { // Registers the runtime permission result handler.
        if (isGranted) { // Checks whether the user accepted the contacts permission.
            loadContacts(); // Loads contacts when permission is granted.
        } else { // Handles the case where the user refuses the contacts permission.
            Toast.makeText(this, "Permission refusée", Toast.LENGTH_SHORT).show(); // Shows a message when permission is denied.
        } // Ends the permission result decision.
    }); // Ends the permission launcher registration.

    @Override // Marks this method as an Activity lifecycle override.
    protected void onCreate(Bundle savedInstanceState) { // Runs when Android creates the activity screen.
        super.onCreate(savedInstanceState); // Calls the parent activity setup first.
        setContentView(R.layout.activity_main); // Loads the XML layout for this screen.
        btnLoadContacts = findViewById(R.id.btnLoadContacts); // Finds the load contacts button from the layout.
        btnSyncContacts = findViewById(R.id.btnSyncContacts); // Finds the sync contacts button from the layout.
        btnSearch = findViewById(R.id.btnSearch); // Finds the search button from the layout.
        etKeyword = findViewById(R.id.etKeyword); // Finds the search text field from the layout.
        recyclerViewContacts = findViewById(R.id.recyclerViewContacts); // Finds the RecyclerView from the layout.
        recyclerViewContacts.setLayoutManager(new LinearLayoutManager(this)); // Configures RecyclerView as a vertical list.
        adapter = new ContactAdapter(contactList); // Creates the adapter using the current contact list.
        recyclerViewContacts.setAdapter(adapter); // Connects the adapter to the RecyclerView.
        contactApi = RetrofitClient.getClient().create(ContactApi.class); // Creates the Retrofit implementation of ContactApi.
        btnLoadContacts.setOnClickListener(view -> checkPermissionAndLoadContacts()); // Loads contacts after checking runtime permission.
        btnSyncContacts.setOnClickListener(view -> syncContactsToServer()); // Starts synchronization when the sync button is tapped.
        btnSearch.setOnClickListener(view -> searchContacts()); // Starts remote search when the search button is tapped.
    } // Ends the onCreate lifecycle method.

    private void checkPermissionAndLoadContacts() { // Opens the helper that checks READ_CONTACTS before loading contacts.
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED) { // Checks if READ_CONTACTS is already allowed.
            loadContacts(); // Loads contacts immediately when permission already exists.
        } else { // Handles the case where permission is not yet granted.
            requestPermissionLauncher.launch(Manifest.permission.READ_CONTACTS); // Shows the Android permission request dialog.
        } // Ends the permission check decision.
    } // Closes the permission helper method.

    private void loadContacts() { // Opens the method that reads local phone contacts.
        contactList.clear(); // Clears old contacts before loading a fresh list.
        Cursor cursor = getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME + " ASC"); // Queries phone contacts sorted by display name.
        if (cursor != null) { // Checks that Android returned a valid cursor.
            int nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME); // Finds the column index that contains the display name.
            int phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER); // Finds the column index that contains the phone number.
            while (cursor.moveToNext()) { // Moves through each contact row returned by Android.
                String name = cursor.getString(nameIndex); // Reads the contact name from the current row.
                String phone = cursor.getString(phoneIndex); // Reads the contact phone number from the current row.
                Contact contact = new Contact(name, phone); // Creates a Contact object for this row.
                contactList.add(contact); // Adds the new Contact object to the in-memory list.
            } // Ends the loop through cursor rows.
            cursor.close(); // Closes the cursor to free Android resources.
        } // Ends the cursor null check.
        adapter.updateData(contactList); // Refreshes the RecyclerView with the loaded contacts.
        Toast.makeText(this, contactList.size() + " contacts chargés", Toast.LENGTH_SHORT).show(); // Shows how many contacts were loaded.
    } // Closes the local contacts loading method.

    private void syncContactsToServer() { // Opens the method that sends loaded contacts to the PHP backend.
        for (Contact contact : contactList) { // Loops through every loaded contact.
            contactApi.insertContact(contact).enqueue(new Callback<ApiResponse>() { // Sends the contact asynchronously to the insert endpoint.
                @Override // Marks this method as a Retrofit callback override.
                public void onResponse(Call<ApiResponse> call, Response<ApiResponse> response) { // Runs when the server sends an HTTP response.
                } // Leaves successful responses quiet to keep the beginner interface simple.

                @Override // Marks this method as a Retrofit callback override.
                public void onFailure(Call<ApiResponse> call, Throwable throwable) { // Runs when the network request fails.
                    Toast.makeText(MainActivity.this, "Erreur réseau", Toast.LENGTH_SHORT).show(); // Shows a network error message.
                } // Closes the network failure callback.
            }); // Ends the asynchronous insert request.
        } // Ends the loop through contacts.
        Toast.makeText(this, "Synchronisation lancée", Toast.LENGTH_SHORT).show(); // Shows that synchronization requests have started.
    } // Closes the synchronization method.

    private void searchContacts() { // Opens the method that searches contacts on the server.
        String keyword = etKeyword.getText().toString().trim(); // Reads and trims the keyword typed by the user.
        if (keyword.isEmpty()) { // Checks whether the keyword is empty.
            Toast.makeText(this, "Saisir un nom ou un numéro", Toast.LENGTH_SHORT).show(); // Asks the user to type a search keyword.
            return; // Stops the method because there is nothing to search.
        } // Ends the empty keyword check.
        contactApi.searchContacts(keyword).enqueue(new Callback<List<Contact>>() { // Sends the remote search request asynchronously.
            @Override // Marks this method as a Retrofit callback override.
            public void onResponse(Call<List<Contact>> call, Response<List<Contact>> response) { // Runs when the server answers the search request.
                if (response.isSuccessful() && response.body() != null) { // Checks that the response is successful and contains a list.
                    contactList = response.body(); // Replaces the current list with the server search result.
                    adapter.updateData(contactList); // Displays the search result in the same RecyclerView.
                } // Ends the successful response check.
            } // Closes the search response callback.

            @Override // Marks this method as a Retrofit callback override.
            public void onFailure(Call<List<Contact>> call, Throwable throwable) { // Runs when the search request fails.
                Toast.makeText(MainActivity.this, "Erreur lors de la recherche", Toast.LENGTH_SHORT).show(); // Shows a search error message.
            } // Closes the search failure callback.
        }); // Ends the asynchronous search request.
    } // Closes the remote search method.
} // Ends the MainActivity class.
