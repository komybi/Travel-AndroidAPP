package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MekeleActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mekele); // Ensure this matches your XML file name
    }

    public void openMartyrsMemorialMap(View view) {
        // Coordinates for Martyrs' Memorial Monument
        Uri location = Uri.parse("geo:0,0?q=Martyrs' Memorial Monument, Mekele");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    public void openYohannesPalaceMap(View view) {
        // Coordinates for Emperor Yohannes IV Palace Museum
        Uri location = Uri.parse("geo:0,0?q=Emperor Yohannes IV Palace Museum, Mekele");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

}
