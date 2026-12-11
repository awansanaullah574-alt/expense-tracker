package com.example.expensetracker;

public class Expense {

    private String title;
    private String amount;
    private String category;

    public Expense(String title, String amount, String category) {
        this.title = title;
        this.amount = amount;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }
}
