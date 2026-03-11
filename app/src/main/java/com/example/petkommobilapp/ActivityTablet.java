package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.MyPagerAdapterPCPOS;
import com.example.petkommobilapp.ADAPTER.PcPOSPluListAdapter;
import com.example.petkommobilapp.ADAPTER.TabletKategoriListesiAdapter;
import com.example.petkommobilapp.ADAPTER.TabletUrunViewListAdapter;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.DATA.TABLET_KATEGORI;
import com.example.petkommobilapp.FRAGMENT.FragmentPcPos;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.TabletRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.PostTabletView;
import com.example.petkommobilapp.VIEW.TabletUrunView;

import java.io.File;
import java.util.List;

public class ActivityTablet extends AppCompatActivity {

    TabletRepository tabletRepo;
    Activity activity;

    public ActivityTablet() {
        tabletRepo = new TabletRepository();

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tablet);
        activity = this;
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions);

        Button btnKapat = (Button) findViewById(R.id.btnKapat);
        ListView listView = (ListView) findViewById(R.id.list_view);
        GridView gridView = (GridView) findViewById(R.id.gridview);
        List<TABLET_KATEGORI> _list = tabletRepo.getKategori();
        TabletKategoriListesiAdapter adaptor = new TabletKategoriListesiAdapter(activity, _list, getApplicationContext());

        try {
            listView.setAdapter(adaptor);
        } catch (Exception e) {
            String error = e.getMessage();
        }


        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                TABLET_KATEGORI urunPlu = _list.get(i);
                //Toast.makeText(getActivity(), urunPlu.getPctusr_reyon_Adi(), Toast.LENGTH_SHORT).show();
                List<TabletUrunView> _urunList = tabletRepo.getKategoriUrun(urunPlu.getId());

                TabletUrunViewListAdapter customAdapter = new TabletUrunViewListAdapter(activity, R.layout.custom_pcpos_plu, _urunList);
                gridView.setAdapter(customAdapter);

                List<TabletUrunView> final_urunList = _urunList;
                gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        TabletUrunView urunPlu = final_urunList.get(i);

                        LayoutInflater inflater = getLayoutInflater();
                        View dialogView = inflater.inflate(R.layout.custom_dailog_tablet_miktar, null);

                        // Find the ImageView in the dialog layout,
                        EditText txtsifre = (EditText) dialogView.findViewById(R.id.txtMiktar);
                        txtsifre.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                txtsifre.selectAll();
                            }
                        });
                        Button btnBaslat = dialogView.findViewById(R.id.btnGirisYap);

                        // Build and show the dialog
                        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(ActivityTablet.this);

                        dialogBuilder.setView(dialogView)
                                .setCancelable(true)
                                .setNegativeButton("KAPAT", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int which) {
                                        dialog.dismiss();
                                    }
                                });
                        ;
                        AlertDialog dialog = dialogBuilder.create();

                        btnBaslat.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                                PostTabletView tablet = new PostTabletView();
                                tablet.setBirim(Double.valueOf(txtsifre.getText().toString()));
                                tablet.setStok_id(urunPlu.getStok_id());
                                tablet.setKullanici_id(_plasiyer.getId());
                                Api2Result result = tabletRepo.postTabletPrint(tablet);
                                if (result == null) {
                                    Toast.makeText(ActivityTablet.this, "Bilinmeyen bir hata ile karşılaşıldı", Toast.LENGTH_SHORT).show();
                                } else {
                                    if (result.getStatus().equals("success"))
                                        Toast.makeText(ActivityTablet.this, "Başarılı", Toast.LENGTH_SHORT).show();
                                    else
                                        Toast.makeText(ActivityTablet.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                                }

                                dialog.dismiss();

                            }
                        });
                        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
                            @Override
                            public void onShow(DialogInterface dialogInterface) {
                                txtsifre.requestFocus();  // EditText'e odaklan
                                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                                imm.showSoftInput(txtsifre, InputMethodManager.SHOW_IMPLICIT);  // Klavyeyi aç
                            }
                        });

                        dialog.show();

                    }
                });
            }
        });

        btnKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ActivityTablet.super.onBackPressed();
            }
        });

    }
}