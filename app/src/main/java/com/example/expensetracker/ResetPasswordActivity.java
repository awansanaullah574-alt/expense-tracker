package com.example.expensetracker;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ResetPasswordActivity extends Activity {

    EditText etNewPassword, etConfirmNewPassword;
    Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(v -> {

            String password = etNewPassword.getText().toString();
            String confirm = etConfirmNewPassword.getText().toString();

            if (password.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (password.length() < 6) {
                etNewPassword.setError("Minimum 6 characters");

            } else if (!password.equals(confirm)) {
                etConfirmNewPassword.setError("Passwords do not match");

            } else {
                Toast.makeText(this, "Password Reset Successful!",
                        Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}