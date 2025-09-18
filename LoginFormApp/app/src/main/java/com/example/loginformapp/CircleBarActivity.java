package com.example.loginformapp;


import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CircleBarActivity extends AppCompatActivity {
    private int progress = 0;
    ProgressBar progressBar;
    TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_circle);

        progressBar = findViewById(R.id.progress_bar);
        textView = findViewById(R.id.text_view_progress);

        // Deklarasikan source dan username sebagai final
        final String source = getIntent().getStringExtra("source");
        final String username = getIntent().getStringExtra("Nim");

        final Handler handler = new Handler() {
            @Override
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                textView.setText(String.valueOf(progress) + "%");
                if (progress == progressBar.getMax()) {
                    Toast.makeText(getApplicationContext(), "Loading selesai", Toast.LENGTH_SHORT).show();
                    if ("register".equals(source)) {
                        // Arahkan ke MainActivity setelah registrasi selesai
                        Intent intent = new Intent(CircleBarActivity.this, MainActivity.class);
                        startActivity(intent);
                    } else if ("login".equals(source)) {
                        // Arahkan ke HomeActivity setelah login selesai
                        Intent intent = new Intent(CircleBarActivity.this, HomeActivity.class);
                        intent.putExtra("Nim", username);  // Kirim username ke HomeActivity
                        startActivity(intent);
                    }
                    finish(); // Tutup CircleBarActivity
                }
                progress++;
            }
        };

        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int w = 0; w <= progressBar.getMax(); w++) {
                        progressBar.setProgress(w);
                        handler.sendMessage(handler.obtainMessage());
                        Thread.sleep(100);  // Pending 100ms
                    }
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }
        });
        thread.start();
    }

    // updateProgressBar() method sets
    // the progress of ProgressBar in text
    private void updateProgressBar() {
        progressBar.setProgress(progress);
        textView.setText(String.valueOf(progress));
    }
}