package com.example.inventarisbarang;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.TextView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class ViewDataActivity extends AppCompatActivity {
    private TextView statusText;
    private RecyclerView recyclerViewBarang; // Ganti ListView dengan RecyclerView
    private DatabaseReference databaseInventaris;
    private ArrayList<Barang> listBarang;
    private BarangAdapter barangAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_data);

        // Inisialisasi Firebase
        databaseInventaris = FirebaseDatabase.getInstance().getReference("inventaris");

        // Inisialisasi View
        statusText = findViewById(R.id.statusText);
        recyclerViewBarang = findViewById(R.id.recyclerViewBarang); // Inisialisasi RecyclerView
        listBarang = new ArrayList<>();
        barangAdapter = new BarangAdapter(this, listBarang);

        recyclerViewBarang.setLayoutManager(new LinearLayoutManager(this)); // Set LayoutManager
        recyclerViewBarang.setAdapter(barangAdapter); // Set Adapter

        // Membaca data dari Firebase
        bacaData();
    }

    private void bacaData() {
        databaseInventaris.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                listBarang.clear();
                for (DataSnapshot itemSnapshot : snapshot.getChildren()) {
                    Barang barang = itemSnapshot.getValue(Barang.class);
                    // Simpan barang dengan ID untuk digunakan saat menghapus
                    barang.setBarangID(itemSnapshot.getKey()); // Menetapkan barangID
                    listBarang.add(barang);
                }
                barangAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                statusText.setText("Gagal membaca data!");
            }
        });
    }


    /*
    Soal No 7 kode menghapus barang
     */
    private void hapusData(Barang barang) {
        // Menghapus data barang berdasarkan barangID
        databaseInventaris.child(barang.getBarangID()).removeValue()
                .addOnSuccessListener(aVoid -> {
                    // Tampilkan pesan sukses
                    statusText.setText("Data berhasil dihapus!");
                })
                .addOnFailureListener(e -> {
                    // Tampilkan pesan gagal
                    statusText.setText("Gagal menghapus data!");
                });
    }
}