package com.example.petkommobilapp.FRAGMENT;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;

import androidx.fragment.app.Fragment;


import com.example.petkommobilapp.ADAPTER.MyPagerAdapterPCPOS;
import com.example.petkommobilapp.ADAPTER.PcPOSPluListAdapter;
import com.example.petkommobilapp.ActivityPcPOS;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.PluRepository;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class FragmentPcPosPlu extends Fragment {
    PcPOSPluListAdapter customAdapter;
    List<PCTUS_URUN> _urun = null;
    View myView;
    PluRepository pluRepository;


    @Override
    public void onStart() {
        super.onStart();
        customAdapter.setScrool(0);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_pc_pos_plu, container, false);
        pluRepository = new PluRepository();
        //ProgressDialog loading = Loading();
        //loading.show();

        _urun = new ArrayList<>();
        GridView gridView = (GridView) myView.findViewById(R.id.gridview);


        @SuppressLint("StaticFieldLeak") AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
            @SuppressLint("StaticFieldLeak")
            @Override
            protected Void doInBackground(Void... voids) {
                //_urun = pluRepository.getPluUrunListAll();
                DatabaseSqlite db = new DatabaseSqlite();
                _urun = db.getPluUrunListAll(getContext());
                return null;
            }

            @SuppressLint("StaticFieldLeak")
            @Override
            protected void onPostExecute(Void unused) {
                //loading.hide();
                customAdapter = new PcPOSPluListAdapter(getActivity(), R.layout.custom_pcpos_plu, _urun);
                gridView.setAdapter(customAdapter);

                super.onPostExecute(unused);
            }
        };
        //_urun = pluRepository.getPluUrunListAll();
        task.execute((Void[]) null);


        customAdapter = new PcPOSPluListAdapter(getActivity(), R.layout.custom_pcpos_plu, _urun);
        gridView.setAdapter(customAdapter);


        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                PCTUS_URUN urunPlu = _urun.get(i);
                FragmentPcPos.txtBarkod.setText(FragmentPcPos.txtBarkod.getText() + urunPlu.getPctus_barkod().trim());
                FragmentPcPos.SendData();

                ActivityPcPOS.setFragment(MyPagerAdapterPCPOS.pcpos);

       /*         ActivityPcPOS pc = new ActivityPcPOS();
                pc.replace();
*/

                /*try {
                    FragmentManager fragmentManager = getFragmentManager();
                    FragmentTransaction tx = fragmentManager.beginTransaction();
                    tx.replace(R.id.frameLayout, new AnaFragmentPcPOS()).addToBackStack("tag").commit();

                } catch (Exception ex) {
                    Toast.makeText(getActivity(), ex.getMessage(), Toast.LENGTH_SHORT).show();
                }*/
            }
        });

        return myView;
    }

    private ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(getActivity());
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }

    public static Bitmap getBitmapFromURL(String src) {
        try {
            URL url = new URL(src);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setDoInput(true);
            connection.connect();
            InputStream input = connection.getInputStream();
            Bitmap myBitmap = BitmapFactory.decodeStream(input);
            return myBitmap;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }


}