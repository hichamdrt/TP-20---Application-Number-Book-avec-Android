package com.example.numberbook; // Places this adapter inside the NumberBook application package.

import android.view.LayoutInflater; // Imports LayoutInflater to create row views from Android layouts.
import android.view.View; // Imports View because RecyclerView rows are Android views.
import android.view.ViewGroup; // Imports ViewGroup because rows are attached to a parent list.
import android.widget.TextView; // Imports TextView to display contact name and phone.
import androidx.annotation.NonNull; // Imports NonNull for clearer RecyclerView method contracts.
import androidx.recyclerview.widget.RecyclerView; // Imports RecyclerView to create an adapter and view holder.
import java.util.List; // Imports List to store the contacts shown in the list.

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> { // Defines the adapter that connects contacts to RecyclerView rows.
    private List<Contact> contacts; // Stores the current contacts displayed by the adapter.

    public ContactAdapter(List<Contact> contacts) { // Opens the adapter constructor.
        this.contacts = contacts; // Saves the provided contacts list for display.
    } // Closes the adapter constructor.

    @NonNull // Tells Android this method never returns a null view holder.
    @Override // Marks this method as an implementation of RecyclerView.Adapter.
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) { // Creates a new row view holder when RecyclerView needs one.
        View view = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false); // Inflates Android's built-in two-line row layout.
        return new ContactViewHolder(view); // Wraps the row view in a view holder.
    } // Closes the row creation method.

    @Override // Marks this method as an implementation of RecyclerView.Adapter.
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) { // Fills one visible row with contact data.
        Contact contact = contacts.get(position); // Gets the contact for the current row position.
        holder.text1.setText(contact.getName()); // Displays the contact name on the first line.
        holder.text2.setText(contact.getPhone()); // Displays the contact phone number on the second line.
    } // Closes the row binding method.

    @Override // Marks this method as an implementation of RecyclerView.Adapter.
    public int getItemCount() { // Returns the number of rows RecyclerView should display.
        return contacts.size(); // Returns the number of contacts in the list.
    } // Closes the item count method.

    public void updateData(List<Contact> newContacts) { // Opens a helper method that replaces the current list data.
        contacts = newContacts; // Replaces the adapter data with the new list.
        notifyDataSetChanged(); // Refreshes the entire RecyclerView for beginner-friendly simplicity.
    } // Closes the helper method that updates the list.

    static class ContactViewHolder extends RecyclerView.ViewHolder { // Defines a view holder that remembers row TextViews.
        TextView text1; // Stores the first line TextView for the contact name.
        TextView text2; // Stores the second line TextView for the contact phone number.

        ContactViewHolder(@NonNull View itemView) { // Opens the view holder constructor.
            super(itemView); // Passes the row view to the RecyclerView parent class.
            text1 = itemView.findViewById(android.R.id.text1); // Finds the first built-in TextView in simple_list_item_2.
            text2 = itemView.findViewById(android.R.id.text2); // Finds the second built-in TextView in simple_list_item_2.
        } // Closes the view holder constructor.
    } // Ends the ContactViewHolder class.
} // Ends the ContactAdapter class.
