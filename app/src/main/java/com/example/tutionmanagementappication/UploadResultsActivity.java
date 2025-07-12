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

public class UploadResultsActivity extends AppCompatActivity {

    EditText editStudentId, editSubject, editMarks;
    Button btnSubmitResult;
    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_results);

        // ✅ Toolbar with back button (your rule)
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Upload Result");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        editStudentId = findViewById(R.id.editStudentId);
        editSubject = findViewById(R.id.editSubject);
        editMarks = findViewById(R.id.editMarks);
        btnSubmitResult = findViewById(R.id.btnSubmitResult);

        dbRef = FirebaseDatabase.getInstance().getReference("Results");

        btnSubmitResult.setOnClickListener(v -> {
            String studentId = editStudentId.getText().toString().trim().toLowerCase();
            String subject = editSubject.getText().toString().trim();
            String marks = editMarks.getText().toString().trim();

            if (TextUtils.isEmpty(studentId) || TextUtils.isEmpty(subject) || TextUtils.isEmpty(marks)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String id = dbRef.push().getKey();
            HashMap<String, String> resultData = new HashMap<>();
            resultData.put("studentId", studentId);
            resultData.put("subject", subject);
            resultData.put("marks", marks);

            if (id != null) {
                dbRef.child(id).setValue(resultData)
                        .addOnSuccessListener(unused ->
                                Toast.makeText(this, "Result uploaded", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e ->
                                Toast.makeText(this, "Upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }
}
