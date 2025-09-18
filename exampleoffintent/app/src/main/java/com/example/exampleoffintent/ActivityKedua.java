package com.example.exampleoffintent;

import androidx.appcompat.app.AppCompatActivity;


import android.os.Bundle;
import android.widget.TextView;
import com.example.exampleoffintent.R;


public class ActivityKedua extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kedua);
        Bundle bundle = getIntent().getExtras();
        String message = bundle.getString("message");

        TextView txtView = (TextView) findViewById(R.id.IsiPesankedua);
        txtView.setText(message);
    }
}