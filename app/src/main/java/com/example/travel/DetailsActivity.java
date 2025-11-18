package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_airport_details);

        // Initialize the button
        Button openMapButton = findViewById(R.id.open_map_button);

        // Set up the click listener
        openMapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openBoleAirportMap(v);
            }
        });
    }

    public void openBoleAirportMap(View view) {
        // Specify the location of Bole International Airport using its coordinates
        Uri locationUri = Uri.parse("geo:0,0?q=Bole+International+Airport,Addis+Ababa,Ethiopia");

        // Create an Intent to open the location in Google Maps
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);

        // Ensure that Google Maps app is used to open the location
        mapIntent.setPackage("com.google.android.apps.maps");

        // Start the activity to open the map
        startActivity(mapIntent);
    }
}
