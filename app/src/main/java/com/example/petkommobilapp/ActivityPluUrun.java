package com.example.petkommobilapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petkommobilapp.ADAPTER.PcTusUrunListesiAdapter;
import com.example.petkommobilapp.ADAPTER.PcTusUrunListesiAdapter2;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.LISTVIEW.DragListView;
import com.example.petkommobilapp.LISTVIEW.ListFragment;
import com.example.petkommobilapp.REPOSITORY.PluRepository;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

public class ActivityPluUrun extends AppCompatActivity {
    private ArrayList<Pair<Long, PCTUS_URUN>> mItemArray;
    private DragListView mDragListView;
    Button btnKapat;
    static Activity activity;
    static Context context;
    private static List<PCTUS_URUN> _list;
    private static RecyclerView exampleRecyclerView;
    PluRepository pluRepo;
    public static int _pctus_reyon_recno;


    @Override
    protected void onStart() {
        super.onStart();
        //ListFragment.LoadDataV2();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plu_urun);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        activity = this;
        context = getApplicationContext();

        pluRepo = new PluRepository();
        exampleRecyclerView = (RecyclerView) findViewById(R.id.list_item);
        btnKapat = (Button) findViewById(R.id.btnKapat);

        _list = pluRepo.getPluUrunList(_pctus_reyon_recno);


        Button btnKaydet = findViewById(R.id.btnKaydet);

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                List<PCTUS_URUN> _uruns = new ArrayList<>();
                int SiraNo = 1;
                for (PCTUS_URUN ss :
                        _list) {

                    ss.pctus_tus_sira2 = SiraNo;
                    ss.setStok_image_data("");
                    _uruns.add(ss);
                    SiraNo++;
                }
                String json = new Gson().toJson(_uruns);

                pluRepo.PluSiraNoUpdate(_uruns);
                //ListFragment.LoadDataV2();
                Toast.makeText(ActivityPluUrun.this, "Tamamlandı", Toast.LENGTH_SHORT).show();
            }
        });

        @SuppressLint("CutPasteId") RecyclerView recyclerView = findViewById(R.id.list_item);

        List<String> data = new ArrayList<>();
        data.add("1. Eleman");
        data.add("2. Eleman");
        data.add("3. Eleman");
        data.add("4. Eleman");

        PcTusUrunListesiAdapter2 adapter = new PcTusUrunListesiAdapter2(_list);

        ItemTouchHelper.Callback callback =
                new ItemTouchHelper.SimpleCallback(
                        ItemTouchHelper.UP | ItemTouchHelper.DOWN,
                        0) {

                    @Override
                    public boolean onMove(@NonNull RecyclerView rv,
                                          @NonNull RecyclerView.ViewHolder vh,
                                          @NonNull RecyclerView.ViewHolder target) {

                        adapter.moveItem(
                                vh.getAdapterPosition(),
                                target.getAdapterPosition()
                        );
                        return true;
                    }

                    @Override
                    public void onSwiped(@NonNull RecyclerView.ViewHolder vh, int direction) {
                        // swipe kapalı
                    }
                };


        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        ItemTouchHelper helper = new ItemTouchHelper(callback);
        helper.attachToRecyclerView(recyclerView);


        ItemTouchHelper.Callback callback2 =
                new ItemTouchHelper.SimpleCallback(
                        0,                      // drag yok
                        ItemTouchHelper.RIGHT   // 👉 SAĞA KAYDIRMA
                ) {

                    @Override
                    public boolean onMove(@NonNull RecyclerView recyclerView,
                                          @NonNull RecyclerView.ViewHolder viewHolder,
                                          @NonNull RecyclerView.ViewHolder target) {
                        return false;
                    }

                    @Override
                    public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {

                        int position = viewHolder.getAdapterPosition();

                        if (direction == ItemTouchHelper.RIGHT) {
                            // 👉 SAĞA KAYDIRINCA YAPILACAK İŞ
                            PCTUS_URUN urun = _list.get(position);
                            if (urun != null) {

                                Intent intent = new Intent(ActivityPluUrun.this, ActivityStok.class);
                                intent.putExtra("barkod", urun.getPctus_barkod());
                                FragmentStok.ARG_PARAM3 = "ActivityPluUrun";
                                startActivity(intent);
                            }
                        }

                        adapter.notifyItemChanged(position);
                    }
                };


        ItemTouchHelper helper2 = new ItemTouchHelper(callback2);
        helper2.attachToRecyclerView(recyclerView);

        btnKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityPluUrun.super.onBackPressed();
                ActivityPluUrun.super.onBackPressed();
            }
        });
    }
}