package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.StokView;

import java.util.List;

public class StokListesiAdapter2 extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokView> list;
    Activity activity;
    Context context;

    public StokListesiAdapter2(Activity activity, List<StokView> mlist, Context mContext) {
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


        StokView cari = list.get(i);

        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokKod.setText(cari.getStok_kod());
        txtBarkod.setText(cari.getStok_barkod1());
        txtAlis.setText("Alış :" + String.valueOf(0));
        txtSatis.setText("Satış :" + String.valueOf(cari.getStok_fiyati1()));

        if (!HelpersRepository.isEmptyString(cari.getStok_image_data())) {
            byte[] imageBytes = Base64.decode(cari.getStok_image_data(), Base64.DEFAULT);
            Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            imageView.setImageBitmap(decodedImage);
        }


        return satirView;
    }
}
