package com.example.expensetracker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpenseAdapter extends BaseAdapter {

    Context context;
    ArrayList<Expense> expenseList;

    public ExpenseAdapter(Context context, ArrayList<Expense> expenseList) {
        this.context = context;
        this.expenseList = expenseList;
    }

    @Override
    public int getCount() {
        return expenseList.size();
    }

    @Override
    public Object getItem(int position) {
        return expenseList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.row_expense, parent, false);
        }

        TextView tvTitle = convertView.findViewById(R.id.tvExpenseTitle);
        TextView tvAmount = convertView.findViewById(R.id.tvExpenseAmount);
        TextView tvCategory = convertView.findViewById(R.id.tvExpenseCategory);

        Expense expense = expenseList.get(position);

        tvTitle.setText(expense.getTitle());
        tvAmount.setText("Rs. " + expense.getAmount());
        tvCategory.setText(expense.getCategory());

        return convertView;
    }
}
