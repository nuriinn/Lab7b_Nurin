package com.example.lab7b_nurin;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    ImageButton btnCall;
    ImageButton btnMessage;
    ImageButton btnWebsite;
    ImageButton btnEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCall = findViewById(R.id.btnCall);
        btnMessage = findViewById(R.id.btnMessage);
        btnWebsite = findViewById(R.id.btnWebsite);
        btnEmail = findViewById(R.id.btnEmail);

        // Phone Call
        btnCall.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:0123456789"));

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CALL_PHONE)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.CALL_PHONE},
                        100);

            } else {

                startActivity(intent);

            }

        });

        // WhatsApp / SMS

        btnMessage.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_VIEW);

            intent.setData(Uri.parse("https://wa.me/60123456789"));

            startActivity(intent);

        });

        // Website

        btnWebsite.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://uitm.edu.my"));

            startActivity(intent);

        });

        // Email

        btnEmail.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_SENDTO);

            intent.setData(Uri.parse("mailto:abc@gmail.com"));

            intent.putExtra(Intent.EXTRA_SUBJECT, "ICT602");

            intent.putExtra(Intent.EXTRA_TEXT,
                    "Hello from Android");

            startActivity(intent);

        });

    }
}