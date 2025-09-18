package com.example.inventarisbarang;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

/*
Soal 1
Firebase Realtime Adalah: Database NOSQL yang berbasis Cloud yang menyimpan dan Mensinkornisasi Data secara Realtime.
Kelebihanya:
1. Realtime sync - Data diupdate secara otomatis & instan ke semua perangkat yang terhubung.
2. Offline support - Data tetap tersedia saat tidak ada koneksi internet, lalu sync otomatis saat online.
3. Tidak perlu mengelola server sendiri, semua infrastruktur ditangani Firebase.
*/

/*
Soal 3
Langkah Menghubungkan  Aplikasi Android ke Firebase Realtime Database di Aplikasi Android:
1. Membuat Project baru di Firebase dengan klik create projeck kita beri nama Inventarisbarang
2. Setelah itu kita cari dan klik All product dan pilih realtime database lalu klik create database,
   untuk waktunya kita pilih yang terdekat yaitu singapura terus kita next
   dan realtime database kita jadi dan nanti akan ada link realtime database yang untuk kita pakai
3. Selanjutnya mendaftarkan Aplikasi kita ke Firebase dengan cara kasih nama package harus sama
   di aplikasi kita yaitu com.example.inventrasibarang.
4. Setelah Registrasi kita berhasil mendapatkan file konfigurasi Firebase berupa Json.
5. Kembali ke Android Studio kita klik tool terus klik firebase kita masuk, apabila kita belum sign ini
   di androdi studio pada firebase kita, harus login dulu menggunakan email aktif yang sama dengan project
   Firebase yang kita buat.
6. Setelah itu kita cari Realtime database klik get started with realtime Database.
7. Pilih klik connected to firebase.
8. Selanjutnya kita klik add the Realtime Database to your app tunggu sampai selesai.
9. kalau sudah berhasil maka firebase kita telak terkoneksi dengan aplikasi kita.


 */
public class MainActivity extends AppCompatActivity{
    /*
  Soal 2
 */
    private EditText namaBarang, jumlahBarang, lokasiSimpan;
    private Button btnSimpan, btnLihatData;
    private DatabaseReference databaseInventaris;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi Firebase
        databaseInventaris = FirebaseDatabase.getInstance().getReference("inventaris");

        // Inisialisasi View
        namaBarang = findViewById(R.id.namaBarang);
        jumlahBarang = findViewById(R.id.jumlahBarang);
        lokasiSimpan = findViewById(R.id.lokasiSimpan);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnLihatData = findViewById(R.id.btnLihatData);

        // Listener untuk tombol Simpan
        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanData();
            }
        });

        // Listener untuk tombol Lihat Data
        btnLihatData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ViewDataActivity.class);
                startActivity(intent);
            }
        });
    }

/*
Soal 4
 */
private void simpanData() {
    // Mengambil input dari EditText dan menghilangkan spasi di ujung
    String nama = namaBarang.getText().toString().trim();
    String jumlah = jumlahBarang.getText().toString().trim();
    String lokasi = lokasiSimpan.getText().toString().trim();

    // Validasi input - memastikan semua field terisi
    if (nama.isEmpty() || jumlah.isEmpty() || lokasi.isEmpty()) {
        Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
        return;
    }

    // Generate unique ID untuk data barang menggunakan Firebase push()
    String barangId = databaseInventaris.push().getKey();

    // Membuat objek Barang baru dengan data yang diinput, termasuk barangID
    // Integer.parseInt() untuk konversi String jumlah ke integer
    Barang barang = new Barang(barangId, nama, Integer.parseInt(jumlah), lokasi);

    // Menyimpan data ke Firebase jika ID berhasil di-generate
    if (barangId != null) {
        // Menyimpan object barang ke path "inventaris/[barangId]"
        databaseInventaris.child(barangId).setValue(barang)
                // Callback jika penyimpanan berhasil
                .addOnSuccessListener(aVoid -> Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show())
                // Callback jika penyimpanan gagal
                .addOnFailureListener(e -> Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show());
    }
}

    /*
    soal 6
    1. addValueEventListener():
   - Fungsi ini digunakan untuk mendengarkan perubahan data secara real-time pada referensi database tertentu.
   - Setiap kali ada perubahan pada data di lokasi yang didengarkan (misalnya, penambahan, pengeditan, atau penghapusan), callback yang terkait akan dipanggil, dan data terbaru akan diambil.
   - Ini berguna ketika Anda ingin aplikasi Anda selalu mendapatkan data yang paling baru tanpa perlu memuat ulang data secara manual.
   Kapan menggunakan:
   - Gunakan `addValueEventListener()` ketika Anda perlu memperbarui UI secara real-time.
   2. addListenerForSingleValueEvent():
   - Fungsi ini digunakan untuk mengambil data hanya sekali dari referensi database tertentu.
   - Setelah data diambil, listener tidak akan lagi mendengarkan perubahan lebih lanjut di lokasi tersebut. Ini efisien ketika Anda hanya perlu data saat ini dan tidak ingin mendengar pembaruan di masa depan.
   - Cocok digunakan untuk operasi yang hanya memerlukan pembacaan data sekali, seperti memuat data saat aplikasi pertama kali dibuka.
   Kapan menggunakan:
   - Gunakan `addListenerForSingleValueEvent()` saat Anda hanya memerlukan data pada saat tertentu dan tidak perlu memperbarui UI secara real-time.
    */
}
