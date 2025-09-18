package com.example.datamahasiswa;

// Mengimport library yang dibutuhkan
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// Kelas UpdateBiodata yang merupakan turunan dari AppCompatActivity untuk mengedit biodata
public class UpdateBiodata extends AppCompatActivity {
    // Deklarasi variabel yang akan digunakan
    protected Cursor cursor;
    DataHelper dbHelper; // Objek DataHelper untuk mengelola database
    Button ton1, ton2;   // Tombol untuk menyimpan perubahan dan membatalkan
    EditText text1, text2, text3, text4, text5; // Field input untuk biodata

    // Method onCreate() dipanggil saat activity pertama kali dijalankan
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan activity dengan layout XML
        setContentView(R.layout.activity_update_biodata);

        // Inisialisasi objek DataHelper untuk mengakses database SQLite
        dbHelper = new DataHelper(this);
        // Menghubungkan EditText di layout dengan kode Java
        text1 = (EditText) findViewById(R.id.editText1); // No
        text2 = (EditText) findViewById(R.id.editText2); // Nama
        text3 = (EditText) findViewById(R.id.editText3); // Tanggal lahir
        text4 = (EditText) findViewById(R.id.editText4); // Jenis kelamin
        text5 = (EditText) findViewById(R.id.editText5); // Alamat

        // Membuka database yang dapat dibaca
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        // Query untuk mengambil data biodata berdasarkan nama yang dikirim dari MainActivity
        cursor = db.rawQuery("SELECT * FROM biodata WHERE nama = '" +
                getIntent().getStringExtra("nama") + "'",null);
        cursor.moveToFirst(); // Pindahkan cursor ke baris pertama

        // Jika data ditemukan
        if (cursor.getCount() > 0) {
            cursor.moveToPosition(0); // Pindahkan ke posisi pertama
            // Menampilkan data yang sudah ada ke dalam field EditText
            text1.setText(cursor.getString(0).toString()); // No
            text2.setText(cursor.getString(1).toString()); // Nama
            text3.setText(cursor.getString(2).toString()); // Tanggal lahir
            text4.setText(cursor.getString(3).toString()); // Jenis kelamin
            text5.setText(cursor.getString(4).toString()); // Alamat
        }

        // Menghubungkan Button di layout dengan kode Java
        ton1 = (Button) findViewById(R.id.button1); // Tombol untuk menyimpan
        ton2 = (Button) findViewById(R.id.button2); // Tombol untuk membatalkan

        // Listener untuk tombol simpan (ton1)
        ton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Membuka database yang bisa ditulis
                SQLiteDatabase db = dbHelper.getWritableDatabase();
                // Query untuk memperbarui data biodata di database
                db.execSQL("update biodata set nama='" +
                        text2.getText().toString() +"', tgl='" +
                        text3.getText().toString() +"', jk='" +
                        text4.getText().toString() +"', alamat='" +
                        text5.getText().toString() + "' where no='" +
                        text1.getText().toString() + "'");
                // Menampilkan toast sebagai notifikasi "Berhasil"
                Toast.makeText(getApplicationContext(), "Berhasil", Toast.LENGTH_LONG).show();
                // Memanggil method RefreshList() di MainActivity untuk memperbarui daftar
                MainActivity.ma.RefreshList();
                // Menutup activity setelah menyimpan perubahan
                finish();
            }
        });

        // Listener untuk tombol batal (ton2) yang hanya menutup activity tanpa menyimpan perubahan
        ton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Menutup activity
                finish();
            }
        });
    }
}
