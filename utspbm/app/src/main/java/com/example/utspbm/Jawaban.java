package com.example.utspbm;

public class Jawaban {
}
//Jawaban Soal No 1
//Firebase Realtime database merupakan layanan database NoSQL dari google. keunggulan dari penggunaan database ini adalah
// memungkinkan data disimpan secara real-time dan disinkronisasi secara otomatis ke semua perangkat yang terhubung.
// Artinya, setiap perubahan data yang dilakukan oleh satu pengguna akan langsung terlihat oleh pengguna lain secara instan.

//Jawaban Soal No 2
//{
//  id
//  namaBarang
//  jumlahBarang
//  tempatSimpan
//}

//Jawaban Soal No 3
//1. Buat Project di Firebase
//2. Tambahkan aplikasi Android
//3, Unduh file google-services.json kemudian letakkan di folder app
//4. Tambahkan dependecies kedalam build.gradle
//5. Inisiasi Firebase kedalam aplikasi
//6. Buat referensi dari Database

//Jawaban Soal No 4
//buttonSave.setOnClickListener(v -> {
//            String namaBarang = editNamaBarang.getText().toString();
//            int jumlahBarang = Integer.parseInt(editJumlahBarang.getText().toString());
//            String lokasiSimpan = editLokasiSimpan.getText().toString();
//
//            Barang barang = new Barang(barangId, namaBarang, jumlahBarang, lokasiSimpan);
//            if (barangId == null) {
//                databaseHelper.addData(barang);
//            } else {
//                databaseHelper.updateData(barangId, barang);
//            }
//            finish();
//        });
// ISI addData();
//public void addData(Barang barang) {
//        String id = databaseReference.push().getKey(); // Membuat ID unik
//        barang.setId(id); // Mengatur ID barang
//        databaseReference.child(id).setValue(barang);
//    }

//Jawaban Soal No 5
//- Buat kelas model untuk merepresentasikan data barang.
//- Membuat Adapter untuk RecyclerView
//- Menginisialisasi RecyclerView dan Ambil Data dari Firebase
//- Membuat Layout untuk RecyclerView
//- Membuat layout RecyclerView di XML

//Jawaban Soal No 6
//addValueEventListener() berfungsi untuk  terus memantau perubahan data pada referensi database
//yang telah ditentukan. Setiap kali ada perubahan data, method onDataChange() akan dipanggil dan data terbaru akan diberikan
//addListenerForSingleValueEvent()  berfungsi untuk membaca data sekali dan kemudian berhenti mendengarkan perubahan lebih
// lanjut. Method onDataChange() akan dipanggil satu kali dengan data terbaru saat listener ditambahkan.
// addValueEventListerner() lebih baik digunakan saat aplikasi yang dibangung membutuhkan data real time secara terus menerus,
// sedangkan addListenerForSingleValueEvent() digunakan saat aplikasi hanya membutuhkakn data awal

//Jawaban Soal No 7
//    public void deleteBarang(String id) {
//        databaseHelper.deleteData(id);
//        Toast.makeText(this, "Barang dihapus", Toast.LENGTH_SHORT).show();
//    }
