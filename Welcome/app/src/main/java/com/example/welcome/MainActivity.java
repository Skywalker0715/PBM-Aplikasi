package com.example.welcome;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget. EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

public class MainActivity extends AppCompatActivity {

    EditText txtUser, txtPass;
    TextView lupaText;
    Button loginBtn;

    @Override

    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //set koding utama
        txtUser = (EditText) findViewById(R.id.userNameEditText);
        txtPass = (EditText) findViewById(R.id.passwordEditText);
        loginBtn = (Button) findViewById(R.id.loginButton);
        lupaText = (TextView) findViewById(R.id.lupa);
        //kalau tombol login di tekan
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (txtUser.getText().toString().equals("2113014") && txtPass.getText().toString().equals("1234")) {
                    //Show Pesan 4
                    Toast.makeText(getApplicationContext(), "Login Berhasil", Toast.LENGTH_LONG).show();
                    //Login Success Move Activity
                    Intent login = new Intent(MainActivity.this, HomeActivity.class);
                    startActivity(login);
                } else {
                    //Show Text
                    Toast.makeText(getApplicationContext(), "Login Gagal", Toast.LENGTH_LONG).show();
                }
            }
        });
        lupaText.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}