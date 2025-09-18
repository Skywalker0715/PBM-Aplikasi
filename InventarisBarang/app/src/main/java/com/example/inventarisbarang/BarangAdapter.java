package com.example.inventarisbarang;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/*
Soal 5
1.Pastikan Anda telah menambahkan dependensi yang diperlukan untuk Firebase dan RecyclerView dalam file build.gradle.
2.Buat kelas model Barang yang merepresentasikan data inventaris. Kelas ini akan memiliki atribut seperti nama barang, jumlah barang, dan lokasi simpan.
3.Buat layout XML untuk item yang akan ditampilkan di RecyclerView. Layout ini akan berisi elemen UI seperti TextView untuk menampilkan nama barang, jumlah, dan lokasi.
4.Buat kelas BarangAdapter yang mengextends ArrayAdapter. Adapter ini bertugas menghubungkan data dari ArrayList<Barang>
  ke tampilan item di RecyclerView. Di dalam adapter, Anda akan mengoverride metode getView() untuk mengatur
  bagaimana setiap item ditampilkan.
5.inisialisasi RecyclerView, set layout manager, dan buat instance dari BarangAdapter, kemudian set adapter ke RecyclerView.
6.Buat metode yang akan membaca data dari Firebase. Di dalam metode ini, gunakan listener untuk mendengarkan perubahan data. Ketika data diambil,
  konversikan setiap snapshot menjadi objek Barang, tambahkan ke dalam ArrayList, dan beri tahu adapter agar
  RecyclerView dapat memperbarui tampilan.
 */
public class BarangAdapter extends RecyclerView.Adapter<BarangAdapter.BarangViewHolder> {
    private ArrayList<Barang> listBarang;

    private ViewDataActivity viewDataActivity;

    public BarangAdapter(ViewDataActivity viewDataActivity, ArrayList<Barang> listBarang) {
        this.viewDataActivity = viewDataActivity; // Menyimpan konteks
        this.listBarang = listBarang;
    }


    @NonNull
    @Override
    public BarangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent, false);
        return new BarangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BarangViewHolder holder, int position) {
        Barang barang = listBarang.get(position);
        holder.txtNama.setText(barang.getNamaBarang());
        holder.txtJumlah.setText(String.valueOf(barang.getJumlahBarang()));
        holder.txtLokasi.setText(barang.getLokasiSimpan());
    }

    @Override
    public int getItemCount() {
        return listBarang.size();
    }

    public static class BarangViewHolder extends RecyclerView.ViewHolder {
        TextView txtNama, txtJumlah, txtLokasi;

        public BarangViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNama = itemView.findViewById(R.id.txtNama);
            txtJumlah = itemView.findViewById(R.id.txtJumlah);
            txtLokasi = itemView.findViewById(R.id.txtLokasi);
        }
    }
}
