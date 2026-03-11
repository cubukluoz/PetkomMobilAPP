package com.example.petkommobilapp.LISTVIEW;

import android.annotation.SuppressLint;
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
import androidx.core.util.Pair;

import com.example.petkommobilapp.ADAPTER.DragItemAdapter;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.util.ArrayList;

class ItemAdapter extends DragItemAdapter<Pair<Long, PCTUS_URUN>, ItemAdapter.ViewHolder> {

    private int mLayoutId;
    private int mGrabHandleId;
    private boolean mDragOnLongPress;

    public ItemAdapter(ArrayList<Pair<Long, PCTUS_URUN>> list, int layoutId, int grabHandleId, boolean dragOnLongPress) {
        mLayoutId = layoutId;
        mGrabHandleId = grabHandleId;
        mDragOnLongPress = dragOnLongPress;
        setItemList(list);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(mLayoutId, parent, false);
        return new ViewHolder(view);
    }

    @SuppressLint("ResourceType")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        super.onBindViewHolder(holder, position);
        PCTUS_URUN text = mItemList.get(position).second;
        holder.mText.setText(text.getPctus_stokcinsi().trim());
        holder.txtSiraNo.setText(String.valueOf(text.getPctus_tus_sira2()));
        holder.txtFiyat.setText(String.valueOf(text.getStok_fiyati1()));
        //holder.imageView.setImageResource(R.id.btnPcPosUrunAktar);
        if (!HelpersRepository.isEmptyString(text.getStok_image_data())) {
            try {
                byte[] decodedString = Base64.decode(text.getStok_image_data(), Base64.DEFAULT);
                Bitmap bmp = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
                holder.imageView.setImageBitmap(Bitmap.createScaledBitmap(bmp, 200, 200, false));
            } catch (Exception ex) {
                String error = ex.getMessage();
            }
        }
        holder.itemView.setTag(mItemList.get(position));
    }

    @Override
    public long getUniqueItemId(int position) {
        return mItemList.get(position).first;
    }

    class ViewHolder extends DragItemAdapter.ViewHolder {
        TextView mText;
        ImageView imageView;

        TextView txtFiyat;

        TextView txtSiraNo;

        ViewHolder(final View itemView) {
            super(itemView, mGrabHandleId, mDragOnLongPress);
            mText = (TextView) itemView.findViewById(R.id.text);
            imageView = (ImageView) itemView.findViewById(R.id.image_url2);
            txtFiyat = (TextView) itemView.findViewById(R.id.txtFiyat);
            txtSiraNo = (TextView) itemView.findViewById(R.id.txtSiraNo);
        }


        @Override
        public void onItemClicked(View view) {
            Toast.makeText(view.getContext(), "Item clicked", Toast.LENGTH_SHORT).show();
        }

        @Override
        public boolean onItemLongClicked(View view) {
            Toast.makeText(view.getContext(), "Item long clicked", Toast.LENGTH_SHORT).show();
            return true;
        }
    }
}

