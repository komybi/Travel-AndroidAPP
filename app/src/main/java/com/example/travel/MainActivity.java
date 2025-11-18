package com.example.travel;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    // Define the ImageView variables for the cities
    private ImageView imgAddis, imgHawasa, imgAdama, imgDiredawa, imgBale, imgHarar, imgMekele, imgGondar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Link the XML layout

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Setup DrawerLayout
        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        // Setup ActionBar toggle to open/close drawer
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Initialize ImageViews for cities
        imgAddis = findViewById(R.id.img_addis);
        imgHawasa = findViewById(R.id.img_hawasa);
        imgAdama = findViewById(R.id.img_adama);
        imgDiredawa = findViewById(R.id.img_diredawa);
        imgBale = findViewById(R.id.img_bale);
        imgHarar = findViewById(R.id.img_harar);
        imgMekele = findViewById(R.id.img_mekele);
        imgGondar = findViewById(R.id.img_gondar);

        // Set onClickListeners for each image to navigate to the respective activity
        imgAddis.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, addis.class);
            startActivity(intent);
        });

        imgHawasa.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HawasaActivity.class);
            startActivity(intent);
        });

        imgAdama.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AdamaActivity.class);
            startActivity(intent);
        });

        imgDiredawa.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DiredawaActivity.class);
            startActivity(intent);
        });

        imgBale.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, BaleActivity.class);
            startActivity(intent);
        });

        imgHarar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HararActivity.class);
            startActivity(intent);
        });

        imgMekele.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MekeleActivity.class);
            startActivity(intent);
        });

        imgGondar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GondarActivity.class);
            startActivity(intent);
        });
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        // Navigate to Luxury Hotels Activity
        if (id == R.id.nav_hotels) {
            Intent hotelIntent = new Intent(MainActivity.this, Hotels.class);
            startActivity(hotelIntent);
            showToast("🏨 Hotels selected");

            // Navigate to Top Restaurants Activity
        } else if (id == R.id.nav_restaurants) {
            Intent restaurantIntent = new Intent(MainActivity.this, Restaurants.class);
            startActivity(restaurantIntent);
            showToast("🍽️ Restaurants selected");

            // Navigate to Details Activity when "Airport" is clicked
        } else if (id == R.id.nav_airport) {
            Intent airportIntent = new Intent(MainActivity.this, DetailsActivity.class);
            startActivity(airportIntent);
            showToast("✈️ Airport selected");

        } else {
            return false;
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }



    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
