package com.example.utspbm;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.ViewHolder> {
    private Context context;
    private List<Barang> barangList;

    public InventoryAdapter(Context context, List<Barang> barangList) {
        this.context = context;
        this.barangList = barangList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_barang, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Barang barang = barangList.get(position);
        holder.bind(barang);
        //Barang Onclick Muncul Pilihan
        holder.itemView.setOnClickListener(v -> {
            showOptionsDialog(barang);
        });
    }

    @Override
    public int getItemCount() {
        return barangList.size();
    }

    private void showOptionsDialog(Barang barang) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Pilih Aksi")
                .setItems(new CharSequence[]{"Edit", "Hapus"}, (dialog, which) -> {
                    if (which == 0) {
                        // Edit
                        Intent intent = new Intent(context, AddItemActivity.class);
                        intent.putExtra("barangId", barang.getId());
                        context.startActivity(intent);
                    } else if (which == 1) {
                        // Hapus
                        new AlertDialog.Builder(context)
                                .setTitle("Konfirmasi Hapus")
                                .setMessage("Hapus " + barang.getNamaBarang() + "?")
                                .setPositiveButton("Hapus", (dialogInterface, i) -> {
                                    ((MainActivity) context).deleteBarang(barang.getId());
                                })
                                .setNegativeButton("Batal", null)
                                .show();
                    }
                })
                .show();
    }


    class ViewHolder extends RecyclerView.ViewHolder {
        TextView textViewNama, textViewJumlah, textViewLokasi;

        ViewHolder(View itemView) {
            super(itemView);
            textViewNama = itemView.findViewById(R.id.textViewNama);
            textViewJumlah = itemView.findViewById(R.id.textViewJumlah);
            textViewLokasi = itemView.findViewById(R.id.textViewLokasi);
        }

        void bind(Barang barang) {
            textViewNama.setText(barang.getNamaBarang());
            textViewJumlah.setText(String.valueOf(barang.getJumlahBarang()));
            textViewLokasi.setText(barang.getLokasiSimpan());
        }
    }
}
