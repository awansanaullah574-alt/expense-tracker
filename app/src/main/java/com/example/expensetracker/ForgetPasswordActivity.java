package com.example.expensetracker;
import android.content.Intent;
import android.app.Activity;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ForgetPasswordActivity extends Activity {

    EditText etRecoveryEmail;
    Button btnRecover;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);

        etRecoveryEmail = findViewById(R.id.etRecoveryEmail);
        btnRecover = findViewById(R.id.btnRecover);

        btnRecover.setOnClickListener(v -> {

            String email = etRecoveryEmail.getText().toString().trim();

            if (email.isEmpty()) {
                etRecoveryEmail.setError("Enter your email");

            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etRecoveryEmail.setError("Enter valid email");

            } else {
                Toast.makeText(this,
                        "Recovery email accepted",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        ForgetPasswordActivity.this,
                        ResetPasswordActivity.class
                );
                startActivity(intent);
            }
        });
    }
}