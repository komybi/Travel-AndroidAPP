package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class DiredawaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diredawa); // Link to the correct layout
    }

    // Opens Kafira Market
    public void openKafiraMarketMap(View view) {
        openMap("Kafira Market, Dire Dawa, Ethiopia");
    }

    // Opens Ethio-Djibouti Railway Station
    public void openRailwayStationMap(View view) {
        openMap("Ethio-Djibouti Railway Station, Dire Dawa, Ethiopia");
    }

    // Opens Dire Dawa Museum
    public void openDireDawaMuseumMap(View view) {
        openMap("Dire Dawa Museum, Ethiopia");
    }

    // Opens Old Town (Kezira Area)
    public void openOldTownMap(View view) {
        openMap("Kezira, Dire Dawa, Ethiopia");
    }

    // Opens Sheikh Hussein Shrine
    public void openSheikhHusseinShrineMap(View view) {
        openMap("Sheikh Hussein Shrine, Ethiopia");
    }

    // Opens Awash National Park
    public void openAwashParkMap(View view) {
        openMap("Awash National Park, Ethiopia");
    }

    // Helper function to open map for a given location name
    private void openMap(String locationName) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(locationName));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        }
    }
}
