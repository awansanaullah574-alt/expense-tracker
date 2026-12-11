package com.example.expensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

public class DrawerActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_drawer);

        drawerLayout = findViewById(R.id.drawerLayout);

        Button btnOpenDrawer = findViewById(R.id.btnOpenDrawer);
        Button btnHome = findViewById(R.id.btnHome);
        Button btnExpenses = findViewById(R.id.btnExpenses);
        Button btnReports = findViewById(R.id.btnReports);
        Button btnProfile = findViewById(R.id.btnProfile);

        btnOpenDrawer.setOnClickListener(v ->
                drawerLayout.openDrawer(android.view.Gravity.START));

        btnHome.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
            Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show();
        });

        btnExpenses.setOnClickListener(v -> {
            startActivity(new Intent(this, ExpenseListActivity.class));
            drawerLayout.closeDrawers();
        });

        btnReports.setOnClickListener(v -> {
            startActivity(new Intent(this, TabsActivity.class));
            drawerLayout.closeDrawers();
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            drawerLayout.closeDrawers();
        });
    }
}