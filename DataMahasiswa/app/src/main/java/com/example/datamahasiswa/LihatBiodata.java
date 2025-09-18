package com.example.datamahasiswa;

// Mengimport library yang dibutuhkan
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

// Kelas LihatBiodata yang merupakan turunan dari AppCompatActivity untuk menampilkan detail biodata
public class LihatBiodata extends AppCompatActivity {
    // Deklarasi variabel yang akan digunakan
    protected Cursor cursor;
    DataHelper dbHelper; // Objek DataHelper untuk mengelola database
    Button ton2;         // Tombol untuk kembali
    TextView text1, text2, text3, text4, text5; // Komponen TextView untuk menampilkan data biodata

    // Method onCreate() dipanggil saat activity pertama kali dijalankan
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan activity dengan layout XML
        setContentView(R.layout.activity_lihat_biodata);

        // Inisialisasi objek DataHelper untuk mengakses database SQLite
        dbHelper = new DataHelper(this);
        // Menghubungkan TextView di layout dengan kode Java
        text1 = (TextView) findViewById(R.id.textView1);
        text2 = (TextView) findViewById(R.id.textView2);
        text3 = (TextView) findViewById(R.id.textView3);
        text4 = (TextView) findViewById(R.id.textView4);
        text5 = (TextView) findViewById(R.id.textView5);

        // Membuka database yang bisa dibaca
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        // Menjalankan query SQL untuk mendapatkan data biodata berdasarkan nama
        cursor = db.rawQuery("SELECT * FROM biodata WHERE nama = '" +
                getIntent().getStringExtra("nama") + "'",null);
        // Pindahkan cursor ke baris pertama dari hasil query
        cursor.moveToFirst();

        // Jika data ditemukan (jumlah baris lebih dari 0)
        if (cursor.getCount()>0)
        {
            cursor.moveToPosition(0); // Pindahkan cursor ke posisi pertama
            // Set TextView dengan data dari database
            text1.setText(cursor.getString(0).toString()); // Nomor
            text2.setText(cursor.getString(1).toString()); // Nama
            text3.setText(cursor.getString(2).toString()); // Tanggal Lahir
            text4.setText(cursor.getString(3).toString()); // Jenis Kelamin
            text5.setText(cursor.getString(4).toString()); // Alamat
        }

        // Menghubungkan tombol kembali dengan kode Java
        ton2 = (Button) findViewById(R.id.button1);
        // Listener untuk tombol kembali (ton2) yang hanya menutup activity
        ton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Menutup activity
                finish();
            }
        });
    }
}
