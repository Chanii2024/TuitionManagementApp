package com.example.tutionmanagementappication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ManageUsersActivity extends AppCompatActivity {

    Button btnManageTeachers, btnManageStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_users);

        // Setup Toolbar with Back Button
        Toolbar toolbar = findViewById(R.id.toolbarManageUsers);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Manage Users");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Setup Buttons
        btnManageTeachers = findViewById(R.id.btnManageTeachers);
        btnManageStudents = findViewById(R.id.btnManageStudents);

        btnManageTeachers.setOnClickListener(v ->
                startActivity(new Intent(this, ManageTeachersActivity.class)));

        btnManageStudents.setOnClickListener(v ->
                startActivity(new Intent(this, ManageStudentsActivity.class)));
    }
}
