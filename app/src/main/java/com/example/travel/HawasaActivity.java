package com.example.travel;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class HawasaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hawasa); // Ensure your XML is named activity_main.xml
    }

    public void openLakeHawassaMap(View view) {
        openMapLocation("Lake Hawassa, Ethiopia");
    }

    public void openAmoraGedelMap(View view) {
        openMapLocation("Amora Gedel Park, Hawassa, Ethiopia");
    }

    public void openWondoGenetMap(View view) {
        openMapLocation("Wondo Genet, Ethiopia");
    }

    public void openAbijattaShallaMap(View view) {
        openMapLocation("Abijatta-Shalla National Park, Ethiopia");
    }

    private void openMapLocation(String location) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + Uri.encode(location));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        }
    }
}
