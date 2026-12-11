package com.example.expensetracker;

import android.os.Bundle;
import android.widget.TabHost;

import androidx.appcompat.app.AppCompatActivity;

public class TabsActivity extends AppCompatActivity {

    TabHost tabHost;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab);

        tabHost = findViewById(android.R.id.tabhost);
        tabHost.setup();

        TabHost.TabSpec spec;

        spec = tabHost.newTabSpec("Income");
        spec.setIndicator("Income");
        spec.setContent(R.id.tabIncome);
        tabHost.addTab(spec);

        spec = tabHost.newTabSpec("Expenses");
        spec.setIndicator("Expenses");
        spec.setContent(R.id.tabExpenses);
        tabHost.addTab(spec);

        spec = tabHost.newTabSpec("Reports");
        spec.setIndicator("Reports");
        spec.setContent(R.id.tabReports);
        tabHost.addTab(spec);
    }
}