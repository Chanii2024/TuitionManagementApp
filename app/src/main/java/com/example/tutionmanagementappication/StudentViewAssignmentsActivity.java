package com.example.tutionmanagementappication;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.*;

import java.util.ArrayList;
import java.util.List;

public class StudentViewAssignmentsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AssignmentAdapter adapter;
    private List<AssignmentModel> assignmentList;
    private DatabaseReference assignmentsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_view_assignments);

        // ✅ Toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbarAssignments);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Your Assignments");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // RecyclerView setup
        recyclerView = findViewById(R.id.assignmentRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        assignmentList = new ArrayList<>();
        adapter = new AssignmentAdapter(this, assignmentList);
        recyclerView.setAdapter(adapter);

        // Firebase
        assignmentsRef = FirebaseDatabase.getInstance().getReference("Assignments");
        loadAssignments();
    }

    private void loadAssignments() {
        assignmentsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                assignmentList.clear();

                if (!snapshot.exists()) {
                    assignmentList.add(new AssignmentModel("No assignments found.", ""));
                } else {
                    for (DataSnapshot snap : snapshot.getChildren()) {
                        String title = snap.child("title").getValue(String.class);
                        String link = snap.child("link").getValue(String.class);
                        assignmentList.add(new AssignmentModel(title, link));
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(StudentViewAssignmentsActivity.this, "Error loading assignments", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
