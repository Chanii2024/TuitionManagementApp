package com.example.tutionmanagementappication;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class StudentViewResultsActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> resultsList;
    DatabaseReference resultsRef;
    String studentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_view_results);

        // 🔁 Toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbarResults);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Your Results");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // 🔁 Initialize
        listView = findViewById(R.id.resultListView);
        resultsList = new ArrayList<>();

        studentId = getIntent().getStringExtra("studentId");
        if (studentId == null) {
            Toast.makeText(this, "No student ID received", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        studentId = studentId.toLowerCase();
        resultsRef = FirebaseDatabase.getInstance().getReference("Results");

        loadResults();
    }

    private void loadResults() {
        resultsRef.orderByChild("studentId").equalTo(studentId)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        resultsList.clear();

                        if (!snapshot.exists()) {
                            resultsList.add("No results found.");
                        } else {
                            for (DataSnapshot snap : snapshot.getChildren()) {
                                String subject = snap.child("subject").getValue(String.class);
                                String marks = snap.child("marks").getValue(String.class);

                                String resultText = "📚 " + subject + "\nMarks: " + marks;
                                resultsList.add(resultText);
                            }
                        }

                        listView.setAdapter(new android.widget.ArrayAdapter<>(
                                StudentViewResultsActivity.this,
                                android.R.layout.simple_list_item_1,
                                resultsList
                        ));
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(StudentViewResultsActivity.this, "Error loading results", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
