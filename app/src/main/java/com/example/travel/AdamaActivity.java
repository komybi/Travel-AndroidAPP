package com.example.travel;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class AdamaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adama); // Link to your Adama layout
    }

    public void openLakeZiwayMap(View view) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=Lake Ziway, Ethiopia");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    public void openBishoftuMap(View view) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=Bishoftu Lakes, Ethiopia");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    public void openSodoreMap(View view) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=Sodore Hot Springs, Ethiopia");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }

    public void openLakeKokaMap(View view) {
        Uri gmmIntentUri = Uri.parse("geo:0,0?q=Lake Koka, Ethiopia");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }
}
