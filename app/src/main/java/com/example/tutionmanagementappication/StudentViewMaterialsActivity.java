package com.example.tutionmanagementappication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class StudentViewMaterialsActivity extends AppCompatActivity {

    ListView listView;
    EditText searchInput;

    ArrayList<String> materialTitles;
    ArrayList<String> materialDescs;
    ArrayList<String> fileUrls;

    MaterialAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_view_materials);

        // 🟣 Toolbar Setup
        Toolbar toolbar = findViewById(R.id.toolbarStudentMaterials);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Course Materials");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        listView = findViewById(R.id.materialListView);
        searchInput = findViewById(R.id.searchInput);

        materialTitles = new ArrayList<>();
        materialDescs = new ArrayList<>();
        fileUrls = new ArrayList<>();

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("CourseMaterials");

        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                materialTitles.clear();
                materialDescs.clear();
                fileUrls.clear();

                if (!snapshot.exists()) {
                    materialTitles.add("No materials");
                    materialDescs.add("No description");
                    fileUrls.add("");
                } else {
                    for (DataSnapshot snap : snapshot.getChildren()) {
                        String title = snap.child("category").getValue(String.class);
                        String desc = snap.child("description").getValue(String.class);
                        String link = snap.child("link").getValue(String.class);

                        materialTitles.add(title != null ? title : "Untitled");
                        materialDescs.add(desc != null ? desc : "No description");
                        fileUrls.add(link != null ? link : "");
                    }
                }

                adapter = new MaterialAdapter(StudentViewMaterialsActivity.this, materialTitles, materialDescs);
                listView.setAdapter(adapter);

                listView.setOnItemClickListener((parent, view, position, id) -> {
                    String url = fileUrls.get(position);
                    if (url != null && !url.isEmpty()) {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                    } else {
                        Toast.makeText(StudentViewMaterialsActivity.this, "No file URL found", Toast.LENGTH_SHORT).show();
                    }
                });
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(StudentViewMaterialsActivity.this, "Failed to load materials", Toast.LENGTH_SHORT).show();
            }
        });

        // 🔍 Search Filter Logic
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                ArrayList<String> filteredTitles = new ArrayList<>();
                ArrayList<String> filteredDescs = new ArrayList<>();

                for (int i = 0; i < materialTitles.size(); i++) {
                    if (materialTitles.get(i).toLowerCase().contains(s.toString().toLowerCase())) {
                        filteredTitles.add(materialTitles.get(i));
                        filteredDescs.add(materialDescs.get(i));
                    }
                }

                adapter = new MaterialAdapter(StudentViewMaterialsActivity.this, filteredTitles, filteredDescs);
                listView.setAdapter(adapter);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}
