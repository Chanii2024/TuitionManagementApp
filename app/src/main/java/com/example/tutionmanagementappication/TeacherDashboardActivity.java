package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class TeacherDashboardActivity extends AppCompatActivity {

    Button btnTakeAttendance, btnUploadAssignments, btnUploadResults, btnManageMaterials;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        // Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbarTeacher);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Teacher Dashboard");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        // Buttons
        btnTakeAttendance = findViewById(R.id.btnTakeAttendance);
        btnUploadAssignments = findViewById(R.id.btnUploadAssignments);
        btnUploadResults = findViewById(R.id.btnUploadResults);
        btnManageMaterials = findViewById(R.id.btnManageMaterials);

        btnTakeAttendance.setOnClickListener(v ->
                startActivity(new Intent(this, TakeAttendanceActivity.class)));

        btnUploadAssignments.setOnClickListener(v ->
                startActivity(new Intent(this, UploadAssignmentsActivity.class)));

        btnUploadResults.setOnClickListener(v ->
                startActivity(new Intent(this, UploadResultsActivity.class)));

        btnManageMaterials.setOnClickListener(v ->
                startActivity(new Intent(this, ManageMaterialsActivity.class)));
    }
}
