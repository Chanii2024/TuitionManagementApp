package com.example.tutionmanagementappication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class TakeAttendanceActivity extends AppCompatActivity {

    TextView tvResult;
    Button btnScan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseApp.initializeApp(this);
        setContentView(R.layout.activity_take_attendance);

        // ✅ Your back button rule implemented
        Toolbar toolbar = findViewById(R.id.toolbarStudent);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Take Attendance"); // optional title
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // shows back arrow
        }
        toolbar.setNavigationOnClickListener(v -> finish()); // handles back press

        tvResult = findViewById(R.id.tvScanResult);
        btnScan = findViewById(R.id.btnScan);

        btnScan.setOnClickListener(v -> {
            ScanOptions options = new ScanOptions();
            options.setPrompt("Scan a student QR code");
            options.setBeepEnabled(true);
            options.setOrientationLocked(true);
            barcodeLauncher.launch(options);
        });
    }

    private final androidx.activity.result.ActivityResultLauncher<ScanOptions> barcodeLauncher =
            registerForActivityResult(new ScanContract(), result -> {
                if (result.getContents() != null) {
                    String studentId = result.getContents();
                    String currentDate = java.time.LocalDate.now().toString();

                    DatabaseReference dbRef = FirebaseDatabase.getInstance()
                            .getReference("attendance")
                            .child(studentId)
                            .child(currentDate);

                    dbRef.setValue("Present")
                            .addOnSuccessListener(unused ->
                                    tvResult.setText("✔ Attendance saved for " + studentId))
                            .addOnFailureListener(e ->
                                    tvResult.setText("❌ Failed: " + e.getMessage()));
                }
            });
}
