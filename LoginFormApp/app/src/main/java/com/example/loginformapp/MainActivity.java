package com.example.loginformapp;

import androidx.appcompat.app.AppCompatActivity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtUser, txtPass;
    Button loginBtn, btnRegister, loginBtnPro, loginBtnCir;
    private DatabaseHelper databaseHelper;

    // Notification settings
    String channelnotif = "UKMC";
    String channelid = "1913001";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Reference UI elements
        txtUser = findViewById(R.id.userNameEditText);
        txtPass = findViewById(R.id.passwordEditText);
        loginBtn = findViewById(R.id.loginButton);
        btnRegister = findViewById(R.id.btn_register);
        loginBtnPro = findViewById(R.id.loginButtonPro);
        loginBtnCir = findViewById(R.id.loginButton);
        TextView lupaText = findViewById(R.id.lupa);
        ProgressBar progressBar = findViewById(R.id.progress);
        progressBar.setVisibility(View.VISIBLE);
        progressBar.setProgress(50); // Show 50% progress

        // Set login button click listeners
        loginBtn.setOnClickListener(this::handleLogin);
        loginBtnPro.setOnClickListener(this::handleLogin);
        loginBtnCir.setOnClickListener(this::handleCircleLogin);

        // Register button listener
        btnRegister.setOnClickListener(v -> {
            Intent registerIntent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(registerIntent);
        });

        // Lupa Text click listener
        lupaText.setOnClickListener(v -> finish());
    }

    private void handleLogin(View v) {
        String username = txtUser.getText().toString().trim();
        String password = txtPass.getText().toString().trim();

        // Use DatabaseHelper to check user credentials
        if (databaseHelper.checkUser(username, password)) {
            Toast.makeText(getApplicationContext(), "Login Berhasil", Toast.LENGTH_LONG).show();
            notifikasi();
            Intent login = new Intent(MainActivity.this, HomeActivity.class);
            login.putExtra("Nim", username);
            startActivity(login);
        } else {
            Toast.makeText(getApplicationContext(), "Login Gagal", Toast.LENGTH_LONG).show();
        }
    }

    private void handleCircleLogin(View v) {
        String username = txtUser.getText().toString().trim();
        String password = txtPass.getText().toString().trim();

        // Gunakan DatabaseHelper untuk memeriksa kredensial pengguna
        if (databaseHelper.checkUser(username, password)) {
            Toast.makeText(getApplicationContext(), "Login Berhasil", Toast.LENGTH_LONG).show();
            notifikasi();

            // Tampilkan CircleBarActivity untuk progress bar loading
            Intent circleBarIntent = new Intent(MainActivity.this, CircleBarActivity.class);
            circleBarIntent.putExtra("source", "login");  // Indikasikan berasal dari login
            circleBarIntent.putExtra("Nim", username);  // Kirim username ke CircleBarActivity
            startActivity(circleBarIntent);
        } else {
            Toast.makeText(getApplicationContext(), "Login Gagal", Toast.LENGTH_LONG).show();
        }
    }

    private void notifikasi() {
        NotificationCompat.Builder mBuilder = new NotificationCompat.Builder(MainActivity.this, channelid)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("Tes Notifikasi")
                .setContentText("Login Kamu di Aplikasi Ini Berhasil");

        NotificationManager mNotificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel notificationChannel = new NotificationChannel(channelnotif, "Contoh Channel", importance);
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(Color.RED);
            mBuilder.setChannelId(channelnotif);
            assert mNotificationManager != null;
            mNotificationManager.createNotificationChannel(notificationChannel);
        }

        assert mNotificationManager != null;
        mNotificationManager.notify((int) System.currentTimeMillis(), mBuilder.build());
    }
}
