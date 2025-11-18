package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Restaurants extends AppCompatActivity {

    Button stagioniMapButton, summerfieldsMapButton, kuriftuResortMapButton, limalimoLodgeMapButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurants);

        // Initialize buttons
        stagioniMapButton = findViewById(R.id.stagioni_map_button);
        summerfieldsMapButton = findViewById(R.id.summerfields_map_button);
        kuriftuResortMapButton = findViewById(R.id.kuriftu_resort_map_button);
        limalimoLodgeMapButton = findViewById(R.id.limalimo_lodge_map_button);

        // Set listeners
        stagioniMapButton.setOnClickListener(v -> openMap("Stagioni Restaurant", "Sheraton Addis, Taitu Street, Addis Ababa"));
        summerfieldsMapButton.setOnClickListener(v -> openMap("Summerfields Restaurant", "Sheraton Addis, Addis Ababa"));
        kuriftuResortMapButton.setOnClickListener(v -> openMap("Kuriftu Resort Restaurant", "Bishoftu, Ethiopia"));
        limalimoLodgeMapButton.setOnClickListener(v -> openMap("Limalimo Lodge Restaurant", "Simien Mountains, Ethiopia"));
    }

    private void openMap(String restaurantName, String location) {
        Uri locationUri = Uri.parse("geo:0,0?q=" + Uri.encode(location + " (" + restaurantName + ")"));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }
}
