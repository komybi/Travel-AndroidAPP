package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class addis extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addis);
    }

    private void openMapLocation(String location) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        }
    }

    public void openEntotoMap(View view) {
        openMapLocation("Entoto Hills, Addis Ababa");
    }

    public void openMenageshaMap(View view) {
        openMapLocation("Menagesha Suba Forest, Addis Ababa");
    }

    public void openDebreLibanosMap(View view) {
        openMapLocation("Debre Libanos Monastery, Ethiopia");
    }

    public void openZuquallaMap(View view) {
        openMapLocation("Mount Zuqualla, Ethiopia");
    }

    public void openAdadiMariamMap(View view) {
        openMapLocation("Adadi Mariam Rock-Hewn Church, Ethiopia");
    }

    public void openTiyaMap(View view) {
        openMapLocation("Tiya Stelae Field, Ethiopia");
    }

    public void openWenchiMap(View view) {
        openMapLocation("Wenchi Crater Lake, Ethiopia");
    }

    public void openBishoftuMap(View view) {
        openMapLocation("Bishoftu, Ethiopia");
    }
}
