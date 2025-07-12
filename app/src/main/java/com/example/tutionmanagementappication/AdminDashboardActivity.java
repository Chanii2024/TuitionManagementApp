package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnManageUsers, btnAssignStudents, btnViewAttendance, btnViewResults, btnUpdateStudentPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Setup toolbar with back arrow
        Toolbar toolbar = findViewById(R.id.toolbarAdmin);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Admin Dashboard");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });


        // Buttons
        btnManageUsers = findViewById(R.id.btnManageUsers);
        btnAssignStudents = findViewById(R.id.btnAssignStudents);
        btnViewAttendance = findViewById(R.id.btnViewAttendance);
        btnViewResults = findViewById(R.id.btnViewResults);
        btnUpdateStudentPassword = findViewById(R.id.btnUpdateStudentPassword);

        btnManageUsers.setOnClickListener(v ->
                startActivity(new Intent(this, ManageUsersActivity.class)));

        btnAssignStudents.setOnClickListener(v ->
                startActivity(new Intent(this, AssignStudentsActivity.class)));

        btnViewAttendance.setOnClickListener(v ->
                startActivity(new Intent(this, AttendanceReportActivity.class)));

        btnViewResults.setOnClickListener(v ->
                startActivity(new Intent(this, ResultReportActivity.class)));

        btnUpdateStudentPassword.setOnClickListener(v ->
                startActivity(new Intent(this, AdminUpdateStudentPasswordActivity.class)));
    }
}
