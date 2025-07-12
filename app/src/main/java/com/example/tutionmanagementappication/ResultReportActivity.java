package com.example.tutionmanagementappication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.*;

import java.util.HashMap;
import java.util.Map;

public class ResultReportActivity extends AppCompatActivity {

    LinearLayout resultContainer;
    Map<String, LinearLayout> studentLayouts = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result_report);

        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Result Reports");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        resultContainer = findViewById(R.id.resultContainer);
        fetchAllData();
    }

    private void fetchAllData() {
        fetchResults();
        fetchAssignments();
        fetchAttendance();
        fetchSubmissions();
    }

    private void getOrCreateLayout(String studentId) {
        if (!studentLayouts.containsKey(studentId)) {
            TextView header = new TextView(this);
            header.setText("👤 " + studentId);
            header.setTextSize(18);
            header.setTextColor(Color.BLACK);
            header.setPadding(0, 24, 0, 8);

            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(16, 8, 16, 8);
            layout.setBackgroundColor(Color.parseColor("#FFFFFF"));
            layout.setElevation(4f);

            resultContainer.addView(header);
            resultContainer.addView(layout);
            studentLayouts.put(studentId, layout);
        }
    }

    private void addLine(String studentId, String text, int color) {
        getOrCreateLayout(studentId);
        TextView line = new TextView(this);
        line.setText(text);
        line.setTextColor(color);
        line.setTextSize(15);
        line.setPadding(24, 4, 0, 4);
        studentLayouts.get(studentId).addView(line);
    }

    private void fetchResults() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Results");
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            public void onDataChange(DataSnapshot snapshot) {
                for (DataSnapshot result : snapshot.getChildren()) {
                    String studentId = result.child("studentId").getValue(String.class);
                    String subject = result.child("subject").getValue(String.class);
                    String marks = result.child("marks").getValue(String.class);

                    if (studentId != null && subject != null && marks != null) {
                        addLine(studentId, "📘 " + subject + ": " + marks + " marks", Color.DKGRAY);
                    }
                }
            }

            public void onCancelled(DatabaseError error) {
                toast("❌ Failed to load results: " + error.getMessage());
            }
        });
    }

    private void fetchAssignments() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("assignments");
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            public void onDataChange(DataSnapshot snapshot) {
                for (DataSnapshot studentSnap : snapshot.getChildren()) {
                    String studentId = studentSnap.getKey();

                    for (DataSnapshot subjectSnap : studentSnap.getChildren()) {
                        String teacherName = subjectSnap.child("teacherName").getValue(String.class);
                        String subject = subjectSnap.child("subject").getValue(String.class);
                        if (teacherName != null && subject != null) {
                            addLine(studentId, "👩‍🏫 " + subject + " Teacher: " + teacherName, Color.parseColor("#512DA8"));
                        }
                    }
                }
            }

            public void onCancelled(DatabaseError error) {
                toast("❌ Failed to load assignments: " + error.getMessage());
            }
        });
    }

    private void fetchAttendance() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("attendance");
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            public void onDataChange(DataSnapshot snapshot) {
                for (DataSnapshot studentSnap : snapshot.getChildren()) {
                    String studentId = studentSnap.getKey();
                    int present = 0, total = 0;

                    for (DataSnapshot day : studentSnap.getChildren()) {
                        String status = day.getValue(String.class);
                        if ("Present".equalsIgnoreCase(status)) present++;
                        total++;
                    }

                    addLine(studentId, "📅 Attendance: " + present + "/" + total + " Present", Color.parseColor("#2E7D32"));
                }
            }

            public void onCancelled(DatabaseError error) {
                toast("❌ Failed to load attendance: " + error.getMessage());
            }
        });
    }

    private void fetchSubmissions() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("assignmentsSubmitted");
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            public void onDataChange(DataSnapshot snapshot) {
                for (DataSnapshot studentSnap : snapshot.getChildren()) {
                    String studentId = studentSnap.getKey();

                    for (DataSnapshot submission : studentSnap.getChildren()) {
                        String subject = submission.child("subject").getValue(String.class);
                        String driveLink = submission.child("driveLink").getValue(String.class);
                        if (subject != null && driveLink != null) {
                            addLine(studentId, "📄 " + subject + " submitted", Color.parseColor("#455A64"));
                        }
                    }
                }
            }

            public void onCancelled(DatabaseError error) {
                toast("❌ Failed to load submissions: " + error.getMessage());
            }
        });
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
