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

public class ManageMaterialsActivity extends AppCompatActivity {

    EditText editCategory, editDescription, editMaterialLink;
    Button btnUploadMaterial;
    DatabaseReference dbRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_materials);

        // ✅ Toolbar with back button (your rule)
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Manage Materials");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        editCategory = findViewById(R.id.editCategory);
        editDescription = findViewById(R.id.editDescription);
        editMaterialLink = findViewById(R.id.editMaterialLink);
        btnUploadMaterial = findViewById(R.id.btnUploadMaterial);

        dbRef = FirebaseDatabase.getInstance().getReference("CourseMaterials");

        btnUploadMaterial.setOnClickListener(view -> {
            String category = editCategory.getText().toString().trim();
            String description = editDescription.getText().toString().trim();
            String link = editMaterialLink.getText().toString().trim();

            if (TextUtils.isEmpty(category) || TextUtils.isEmpty(description) || TextUtils.isEmpty(link)) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String id = dbRef.push().getKey();
            HashMap<String, String> data = new HashMap<>();
            data.put("category", category);
            data.put("description", description);
            data.put("link", link);

            if (id != null) {
                dbRef.child(id).setValue(data)
                        .addOnSuccessListener(unused ->
                                Toast.makeText(this, "Material uploaded", Toast.LENGTH_SHORT).show())
                        .addOnFailureListener(e ->
                                Toast.makeText(this, "Upload failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }
}
