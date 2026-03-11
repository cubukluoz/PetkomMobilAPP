package com.example.petkommobilapp.ADAPTER;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.util.Collections;
import java.util.List;

public class PcTusUrunListesiAdapter2 extends RecyclerView.Adapter<PcTusUrunListesiAdapter2.ViewHolder> {

    private final List<PCTUS_URUN> list;

    public PcTusUrunListesiAdapter2(List<PCTUS_URUN> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public PcTusUrunListesiAdapter2.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.custom_pctus_urun_list_adapter, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PCTUS_URUN cari = list.get(position);

        holder.txtPcTusrecno.setText(String.valueOf(cari.getPctus_recno()));
        holder.txtUrunadi.setText(cari.getPctus_stokcinsi());
        holder.txtPcTusBarkod.setText(cari.getPctus_barkod());
        holder.txtFiyat.setText(String.valueOf(cari.getStok_fiyati1()));
        if (cari.getStok_image_data() != null) {
            byte[] decodedString = Base64.decode(cari.getStok_image_data(), Base64.DEFAULT);
            Bitmap bmp = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
            try {
                holder.imageView.setImageBitmap(Bitmap.createScaledBitmap(bmp, holder.imageView.getWidth(), holder.imageView.getHeight(), false));
            } catch (Exception e) {
                String error = e.getMessage();
            }
        }

    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    public void moveItem(int from, int to) {
        Collections.swap(list, from, to);
        notifyItemMoved(from, to);
    }

    public static String imagesArray;

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView text;

        TextView txtPcTusrecno;
        TextView txtUrunadi;
        TextView txtPcTusBarkod;
        TextView txtFiyat;

        ImageView imageView;

        ViewHolder(View itemView) {
            super(itemView);
            txtPcTusrecno = itemView.findViewById(R.id.txtPcTusSrRecno);
            txtUrunadi = itemView.findViewById(R.id.txtPctusUrunAdi);
            txtPcTusBarkod = itemView.findViewById(R.id.txtPcTusBarkod);
            txtFiyat = itemView.findViewById(R.id.txtFiyat);
            imageView = itemView.findViewById(R.id.image);
        }
    }
}
