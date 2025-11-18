package com.example.travel;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class GondarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gondar); // Link to the new layout
    }

    // Method for Fasil Ghebbi (Royal Enclosure) map button click
    public void openFasilGhebbiMap(View view) {
        // Example: Implement map opening for Fasil Ghebbi
        Toast.makeText(this, "Opening map for Fasil Ghebbi (Royal Enclosure)", Toast.LENGTH_SHORT).show();
        // Here, you would include the code to launch a map intent with the location for Fasil Ghebbi
    }

    // Method for Debre Berhan Selassie Church map button click
    public void openDebreBerhanSelassieMap(View view) {
        // Example: Implement map opening for Debre Berhan Selassie Church
        Toast.makeText(this, "Opening map for Debre Berhan Selassie Church", Toast.LENGTH_SHORT).show();
        // Similar map logic for this attraction
    }

    // Method for Fasilides Bath map button click
    public void openFasilidesBathMap(View view) {
        // Example: Implement map opening for Fasilides Bath
        Toast.makeText(this, "Opening map for Fasilides Bath", Toast.LENGTH_SHORT).show();
        // Map logic for Fasilides Bath
    }

    // Method for Qusquam Monastery map button click
    public void openQusquamMonasteryMap(View view) {
        // Example: Implement map opening for Qusquam Monastery
        Toast.makeText(this, "Opening map for Qusquam Monastery", Toast.LENGTH_SHORT).show();
        // Map logic for Qusquam Monastery
    }

    // Method for Lalibela Rock-Hewn Churches map button click
    public void openLalibelaChurchesMap(View view) {
        // Example: Implement map opening for Lalibela Rock-Hewn Churches
        Toast.makeText(this, "Opening map for Lalibela Rock-Hewn Churches", Toast.LENGTH_SHORT).show();
        // Map logic for Lalibela Rock-Hewn Churches
    }

    // Method for Empress Mentewab's Palace map button click
    public void openMentewabsPalaceMap(View view) {
        // Example: Implement map opening for Empress Mentewab's Palace
        Toast.makeText(this, "Opening map for Empress Mentewab's Palace", Toast.LENGTH_SHORT).show();
        // Map logic for Empress Mentewab's Palace
    }

    // Method for Tsadkane Mariam Church map button click
    public void openTsadkaneMariamMap(View view) {
        // Example: Implement map opening for Tsadkane Mariam Church
        Toast.makeText(this, "Opening map for Tsadkane Mariam Church", Toast.LENGTH_SHORT).show();
        // Map logic for Tsadkane Mariam Church
    }
}
