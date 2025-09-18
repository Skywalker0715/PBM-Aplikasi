package com.example.datamahasiswa;

// Mengimport library yang diperlukan
import androidx.appcompat.app.AppCompatActivity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

// Kelas MainActivity yang merupakan turunan dari AppCompatActivity untuk menampilkan daftar biodata
public class MainActivity extends AppCompatActivity {
    // Deklarasi variabel yang akan digunakan
    String[] daftar;          // Menyimpan daftar nama
    ListView ListView01;       // Komponen ListView untuk menampilkan daftar nama
    Menu menu;                 // Opsi menu
    protected Cursor cursor;   // Cursor untuk query ke database
    DataHelper dbcenter;       // Objek DataHelper untuk mengelola database
    public static MainActivity ma;  // Objek MainActivity sebagai referensi statis

    // Method onCreate() dipanggil saat activity pertama kali dijalankan
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Menghubungkan activity dengan layout XML
        setContentView(R.layout.activity_main);

        // Menghubungkan Button di layout dengan kode Java
        Button btn = (Button)findViewById(R.id.button2);

        // Listener untuk tombol tambah biodata (button2)
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                // Membuat intent untuk memulai activity BuatBiodata
                Intent inte = new Intent(MainActivity.this, BuatBiodata.class);
                startActivity(inte); // Memulai activity BuatBiodata
            }
        });

        // Inisialisasi objek MainActivity dan DataHelper
        ma = this;
        dbcenter = new DataHelper(this);
        // Memanggil method RefreshList() untuk memperbarui tampilan daftar
        RefreshList();
    }

    // Method untuk memperbarui daftar biodata
    public void RefreshList(){
        // Membuka database yang dapat dibaca
        SQLiteDatabase db = dbcenter.getReadableDatabase();
        // Query untuk mengambil semua data dari tabel biodata
        cursor = db.rawQuery("SELECT * FROM biodata",null);
        daftar = new String[cursor.getCount()]; // Array untuk menyimpan nama dari tabel
        cursor.moveToFirst(); // Pindahkan cursor ke baris pertama

        // Mengisi array daftar dengan nama dari database
        for (int cc=0; cc < cursor.getCount(); cc++){
            cursor.moveToPosition(cc); // Pindah ke posisi yang sesuai
            daftar[cc] = cursor.getString(1).toString(); // Ambil nama dari kolom ke-1
        }

        // Menghubungkan ListView di layout dengan kode Java
        ListView01 = (ListView)findViewById(R.id.listView1);
        // Mengatur adapter untuk menampilkan daftar nama di ListView
        ListView01.setAdapter(new ArrayAdapter(this, android.R.layout.simple_list_item_1, daftar));
        ListView01.setSelected(true);

        // Listener untuk item ListView ketika diklik
        ListView01.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(AdapterView arg0, View arg1, int arg2, long arg3) {
                // Menyimpan nama yang dipilih dari ListView
                final String selection = daftar[arg2];
                // Opsi dialog yang akan ditampilkan
                final CharSequence[] dialogitem = {"Lihat Biodata", "Update Biodata", "Hapus Biodata"};
                // Membuat AlertDialog untuk pilihan tindakan
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Pilihan");
                // Menentukan aksi yang dilakukan saat item dipilih
                builder.setItems(dialogitem, new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int item) {
                        switch(item){
                            // Opsi Lihat Biodata
                            case 0 :
                                Intent i = new Intent(getApplicationContext(), LihatBiodata.class);
                                i.putExtra("nama", selection); // Mengirimkan data nama ke LihatBiodata
                                startActivity(i); // Memulai activity LihatBiodata
                                break;
                            // Opsi Update Biodata
                            case 1 :
                                Intent in = new Intent(getApplicationContext(), UpdateBiodata.class);
                                in.putExtra("nama", selection); // Mengirimkan data nama ke UpdateBiodata
                                startActivity(in); // Memulai activity UpdateBiodata
                                break;
                            // Opsi Hapus Biodata
                            case 2 :
                                // Hapus data dari tabel biodata berdasarkan nama
                                SQLiteDatabase db = dbcenter.getWritableDatabase();
                                db.execSQL("delete from biodata where nama = '"+selection+"'");
                                // Memperbarui daftar setelah data dihapus
                                RefreshList();
                                break;
                        }
                    }
                });
                builder.create().show(); // Menampilkan dialog pilihan
            }
        });

        // Memberitahu adapter bahwa data telah berubah
        ((ArrayAdapter)ListView01.getAdapter()).notifyDataSetInvalidated();
    }
}
