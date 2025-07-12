package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ManageStudentsActivity extends AppCompatActivity {

    Button btnAddStudent, btnViewStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_students);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbarManageStudents);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Manage Students");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Button logic
        btnAddStudent = findViewById(R.id.btnAddStudent);
        btnViewStudents = findViewById(R.id.btnViewStudents);

        btnAddStudent.setOnClickListener(v ->
                startActivity(new Intent(this, AddStudentActivity.class)));

        btnViewStudents.setOnClickListener(v ->
                startActivity(new Intent(this, ViewStudentsActivity.class)));
    }
}
