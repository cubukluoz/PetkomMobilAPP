package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.util.List;

public class StokListesiAdapter3 extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STOK_KARTLARI> list;
    Activity activity;
    Context context;

    public StokListesiAdapter3(Activity activity, List<STOK_KARTLARI> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;

    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int i) {
        return list.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        final View satirView;
        satirView = layoutInflater.inflate(R.layout.custom_stok_list_adapter, null);

        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        TextView txtAlis = (TextView) satirView.findViewById(R.id.txtAlis);
        TextView txtSatis = (TextView) satirView.findViewById(R.id.txtSatis);
        ImageView imageView = (ImageView) satirView.findViewById(R.id.imageView);



        STOK_KARTLARI cari = list.get(i);

        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokKod.setText(cari.getStok_kod());
        txtBarkod.setText(cari.getStok_barkod1());
        txtAlis.setText("Alış :" + String.valueOf(cari.getStok_alis()));
        txtSatis.setText("Satış :" + String.valueOf(cari.getStok_fiyati1()));

        if (!HelpersRepository.isEmptyString(cari.getStok_image_data())) {
            byte[] imageBytes = Base64.decode(cari.getStok_image_data(), Base64.DEFAULT);
            Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            imageView.setImageBitmap(decodedImage);
        }

        if (cari.isSelect())
            satirView.setBackgroundColor(Color.GREEN);
        else
            satirView.setBackgroundColor(Color.TRANSPARENT);

        return satirView;
    }
}
