package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class StudentDashboardActivity extends AppCompatActivity {

    TextView tvWelcomeName;
    String studentId;
    DatabaseReference usersRef;

    Button btnViewAttendance, btnViewAssignments, btnViewResults,
            btnSubmitAssignments, btnViewMaterials;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Student Dashboard");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // Date
        TextView tvDate = findViewById(R.id.tvDate);
        String currentDate = new SimpleDateFormat("MMMM d, yyyy", Locale.getDefault()).format(new Date());
        tvDate.setText(currentDate);

        // Firebase + Welcome Name
        studentId = getIntent().getStringExtra("studentId");
        tvWelcomeName = findViewById(R.id.tvWelcomeName);
        usersRef = FirebaseDatabase.getInstance().getReference("users");

        if (studentId != null) {
            usersRef.child(studentId).addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    String name = snapshot.child("name").getValue(String.class);
                    tvWelcomeName.setText("Welcome, " + (name != null && !name.isEmpty() ? name : studentId) + "!");
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    tvWelcomeName.setText("Welcome, Student!");
                }
            });
        } else {
            tvWelcomeName.setText("Welcome, Student!");
        }

        // Buttons
        btnViewAttendance = findViewById(R.id.btnViewAttendance);
        btnViewAssignments = findViewById(R.id.btnViewAssignments);
        btnViewResults = findViewById(R.id.btnViewResults);
        btnSubmitAssignments = findViewById(R.id.btnSubmitAssignments);
        btnViewMaterials = findViewById(R.id.btnViewMaterials);

        btnViewAttendance.setOnClickListener(v ->
                startActivity(new Intent(this, StudentViewAttendanceActivity.class)));

        btnViewAssignments.setOnClickListener(v ->
                startActivity(new Intent(this, StudentViewAssignmentsActivity.class)));

        btnViewResults.setOnClickListener(v -> {
            Intent intent = new Intent(this, StudentViewResultsActivity.class);
            intent.putExtra("studentId", studentId);
            startActivity(intent);
        });

        btnSubmitAssignments.setOnClickListener(v -> {
            Intent intent = new Intent(this, StudentSubmitAssignmentsActivity.class);
            intent.putExtra("studentId", studentId);
            startActivity(intent);
        });

        btnViewMaterials.setOnClickListener(v ->
                startActivity(new Intent(this, StudentViewMaterialsActivity.class)));
    }
}
