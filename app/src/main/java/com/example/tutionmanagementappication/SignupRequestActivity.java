package com.example.tutionmanagementappication;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class SignupRequestActivity extends AppCompatActivity {

    EditText etFullName, etUsername, etGrade, etContact;
    Spinner spinnerRole;
    Button btnSubmitRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_request);

        // Set up the back button with standard toolbar
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Sign-Up Request");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Link UI components
        etFullName = findViewById(R.id.etFullName);
        etUsername = findViewById(R.id.etUsername);
        etGrade = findViewById(R.id.etGrade);
        etContact = findViewById(R.id.etContact);
        spinnerRole = findViewById(R.id.spinnerRole);
        btnSubmitRequest = findViewById(R.id.btnSubmitRequest);

        // Populate Spinner with roles
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Student", "Teacher"}
        );
        spinnerRole.setAdapter(adapter);

        // Submit Button Logic
        btnSubmitRequest.setOnClickListener(v -> {
            String name = etFullName.getText().toString().trim();
            String username = etUsername.getText().toString().trim();
            String role = spinnerRole.getSelectedItem().toString();
            String grade = etGrade.getText().toString().trim();
            String contact = etContact.getText().toString().trim();

            if (name.isEmpty() || username.isEmpty() || contact.isEmpty()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save to Firebase
            DatabaseReference dbRef = FirebaseDatabase.getInstance()
                    .getReference("signupRequests")
                    .push();

            HashMap<String, String> data = new HashMap<>();
            data.put("name", name);
            data.put("username", username);
            data.put("role", role);
            data.put("grade", grade);
            data.put("contact", contact);

            dbRef.setValue(data)
                    .addOnSuccessListener(unused ->
                            Toast.makeText(this, "Request submitted", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }
}
