package com.example.booknest;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    Button btnSignInTab, btnRegisterTab, btnSignIn, btnCreateAccount;
    LinearLayout layoutSignIn, layoutRegister;
    TextView tvGoToRegister, tvGoToSignIn;

    EditText etEmail, etPassword;
    EditText etFullName, etRegEmail, etRegPassword, etConfirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnSignInTab = findViewById(R.id.btnSignInTab);
        btnRegisterTab = findViewById(R.id.btnRegisterTab);
        btnSignIn = findViewById(R.id.btnSignIn);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        layoutSignIn = findViewById(R.id.layoutSignIn);
        layoutRegister = findViewById(R.id.layoutRegister);

        tvGoToRegister = findViewById(R.id.tvGoToRegister);
        tvGoToSignIn = findViewById(R.id.tvGoToSignIn);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        etFullName = findViewById(R.id.etFullName);
        etRegEmail = findViewById(R.id.etRegEmail);
        etRegPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        showSignIn();

        btnSignInTab.setOnClickListener(v -> showSignIn());
        btnRegisterTab.setOnClickListener(v -> showRegister());
        tvGoToRegister.setOnClickListener(v -> showRegister());
        tvGoToSignIn.setOnClickListener(v -> showSignIn());

        // Sign In validation
        btnSignIn.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty()) {
                etEmail.setError("Enter your email");
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email");
            } else if (password.isEmpty()) {
                etPassword.setError("Enter your password");
            } else {
                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        // Registration validation
        btnCreateAccount.setOnClickListener(v -> {

            String name = etFullName.getText().toString().trim();
            String email = etRegEmail.getText().toString().trim();
            String password = etRegPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (name.isEmpty()) {
                etFullName.setError("Enter your full name");
            } else if (email.isEmpty()) {
                etRegEmail.setError("Enter your email");
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etRegEmail.setError("Enter a valid email");
            } else if (password.isEmpty()) {
                etRegPassword.setError("Enter your password");
            } else if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("Confirm your password");
            } else if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
            } else {
                Toast.makeText(this, "Registration details are valid!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSignIn() {
        layoutSignIn.setVisibility(View.VISIBLE);
        layoutRegister.setVisibility(View.GONE);
    }

    private void showRegister() {
        layoutSignIn.setVisibility(View.GONE);
        layoutRegister.setVisibility(View.VISIBLE);
    }
}