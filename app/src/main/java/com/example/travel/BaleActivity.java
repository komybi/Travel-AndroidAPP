
package com.example.travel;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BaleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bale); // Link to the new layout
    }

    // Methods to handle button clicks for each location's map
    public void openNechisarNationalParkMap(View view) {
        // Logic to open Nechisar National Park on Google Maps
        Toast.makeText(this, "Opening Nechisar National Park on Map", Toast.LENGTH_SHORT).show();
    }

    public void openLakeChamoMap(View view) {
        // Logic to open Lake Chamo on Google Maps
        Toast.makeText(this, "Opening Lake Chamo on Map", Toast.LENGTH_SHORT).show();
    }

    public void openDorzeVillageMap(View view) {
        // Logic to open Dorze Village on Google Maps
        Toast.makeText(this, "Opening Dorze Village on Map", Toast.LENGTH_SHORT).show();
    }

    public void openAbayaLakeMap(View view) {
        // Logic to open Abaya Lake on Google Maps
        Toast.makeText(this, "Opening Abaya Lake on Map", Toast.LENGTH_SHORT).show();
    }
}
