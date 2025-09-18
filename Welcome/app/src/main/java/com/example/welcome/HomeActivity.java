package com.example.welcome;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity{

    Button btnExit;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success_login);

        // Cocokan komponen dengan yang ada di layout
        btnExit = (Button) findViewById(R.id.btnExit);

        // Jika btnExit ditekan
        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Mengakhiri aplikasi
                finish();
            }
        });
    }

    public void onClick(View v) {
        if (v.getId() == R.id.btnExit) {
            finish();
        }
    }
}
