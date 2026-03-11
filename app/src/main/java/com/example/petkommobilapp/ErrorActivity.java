package com.example.petkommobilapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ErrorActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_error);
        TextView errorText = findViewById(R.id.errorText);
        //Button restartButton = findViewById(R.id.restartButton);

        // Hata detaylarını oku
        SharedPreferences prefs = getSharedPreferences("crash_prefs", MODE_PRIVATE);
        String crashInfo = prefs.getString("last_crash", "Bilinmeyen bir hata oluştu.");
        errorText.setText(crashInfo);

        //restartButton.setOnClickListener(v -> {
        //    Intent intent = new Intent(ErrorActivity.this, MainActivity.class);
        //    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        //    startActivity(intent);
        //});
    }
}