package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class HararActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_harar); // Link to your XML layout
    }

    // Method to open Google Maps for Harar Jugol
    public void openHararJugolMap(View view) {
        Uri locationUri = Uri.parse("geo:0,0?q=Harar+Jugol+Old+Walled+City");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    // Method to open Google Maps for Hyena Feeding Spot
    public void openHyenaFeedingMap(View view) {
        Uri locationUri = Uri.parse("geo:0,0?q=Hyena+Feeding+Spot+Harar");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    // Method to open Google Maps for Arthur Rimbaud Cultural Centre
    public void openRimbaudCulturalCentreMap(View view) {
        Uri locationUri = Uri.parse("geo:0,0?q=Arthur+Rimbaud+Cultural+Centre+Harar");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    // Method to open Google Maps for Harar Market
    public void openHararMarketMap(View view) {
        Uri locationUri = Uri.parse("geo:0,0?q=Harar+Market");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, locationUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

}
