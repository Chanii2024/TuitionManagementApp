package com.example.tutionmanagementappication;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class UploadAssignmentsActivity extends AppCompatActivity {

    EditText editTitle, editLink;
    Button btnUpload;
    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_assignments);

        // ✅ Back button with toolbar
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Upload Assignment");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        editTitle = findViewById(R.id.editTitle);
        editLink = findViewById(R.id.editLink);
        btnUpload = findViewById(R.id.btnUpload);

        dbRef = FirebaseDatabase.getInstance().getReference("Assignments");

        btnUpload.setOnClickListener(view -> {
            String title = editTitle.getText().toString().trim();
            String link = editLink.getText().toString().trim();

            if (TextUtils.isEmpty(title) || TextUtils.isEmpty(link)) {
                Toast.makeText(this, "Please enter both title and link", Toast.LENGTH_SHORT).show();
                return;
            }

            String id = dbRef.push().getKey();
            HashMap<String, String> data = new HashMap<>();
            data.put("title", title);
            data.put("link", link);

            if (id != null) {
                dbRef.child(id).setValue(data)
                        .addOnSuccessListener(unused ->
                                Toast.makeText(this, "Assignment uploaded", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e ->
                                Toast.makeText(this, "Upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }
}
