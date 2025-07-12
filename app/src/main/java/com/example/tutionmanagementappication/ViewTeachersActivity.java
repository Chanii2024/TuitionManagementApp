package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ViewTeachersActivity extends AppCompatActivity {

    ListView listViewTeachers;
    ArrayList<String> teacherList;
    ArrayList<String> teacherIds;
    ArrayAdapter<String> adapter;
    DatabaseReference teachersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_teachers);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbarViewTeachers);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("View Teachers");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // View setup
        listViewTeachers = findViewById(R.id.listViewTeachers);
        teacherList = new ArrayList<>();
        teacherIds = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, R.layout.list_item_teacher, R.id.textViewTeacherItem, teacherList);
        listViewTeachers.setAdapter(adapter);

        teachersRef = FirebaseDatabase.getInstance().getReference("teachers");

        loadTeachers();

        listViewTeachers.setOnItemClickListener((parent, view, position, id) -> {
            String selectedId = teacherIds.get(position);
            Intent intent = new Intent(ViewTeachersActivity.this, UpdateTeacherActivity.class);
            intent.putExtra("userId", selectedId);
            startActivity(intent);
        });
    }

    private void loadTeachers() {
        teachersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                teacherList.clear();
                teacherIds.clear();

                for (DataSnapshot teacherSnap : snapshot.getChildren()) {
                    String fullName = teacherSnap.child("fullName").getValue(String.class);
                    String subject = teacherSnap.child("subject").getValue(String.class);

                    teacherList.add("Name: " + (fullName != null ? fullName : "N/A") +
                            "\nSubject: " + (subject != null ? subject : "N/A"));
                    teacherIds.add(teacherSnap.getKey());
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ViewTeachersActivity.this, "Failed to load teachers", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
