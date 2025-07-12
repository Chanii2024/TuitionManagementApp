package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ForgotPasswordActivity extends AppCompatActivity {

    Spinner spinnerReason;
    EditText etUsername, etDescription;
    Button btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Toolbar with back icon
        Toolbar toolbar = findViewById(R.id.toolbarForgot);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Password Help");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        spinnerReason = findViewById(R.id.spinnerReason);
        etUsername = findViewById(R.id.etUsernameForgot);
        etDescription = findViewById(R.id.etDescription);
        btnSend = findViewById(R.id.btnSendRequest);

        // Dropdown
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Can't remember the password", "Need to change the password"}
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerReason.setAdapter(adapter);

        btnSend.setOnClickListener(v -> sendEmail());
    }

    private void sendEmail() {
        String username = etUsername.getText().toString().trim();
        String reason = spinnerReason.getSelectedItem().toString();
        String description = etDescription.getText().toString().trim();

        if (TextUtils.isEmpty(username)) {
            Toast.makeText(this, "Please enter your username", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = "Username: " + username + "\n\nReason: " + reason + "\n\nDescription:\n" + description;

        Intent emailIntent = new Intent(Intent.ACTION_SEND);
        emailIntent.setType("message/rfc822");
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"ruu035@gmail.com"});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Password Help Request");
        emailIntent.putExtra(Intent.EXTRA_TEXT, message);

        try {
            startActivity(Intent.createChooser(emailIntent, "Send email using..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(this, "No email app found", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle back button in toolbar
        if (item.getItemId() == android.R.id.home) {
            finish(); // Go back to LoginActivity
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
