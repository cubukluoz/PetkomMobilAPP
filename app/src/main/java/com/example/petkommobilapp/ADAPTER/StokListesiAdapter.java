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


import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.List;

public class StokListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokEksikListesiView> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar;

    public StokListesiAdapter(Activity activity, List<StokEksikListesiView> mlist, Context mContext, boolean edit, boolean miktar) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        _edit = edit;
        _miktar = miktar;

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


        StokEksikListesiView cari = list.get(i);

        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokKod.setText(cari.getStok_kod());
        txtBarkod.setText(cari.getStok_barkod1());
        txtAlis.setText("Alış :" + String.valueOf(cari.getStok_alis()));
        txtSatis.setText("Satış :" + String.valueOf(cari.getStok_fiyati1()));

        if(!HelpersRepository.isEmptyString(cari.getStok_image_data())){
            byte[] imageBytes = Base64.decode(cari.getStok_image_data(), Base64.DEFAULT);
            Bitmap decodedImage = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            imageView.setImageBitmap(decodedImage);
        }

        if(!_miktar){
            txtAlis.setVisibility(View.GONE);
        }



//        Bitmap bimage=null;
//        InputStream in= null;
//        try {
//            in = new URL(cari.getImages()).openStream();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        bimage=BitmapFactory.decodeStream(in);
//        imageView.setImageBitmap(bimage);


        if (cari.isSelected())
            satirView.setBackgroundColor(Color.GREEN);
        else
            satirView.setBackgroundColor(Color.TRANSPARENT);


        return satirView;
    }
}
