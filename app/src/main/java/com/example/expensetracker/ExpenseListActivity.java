package com.example.expensetracker;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ExpenseListActivity extends AppCompatActivity {

    ListView listViewExpenses;
    ArrayList<Expense> expenseList;
    ExpenseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense);

        listViewExpenses = findViewById(R.id.listViewExpenses);

        expenseList = new ArrayList<>();

        expenseList.add(new Expense("Food", "500", "Daily Expense"));
        expenseList.add(new Expense("Transport", "300", "Travel"));
        expenseList.add(new Expense("Shopping", "1500", "Personal"));
        expenseList.add(new Expense("Bills", "2000", "Utilities"));
        expenseList.add(new Expense("Education", "1000", "Study"));

        adapter = new ExpenseAdapter(this, expenseList);
        listViewExpenses.setAdapter(adapter);
        listViewExpenses.setOnItemClickListener((parent, view, position, id) -> {

            android.widget.PopupMenu popup = new android.widget.PopupMenu(
                    ExpenseListActivity.this, view);

            popup.getMenu().add("Edit");
            popup.getMenu().add("Delete");

            popup.setOnMenuItemClickListener(item -> {

                if (item.getTitle().equals("Edit")) {
                    android.widget.Toast.makeText(this,
                            "Edit Expense", android.widget.Toast.LENGTH_SHORT).show();
                    return true;
                }

                if (item.getTitle().equals("Delete")) {
                    expenseList.remove(position);
                    adapter.notifyDataSetChanged();

                    android.widget.Toast.makeText(this,
                            "Expense Deleted", android.widget.Toast.LENGTH_SHORT).show();
                    return true;
                }

                return false;
            });

            popup.show();
        });
        registerForContextMenu(listViewExpenses);
    }
    @Override
    public void onCreateContextMenu(android.view.ContextMenu menu,
                                    android.view.View v,
                                    android.view.ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Expense Options");
        menu.add(0, 1, 0, "Edit");
        menu.add(0, 2, 1, "Delete");
    }
    @Override
    public boolean onContextItemSelected(android.view.MenuItem item) {

        android.widget.AdapterView.AdapterContextMenuInfo info =
                (android.widget.AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        int position = info.position;

        if (item.getItemId() == 1) {
            android.widget.Toast.makeText(this,
                    "Edit: " + expenseList.get(position).getTitle(),
                    android.widget.Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == 2) {
            expenseList.remove(position);
            adapter.notifyDataSetChanged();

            android.widget.Toast.makeText(this,
                    "Expense Deleted",
                    android.widget.Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}
