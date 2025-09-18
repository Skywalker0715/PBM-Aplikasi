package com.example.exampleoffintent;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.net.Uri;


import com.example.exampleoffintent.R;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    Button explicitintent;
    Button implicitintent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pertama);

        explicitintent = (Button)findViewById(R.id.explicitintent);
        explicitintent.setOnClickListener(this);
        implicitintent = (Button)findViewById(R.id.implicitintent);
        implicitintent.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.implicitintent:
                Intent implicit = new Intent(MainActivity.this, ActivityKedua.class);
                String pesan = "Isi Pesan dari Main Activity";
                implicit.putExtra("message", pesan);
                startActivity(implicit);
                break;
            case R.id.explicitintent:
                Intent explicit = new Intent(Intent.ACTION_VIEW, Uri.parse("http://www.ukmc.ac.id/"));
                startActivity(explicit);
                break;
            default:
                break;
        }
    }
}