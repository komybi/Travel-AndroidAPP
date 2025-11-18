package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Hotels extends AppCompatActivity {

    // Define all the buttons and views here
    Button sheratonAddisMapButton, ethiopianSkylightMapButton, hiltonAddisMapButton;
    ImageView sheratonAddisImage, ethiopianSkylightImage, hiltonAddisImage;
    TextView sheratonAddisDescription, ethiopianSkylightDescription, hiltonAddisDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hotels);

        // Initialize all the buttons and views
        sheratonAddisMapButton = findViewById(R.id.sheraton_addis_map_button);
        ethiopianSkylightMapButton = findViewById(R.id.ethiopian_skylight_map_button);
        hiltonAddisMapButton = findViewById(R.id.hilton_addis_map_button);

        sheratonAddisImage = findViewById(R.id.sheraton_addis_image);
        ethiopianSkylightImage = findViewById(R.id.ethiopian_skylight_image);
        hiltonAddisImage = findViewById(R.id.hilton_addis_image);

        sheratonAddisDescription = findViewById(R.id.sheraton_addis_description);
        ethiopianSkylightDescription = findViewById(R.id.ethiopian_skylight_description);
        hiltonAddisDescription = findViewById(R.id.hilton_addis_description);

        // Set onClickListener for the map buttons
        sheratonAddisMapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMap("Sheraton Addis, Addis Ababa", "Taitu Street, Addis Ababa");
            }
        });

        ethiopianSkylightMapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMap("Ethiopian Skylight Hotel", "Near Bole International Airport, Addis Ababa");
            }
        });

        hiltonAddisMapButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openMap("Hilton Addis Ababa", "Menelik II Avenue, Addis Ababa");
            }
        });
    }

    // Method to open the map using the hotel name and location
    private void openMap(String hotelName, String location) {
        Uri locationUri = Uri.parse("geo:0,0?q=" + location + "(" + hotelName + ")");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Toast.makeText(this, "Google Maps not found!", Toast.LENGTH_SHORT).show();
        }
    }
}
