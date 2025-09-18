package com.example.datamahasiswa;

// Mengimport library yang dibutuhkan untuk menggunakan SQLite
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

// Kelas DataHelper merupakan turunan dari SQLiteOpenHelper
// Kelas ini digunakan untuk mengelola database SQLite
public class DataHelper extends SQLiteOpenHelper {

    // Deklarasi konstanta nama database dan versi database
    private static final String DATABASE_NAME = "biodataMahasiswaUKMC.db"; // Nama database
    private static final int DATABASE_VERSION = 1; // Versi database

    // Konstruktor DataHelper, dipanggil saat membuat instance dari kelas ini
    // Memberikan nama database, versi, dan konteks aplikasi
    public DataHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        // Constructor yang disediakan oleh kelas SQLiteOpenHelper
    }

    // Method onCreate() dipanggil saat database pertama kali dibuat
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Membuat tabel biodata dengan kolom no, nama, tgl (tanggal lahir), jk (jenis kelamin), alamat
        String sql = "create table biodata(no integer primary key, nama text null, tgl text null, jk text null, alamat text null);";
        // Log untuk mencatat proses pembuatan tabel dalam Logcat
        Log.d("Data", "onCreate: " + sql);
        // Menjalankan query SQL untuk membuat tabel
        db.execSQL(sql);

        // Memasukkan data contoh ke dalam tabel biodata
        sql = "INSERT INTO biodata (no, nama, tgl, jk, alamat) VALUES ('1913001', 'Andreas Prasetyo', '2002-07-12', 'Laki-laki','Palembang');";
        // Menjalankan query SQL untuk memasukkan data
        db.execSQL(sql);
    }

    // Method onUpgrade() dipanggil saat ada perubahan versi database
    @Override
    public void onUpgrade(SQLiteDatabase arg0, int arg1, int arg2) {
        // Saat ini belum ada implementasi karena versi database adalah versi 1
        // Biasanya digunakan untuk migrasi data atau perubahan skema database
    }
}
