package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.util.List;

public class PcPOSPluListAdapter extends ArrayAdapter<PCTUS_URUN> {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PCTUS_URUN> list;
    Activity activity;
    Context context;
    int custom_layout_id;
    View v;
    public PcPOSPluListAdapter(@NonNull Context context, int resource, @NonNull List<PCTUS_URUN> objects) {
        super(context, resource, objects);
        list = objects;
        custom_layout_id = resource;
    }


    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public PCTUS_URUN getItem(int i) {
        return list.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        v = convertView;
        if (v == null) {
            // getting reference to the main layout and initializing
            LayoutInflater inflater = (LayoutInflater) getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            v = inflater.inflate(custom_layout_id, null);
        }


        // initializing the imageview and textview and setting data
        ImageView imageView = v.findViewById(R.id.imageView);
        TextView txtStokAdi = v.findViewById(R.id.txtStokAdi);
        TextView txtBarkod = v.findViewById(R.id.txtBarkod);
        TextView txtfiyat = v.findViewById(R.id.txtSatisFiyat);

        // get the item using the  position param
        PCTUS_URUN item = list.get(position);


        txtStokAdi.setText(item.getPctus_stokcinsi());
        txtBarkod.setText(item.getPctus_barkod());
        txtfiyat.setText(String.valueOf(item.getStok_fiyati1()));

        if (!HelpersRepository.isEmptyString(item.getStok_image_data())) {
            byte[] imageBytes = Base64.decode(item.getStok_image_data(), Base64.DEFAULT);
            Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            imageView.setImageBitmap(decodedImage);
        }
        return v;
    }

    public void setScrool(int value){
        try {
            v.setScaleY(0);
        }catch(Exception ex) {

        }
    }
}
