package com.example.tutionmanagementappication;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.DataSnapshot;

import java.util.HashMap;

public class AttendanceReportActivity extends AppCompatActivity {

    LinearLayout attendanceContainer;
    TextView tvPresentCount, tvAbsentCount, tvDate, tvClassName;
    Button btnSubmitAttendance;

    int presentCount = 0, absentCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance_report);

        // ✅ Toolbar with Back Button
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Attendance Report");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        attendanceContainer = findViewById(R.id.attendanceContainer);
        tvPresentCount = findViewById(R.id.tvPresentCount);
        tvAbsentCount = findViewById(R.id.tvAbsentCount);
        tvDate = findViewById(R.id.tvDate);
        tvClassName = findViewById(R.id.tvClassName);
        btnSubmitAttendance = findViewById(R.id.btnSubmitAttendance);

        // Set today's date and sample class name
        String dateToday = java.time.LocalDate.now().toString();
        tvDate.setText("📅 " + dateToday);
        tvClassName.setText("📘 Basic of Geometry Class");

        fetchAttendanceFromFirebase();

        // ✅ Button logic to save attendance summary by date
        btnSubmitAttendance.setOnClickListener(v -> {
            DatabaseReference summaryRef = FirebaseDatabase.getInstance()
                    .getReference("attendance_summary")
                    .child(dateToday); // Save by date

            HashMap<String, Object> summary = new HashMap<>();
            summary.put("presentCount", presentCount);
            summary.put("absentCount", absentCount);
            summary.put("className", "Basic of Geometry Class");

            summaryRef.setValue(summary)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "✅ Attendance for " + dateToday + " saved!", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "❌ Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    });
        });
    }

    private void fetchAttendanceFromFirebase() {
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("attendance");

        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                attendanceContainer.removeAllViews();
                presentCount = 0;
                absentCount = 0;

                for (DataSnapshot studentSnap : snapshot.getChildren()) {
                    String studentId = studentSnap.getKey();

                    for (DataSnapshot dateSnap : studentSnap.getChildren()) {
                        String date = dateSnap.getKey();
                        String status = dateSnap.getValue(String.class);

                        // Count totals
                        if ("Present".equalsIgnoreCase(status)) {
                            presentCount++;
                        } else {
                            absentCount++;
                        }

                        addStudentRow(studentId, date, status);
                    }
                }

                tvPresentCount.setText("✔ " + presentCount + " Present");
                tvAbsentCount.setText("❌ " + absentCount + " Absent");
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                TextView errorView = new TextView(AttendanceReportActivity.this);
                errorView.setText("Error loading attendance: " + error.getMessage());
                attendanceContainer.addView(errorView);
            }
        });
    }

    private void addStudentRow(String studentId, String date, String status) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(24, 24, 24, 24);
        card.setBackgroundColor(Color.parseColor("#FFFFFF"));
        card.setElevation(8f);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 24);
        card.setLayoutParams(cardParams);

        TextView tvId = new TextView(this);
        tvId.setText("👤 " + studentId);
        tvId.setTextSize(16);
        tvId.setTextColor(Color.BLACK);
        tvId.setPadding(0, 0, 0, 8);

        TextView tvDateStatus = new TextView(this);
        tvDateStatus.setText("📅 " + date + " — " + status);
        tvDateStatus.setTextSize(14);
        tvDateStatus.setTextColor(Color.DKGRAY);

        card.addView(tvId);
        card.addView(tvDateStatus);
        attendanceContainer.addView(card);
    }
}
