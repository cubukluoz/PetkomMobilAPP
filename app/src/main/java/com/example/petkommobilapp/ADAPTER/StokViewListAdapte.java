package com.example.petkommobilapp.ADAPTER;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.text.DecimalFormat;
import java.util.List;

public class StokViewListAdapte extends RecyclerView.Adapter<StokViewListAdapte.MyViewHolder> {

    private static final int VIEW_TYPE_LOADING = 0;
    private static final int VIEW_TYPE_NORMAL = 1;
    private boolean isLoaderVisible = false;
    private List<STOK_KARTLARI> mModelExamples;
    private LayoutInflater inflater;
    Context mContext;
    View view;
    View _itemView;

    public StokViewListAdapte(Context context, List<STOK_KARTLARI> mModelExamples) {
        inflater = LayoutInflater.from(context);
        this.mModelExamples = mModelExamples;
        this.mContext = context;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        view = inflater.inflate(R.layout.custom_stok_list_adapter, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        STOK_KARTLARI selectedModelExample = mModelExamples.get(position);
        holder.setData(selectedModelExample, position);
    }

    public void add(STOK_KARTLARI movie) {
        mModelExamples.add(movie);
        notifyItemInserted(mModelExamples.size() - 1);
    }

    @Override
    public int getItemViewType(int position) {
        if (isLoaderVisible) {
            return position == mModelExamples.size() - 1 ? VIEW_TYPE_LOADING : VIEW_TYPE_NORMAL;
        } else {
            return VIEW_TYPE_NORMAL;
        }
    }

    public void addAll(List<STOK_KARTLARI> moveResults) {
        try {
            for (STOK_KARTLARI result : moveResults) {
                add(result);
            }
        } catch (Exception ex) {
            Toast.makeText(mContext, ex.getMessage(), Toast.LENGTH_LONG).show();
        }

    }

    @Override
    public int getItemCount() {
        return mModelExamples.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView txtStokCinsi;
        private TextView txtStokKod;
        private TextView txtBarkod;
        private TextView txtAlis;
        private TextView txtSatis;
        ImageView imageView;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = (ImageView) itemView.findViewById(R.id.imageView);
            txtStokCinsi = itemView.findViewById(R.id.txtStokCinsi);
            txtStokKod = itemView.findViewById(R.id.txtStokKod);
            txtBarkod = itemView.findViewById(R.id.txtBarkod);
            txtAlis = itemView.findViewById(R.id.txtAlis);
            txtSatis = itemView.findViewById(R.id.txtSatis);

            _itemView = itemView;

        }


        public void setData(STOK_KARTLARI selectedModelExample, int position) {

            String stokKod = selectedModelExample.getStok_kod();
            String stokadi = selectedModelExample.getStok_cinsi1();
            String barkod = selectedModelExample.getStok_barkod1();
            double fiyat = selectedModelExample.getStok_fiyati1();
            double satis = selectedModelExample.getStok_fiyati1();


            txtStokCinsi.setText(stokadi);
            txtStokKod.setText(stokKod);
            txtBarkod.setText(barkod);

            DecimalFormat format = new DecimalFormat();
            format.setDecimalSeparatorAlwaysShown(false);
            txtAlis.setText(String.valueOf(format.format(fiyat)));
            txtSatis.setText(String.valueOf(format.format(satis)));


            if (selectedModelExample.isSelect())
                itemView.setBackgroundColor(Color.GREEN);
            else
                itemView.setBackgroundColor(Color.TRANSPARENT);

            if (!HelpersRepository.isEmptyString(selectedModelExample.getStok_image_data())) {
                byte[] imageBytes = Base64.decode(selectedModelExample.getStok_image_data(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                imageView.setImageBitmap(decodedImage);
            }

           /* if (!HelpersRepository.isEmptyString(selectedModelExample.getStok_resim1_url())) {
                Bitmap bimage = null;
                InputStream in = null;
                try {
                    in = new URL(selectedModelExample.getStok_resim1_url()).openStream();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                bimage = BitmapFactory.decodeStream(in);
                imageView.setImageBitmap(bimage);

               *//* byte[] imageBytes = Base64.decode(selectedModelExample.getStok_image_data(), Base64.DEFAULT);
                Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                imageView.setImageBitmap(decodedImage);*//*
            }*/
        }
    }
}
