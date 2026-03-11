package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.ActivityFatura;
import com.example.petkommobilapp.FRAGMENT.FisRepository;
import com.example.petkommobilapp.FRAGMENT.SiparisCariFragment;
import com.example.petkommobilapp.FRAGMENT.SiparisUrunFragment;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaKartView;

import java.util.List;

public class FaturaListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<FaturaKartView> list;
    Activity activity;
    Context context;

    public FaturaListesiAdapter(Activity activity, List<FaturaKartView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_fatura_list_adapter, null);

        TextView txtCariKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtCariUnvan = (TextView) satirView.findViewById(R.id.txtCariUnvan1);
        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtFaturaTutari = (TextView) satirView.findViewById(R.id.txtFaturaTutari);
        TextView txtFatTip = (TextView) satirView.findViewById(R.id.txtFatTip);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        Button btnPdf = (Button) satirView.findViewById(R.id.btnPdf);
        Button btnPrint = (Button) satirView.findViewById(R.id.btnPrint);


        FaturaKartView cari = list.get(i);

        txtCariKod.setText(cari.getFat_cari_kod());
        txtCariUnvan.setText(cari.getFat_cari_unvan1());
        txtTarih.setText(cari.getFat_tarih());
        txtFaturaTutari.setText(String.valueOf(cari.getFat_genel_toplam()));
        txtFatTip.setText(cari.getFat_tip().trim() + "-" + cari.getFat_turu().trim());

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                FaturaRepository fatRepo = new FaturaRepository();
                List<FaturaHareketView> hareketViews = fatRepo.getFatura(String.valueOf(cari.getFat_recno()));

                CariRepository cariRepo = new CariRepository();
                SiparisUrunFragment._hareket = hareketViews;
                for (FaturaHareketView ff :
                        hareketViews) {
                    SiparisCariFragment.cariHesap = cariRepo.getCariHesap(String.valueOf(ff.getFth_cari_recno()));
                    SiparisCariFragment.tip = ff.getFth_tip();
                    SiparisCariFragment.belgeNo = ff.getFth_belgeno();
                    SiparisCariFragment.fat_recno = String.valueOf(ff.getFth_fatrecno());
                    break;
                }

                Intent intent = new Intent(activity, ActivityFatura.class);
                activity.startActivity(intent);
            }
        });

        btnPdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ProgressDialog loading = Loading();
                loading.show();

                FaturaRepository fatRepo = new FaturaRepository();


                AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
                    @Override
                    protected Void doInBackground(Void... voids) {
                        String split = String.valueOf(cari.getFat_recno());
                        String url = fatRepo.getEirsaliye(split);
                        if (HelpersRepository.isEmptyString(url)) {
                            return null;
                        }

                        String value = url;
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));

                        // start activity
                        activity.startActivity(intent);
                        return null;
                    }

                    @Override
                    protected void onPostExecute(Void unused) {
                        loading.hide();
                        Toast.makeText(activity, "Tamamlandı", Toast.LENGTH_SHORT).show();
                        super.onPostExecute(unused);
                    }
                };

                task.execute((Void[]) null);
            }
        });

        btnPrint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FisRepository fisRepo = new FisRepository();
                EtiketResult value = fisRepo.fisYazdirV2(String.valueOf(cari.fat_recno));
                if (value != null) {
                    Toast.makeText(activity, value.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });

        return satirView;
    }

    private ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(activity);
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }
}
