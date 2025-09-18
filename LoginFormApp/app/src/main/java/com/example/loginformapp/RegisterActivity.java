package com.example.loginformapp;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;


public class RegisterActivity extends AppCompatActivity {
    private EditText emailInput, passwordInput;
    private Button registerButton;
    private ProgressBar progressBar;
    private TextView persentase;
    private ImageView logoImage;

    // Inisialisasi DatabaseHelper
    private DatabaseHelper databaseHelper;
    // Deklarasi di bagian atas kelas RegisterActivity
    private EditText usernameInput;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // Ganti dengan nama layout Anda

        // Inisialisasi DatabaseHelper
        databaseHelper = new DatabaseHelper(this);

        // Inisialisasi elemen UI
        logoImage = findViewById(R.id.logoImage);
        emailInput = findViewById(R.id.userNameEditText);
        passwordInput = findViewById(R.id.passwordInput);
        registerButton = findViewById(R.id.registerButton);
        usernameInput = findViewById(R.id.userNameEditText);
        progressBar = findViewById(R.id.progress);
        persentase = findViewById(R.id.persentase);

        // Set listener untuk tombol Register
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
    }

    private void registerUser() {
        String username = usernameInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();

        // Validasi input
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Username dan Password harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        // Tampilkan CircleBarActivity sebagai simulasi loading
        Intent intent = new Intent(RegisterActivity.this, CircleBarActivity.class);
        startActivity(intent);

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(2000); // Simulasi loading selama 2 detik
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Tambahkan ke database
                boolean isInserted = databaseHelper.addUser(username, password);

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (isInserted) {
                            Toast.makeText(RegisterActivity.this, "Registrasi berhasil!", Toast.LENGTH_SHORT).show();
                            // Setelah registrasi berhasil, kembali ke login
                            Intent intent = new Intent(RegisterActivity.this, CircleBarActivity.class);
                            intent.putExtra("source", "register");  // Indikasikan berasal dari registrasi
                            startActivity(intent);
                            finish(); // Tutup RegisterActivity
                        } else {
                            Toast.makeText(RegisterActivity.this, "Registrasi gagal!", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        }).start();
    }
    }

