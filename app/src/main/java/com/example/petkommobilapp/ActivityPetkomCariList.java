package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.CariHesapBakiyeListesiAdapter;
import com.example.petkommobilapp.ADAPTER.PetkomCariListAdapter;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.CariHesapBakiye;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ActivityPetkomCariList extends AppCompatActivity {

    CariRepository cariRepo;
    static Activity activity;
    static Context context;
    ListView exampleRecyclerView;
    PetkomCariListAdapter adaptor;
    List<PetkomCariViewList> _list;

    public ActivityPetkomCariList() {
        cariRepo = new CariRepository();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_petkom_cari_list);

        activity = this;
        context = getApplicationContext();

        EditText txtSearch = (EditText) findViewById(R.id.txtSearch);
        TextView txtAlinan = (TextView) findViewById(R.id.txtALinan);
        TextView txtAlinmasiGereken = (TextView) findViewById(R.id.txtAlinmasiGereken);
        TextView txtKalan = (TextView) findViewById(R.id.txtKalan);
        Button btnAra = (Button) findViewById(R.id.btnAra);
        Button btnExcel = (Button) findViewById(R.id.btnExcel);
        Button btnPDF = (Button) findViewById(R.id.btnPDF);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                _list = cariRepo.getPetkomCariViewList(txtSearch.getText().toString());
                adaptor = new PetkomCariListAdapter(activity, _list, context);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        Double alinan = 0.0, alinmasi_gereken = 0.0;


        _list = cariRepo.getPetkomCariViewList("");

        for (PetkomCariViewList cc :
                _list) {
            alinan += cc.getAlinan();
            if (cc.getPetkom_cari() != null) {
                if (cc.getPetkom_cari().getAylik_odeme_tutari() != null)
                    alinmasi_gereken += cc.petkom_cari.getAylik_odeme_tutari();
            }

        }

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);
        String alinanStr = currencyFormat.format(alinan);
        String alinanmasi_gerekenStr = currencyFormat.format(alinmasi_gereken);

        Double kalan = alinmasi_gereken = alinan;
        String kalan_str = currencyFormat.format(kalan);

        txtAlinan.setText(alinanStr);
        txtAlinmasiGereken.setText(alinanmasi_gerekenStr);
        txtKalan.setText(kalan_str);

        adaptor = new PetkomCariListAdapter(activity, _list, context);
        exampleRecyclerView.setAdapter(adaptor);

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                PetkomCariViewList model = _list.get(position);
                ActivityPetkomBorcAlacak.SendData(model);
                Intent intent = new Intent(activity, ActivityPetkomBorcAlacak.class);
                startActivity(intent);
            }
        });


        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, ActivityAlacakTakipExcel.class);
                intent.putExtra("tip", "excel");
                startActivity(intent);
            }
        });

        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, ActivityAlacakTakipExcel.class);
                intent.putExtra("tip", "pdf");
                startActivity(intent);
            }
        });

        txtSearch.requestFocus();
        txtSearch.setFocusableInTouchMode(true);

// Klavyeyi aç
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(txtSearch, InputMethodManager.SHOW_IMPLICIT);

    }

}