package com.example.utspbm;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private InventoryAdapter adapter;
    private FirebaseDatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        databaseHelper = new FirebaseDatabaseHelper();

        // Memuat data barang
        databaseHelper.readData(new FirebaseDatabaseHelper.OnDataReceivedListener() {
            @Override
            public void onDataReceived(List<Barang> barangList) {
                adapter = new InventoryAdapter(MainActivity.this, barangList);
                recyclerView.setAdapter(adapter);
                recyclerView.setLayoutManager(new LinearLayoutManager(MainActivity.this));
            }
        });

        Button buttonAddItem = findViewById(R.id.buttonAddItem);
        buttonAddItem.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddItemActivity.class);
            startActivity(intent);
        });
    }

    //Menghapus Data Barang
    public void deleteBarang(String id) {
        databaseHelper.deleteData(id);
        Toast.makeText(this, "Barang dihapus", Toast.LENGTH_SHORT).show();
    }
}