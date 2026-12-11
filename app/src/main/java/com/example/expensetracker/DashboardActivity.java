package com.example.expensetracker;

import android.app.Activity;
import android.widget.TextView;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

public class DashboardActivity extends AppCompatActivity {

    TextView tvProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        getWindow().setStatusBarColor(
                android.graphics.Color.parseColor("#1565C0")
        );
        getWindow().setStatusBarColor(
                android.graphics.Color.parseColor("#1565C0")
        );
        getWindow().setStatusBarColor(
                android.graphics.Color.parseColor("#1565C0")
        );

        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        TextView tvReports = findViewById(R.id.tvReports);
        android.widget.Button btnNavigationDrawer =
                findViewById(R.id.btnNavigationDrawer);

        btnNavigationDrawer.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    DrawerActivity.class
            );
            startActivity(intent);
        });

        tvReports.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    TabsActivity.class
            );
            startActivity(intent);
        });

        TextView tvExpenses = findViewById(R.id.tvExpenses);

        tvExpenses.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ExpenseListActivity.class
            );
            startActivity(intent);
        });

        tvProfile = findViewById(R.id.tvProfile);

        tvProfile.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            );
            startActivity(intent);
        });
    }
    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuHome) {
            return true;
        }

        if (id == R.id.menuProfile) {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            startActivity(intent);
            return true;
        }

        if (id == R.id.menuLogout) {
            Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}