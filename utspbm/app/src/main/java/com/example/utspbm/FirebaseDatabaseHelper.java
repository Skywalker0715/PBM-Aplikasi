package com.example.utspbm;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class FirebaseDatabaseHelper {
    private DatabaseReference databaseReference;

    public FirebaseDatabaseHelper() {
        databaseReference = FirebaseDatabase.getInstance().getReference("Barang");
    }

    // Menambahkan barang
    public void addData(Barang barang) {
        String id = databaseReference.push().getKey();
        barang.setId(id);
        databaseReference.child(id).setValue(barang);
    }

    // Mengupdate barang
    public void updateData(String id, Barang barang) {
        databaseReference.child(id).setValue(barang);
    }

    // Menghapus barang
    public void deleteData(String id) {
        databaseReference.child(id).removeValue();
    }

    // Membaca semua barang
    public void readData(final OnDataReceivedListener listener) {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                List<Barang> barangList = new ArrayList<>();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Barang barang = snapshot.getValue(Barang.class);
                    barang.setId(snapshot.getKey());
                    barangList.add(barang);
                }
                listener.onDataReceived(barangList);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
            }
        });
    }

    public interface OnDataReceivedListener {
        void onDataReceived(List<Barang> barangList);
    }
}
