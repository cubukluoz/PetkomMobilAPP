package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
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

import com.example.petkommobilapp.ADAPTER.AltKategori2ListesiAdapter;
import com.example.petkommobilapp.ADAPTER.AltKategori3ListesiAdapter;
import com.example.petkommobilapp.ADAPTER.AltKategoriListesiAdapter;
import com.example.petkommobilapp.ADAPTER.KategoriListesiAdapter;
import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.KategoriRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.KategoriView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityAltGrup2 extends AppCompatActivity {
    static EditText txtArama, txtGrupAdi, txtAciklama,txtAltGrupAd,txtAltGrupAd2;
    static TextView txtAltGrup2Recno, txtReyonKod,txtReyon,txtGrupKod,txtAltGrupKod,txtAltGrupKod2;
    static Button btnKaydet, btnSil, btnAra, btnTemizle,btnReyonList,btnGrupList,btnAltGrupList;
    static KategoriRepository katRepo;
    static StokRepository stokRepo;
    static Activity activity;
    static Context context;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_alt_grup2);
        katRepo = new KategoriRepository();
        stokRepo = new StokRepository();
        activity = this;
        context = getApplicationContext();

        txtArama = (EditText) findViewById(R.id.txtArama);
        txtReyon = (EditText) findViewById(R.id.txtReyon);
        txtReyonKod = (TextView) findViewById(R.id.txtReyonKod);
        txtGrupKod = (TextView) findViewById(R.id.txtGrupKod);
        txtGrupAdi = (EditText) findViewById(R.id.txtGrupAdi);
        txtAltGrupKod = (TextView) findViewById(R.id.txtAltGrupKod);
        txtAltGrupAd = (EditText) findViewById(R.id.txtAltGrupAd);
        txtAltGrupKod2 = (TextView) findViewById(R.id.txtAltGrupKod2);
        txtAltGrupAd2 = (EditText) findViewById(R.id.txtAltGrupAd2);


        txtAltGrup2Recno = (TextView) findViewById(R.id.txtAltGrup2Recno);

        txtAciklama = (EditText) findViewById(R.id.txtAciklama);


        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        btnSil = (Button) findViewById(R.id.btnSil);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnTemizle = (Button) findViewById(R.id.btnTemizle);
        btnReyonList = (Button) findViewById(R.id.btnReyonList);
        btnGrupList = (Button) findViewById(R.id.btnGrupList);
        btnAltGrupList = (Button) findViewById(R.id.btnGrup2List);

        btnReyonList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<STREYON> kategoriList = stokRepo.getKategori();
                final List<KategoriView>[] kategoriList2 = new List[]{new ArrayList<>()};
                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_kategori_list);


                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtArama = (EditText) dialog.findViewById(R.id.txtArama);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtArama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        //adaptor.getFilter().filter(cs);


                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                            KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            kategoriList2[0] = new ArrayList<>();
                            return;
                        }

                      /*  kategoriList2[0] = new ArrayList<>();
                        for (KategoriView ss :
                                kategoriList) {

                            if ((ss.getPetkom_path().toUpperCase())
                                    .contains(txtArama.getText().toString().toUpperCase())) {
                                kategoriList2[0].add(ss);
                            }

                        }

                        KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList2[0], context);
                        exampleRecyclerView2.setAdapter(adaptor);*/
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STREYON _kategoriView = null;
                        STREYON reyon = new STREYON();


                      /*  if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else
                            _kategoriView = kategoriList.get(i);
                        if (_kategoriView == null) {
                            dialog.dismiss();
                            return;
                        }*/
                        _kategoriView = kategoriList.get(i);
                        txtReyonKod.setText(_kategoriView.getReyon_kod());
                        txtReyon.setText(_kategoriView.getReyon_adi());
                        dialog.dismiss();
                    }
                });


                dialog.show();
            }
        });

        btnGrupList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<STGRUP> kategoriList = stokRepo.getAltKategori(txtReyonKod.getText().toString());
                final List<KategoriView>[] kategoriList2 = new List[]{new ArrayList<>()};
                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_kategori_list);


                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtArama = (EditText) dialog.findViewById(R.id.txtArama);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                AltKategoriListesiAdapter adaptor = new AltKategoriListesiAdapter(activity, kategoriList, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtArama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        //adaptor.getFilter().filter(cs);


                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                            AltKategoriListesiAdapter adaptor = new AltKategoriListesiAdapter(activity, kategoriList, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            kategoriList2[0] = new ArrayList<>();
                            return;
                        }

                      /*  kategoriList2[0] = new ArrayList<>();
                        for (KategoriView ss :
                                kategoriList) {

                            if ((ss.getPetkom_path().toUpperCase())
                                    .contains(txtArama.getText().toString().toUpperCase())) {
                                kategoriList2[0].add(ss);
                            }

                        }

                        KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList2[0], context);
                        exampleRecyclerView2.setAdapter(adaptor);*/
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STGRUP _kategoriView = null;
                        STGRUP reyon = new STGRUP();


                      /*  if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else
                            _kategoriView = kategoriList.get(i);
                        if (_kategoriView == null) {
                            dialog.dismiss();
                            return;
                        }*/
                        _kategoriView = kategoriList.get(i);
                        txtGrupKod.setText(_kategoriView.getGrup_kod());
                        txtGrupAdi.setText(_kategoriView.getGrup_adi());
                        dialog.dismiss();
                    }
                });


                dialog.show();
            }
        });

        btnAltGrupList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<STALTGRUP> kategoriList = stokRepo.getAltKategori2(txtGrupKod.getText().toString());
                final List<KategoriView>[] kategoriList2 = new List[]{new ArrayList<>()};
                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_kategori_list);


                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtArama = (EditText) dialog.findViewById(R.id.txtArama);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                AltKategori2ListesiAdapter adaptor = new AltKategori2ListesiAdapter(activity, kategoriList, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtArama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        //adaptor.getFilter().filter(cs);


                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                            AltKategori2ListesiAdapter adaptor = new AltKategori2ListesiAdapter(activity, kategoriList, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            kategoriList2[0] = new ArrayList<>();
                            return;
                        }

                      /*  kategoriList2[0] = new ArrayList<>();
                        for (KategoriView ss :
                                kategoriList) {

                            if ((ss.getPetkom_path().toUpperCase())
                                    .contains(txtArama.getText().toString().toUpperCase())) {
                                kategoriList2[0].add(ss);
                            }

                        }

                        KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList2[0], context);
                        exampleRecyclerView2.setAdapter(adaptor);*/
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STALTGRUP _kategoriView = null;
                        STALTGRUP reyon = new STALTGRUP();


                      /*  if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else
                            _kategoriView = kategoriList.get(i);
                        if (_kategoriView == null) {
                            dialog.dismiss();
                            return;
                        }*/
                        _kategoriView = kategoriList.get(i);
                        txtAltGrupKod.setText(_kategoriView.getAltgrup_kod());
                        txtAltGrupAd.setText(_kategoriView.getAltgrup_adi());
                        dialog.dismiss();
                    }
                });


                dialog.show();
            }
        });

        btnTemizle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = getIntent();
                finish();
                startActivity(intent);
            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                List<STALTGRUP2> kategoriList = stokRepo.getAltKategori3(txtAltGrupKod.getText().toString());
                final List<KategoriView>[] kategoriList2 = new List[]{new ArrayList<>()};
                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_kategori_list);


                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtArama = (EditText) dialog.findViewById(R.id.txtArama);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                AltKategori3ListesiAdapter adaptor = new AltKategori3ListesiAdapter(activity, kategoriList, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtArama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        //adaptor.getFilter().filter(cs);


                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                            AltKategori3ListesiAdapter adaptor = new AltKategori3ListesiAdapter(activity, kategoriList, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            kategoriList2[0] = new ArrayList<>();
                            return;
                        }

                      /*  kategoriList2[0] = new ArrayList<>();
                        for (KategoriView ss :
                                kategoriList) {

                            if ((ss.getPetkom_path().toUpperCase())
                                    .contains(txtArama.getText().toString().toUpperCase())) {
                                kategoriList2[0].add(ss);
                            }

                        }

                        KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList2[0], context);
                        exampleRecyclerView2.setAdapter(adaptor);*/
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STALTGRUP2 _kategoriView = null;
                        STALTGRUP2 reyon = new STALTGRUP2();


                      /*  if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else
                            _kategoriView = kategoriList.get(i);
                        if (_kategoriView == null) {
                            dialog.dismiss();
                            return;
                        }*/
                        _kategoriView = kategoriList.get(i);
                        reyon.setAltgrup2_aciklama(_kategoriView.getAltgrup2_aciklama());
                        reyon.setAltgrup2_adi(_kategoriView.getAltgrup2_adi());
                        reyon.setAltgrup2_kod(_kategoriView.getAltgrup2_kod());
                        reyon.setAltgrup2_recno(_kategoriView.getAltgrup2_recno());
                        loadData(reyon);
                        dialog.dismiss();
                    }
                });


                dialog.show();
            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Silmek istediğinizden emin misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                int stok_recno = 0;
                                if (!HelpersRepository.isEmptyString(txtAltGrup2Recno.getText().toString()))
                                    stok_recno = Integer.valueOf(txtAltGrup2Recno.getText().toString());

                                Api2Result result = katRepo.remove_alt_grup2(String.valueOf(stok_recno));
                                if (result.getStatus().equals("success")) {
                                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                            .setTitleText("İşlem")
                                            .setContentText("Kayıt tamamlandı")
                                            .setConfirmText("Tamam")
                                            .showCancelButton(false)
                                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                                @Override
                                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                    sweetAlertDialog.cancel();
                                                    Intent intent = activity.getIntent();
                                                    activity.finish();
                                                    startActivity(intent);
                                                }
                                            })
                                            .show();


                                    return;
                                }


                                new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                                        .setTitleText("Hata!")
                                        .setContentText(result.getMessage())
                                        .setConfirmText("Tamam")
                                        .showCancelButton(false)
                                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                sweetAlertDialog.cancel();
                                            }
                                        })
                                        .show();

                            }
                        })
                        .show();
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                STALTGRUP2 reyon = formData();
                Api2Result result = katRepo.postAltGrup2(reyon);
                if (result == null) {
                    Toast.makeText(ActivityAltGrup2.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (result.getStatus().equals("success")) {
                    Toast.makeText(ActivityAltGrup2.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                    Intent intent = getIntent();
                    finish();
                    startActivity(intent);
                    return;
                }
                Toast.makeText(ActivityAltGrup2.this, result.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public static void loadData(STALTGRUP2 stok) {

        txtAltGrup2Recno.setText(String.valueOf(stok.getAltgrup2_recno()));
        txtAltGrupKod2.setText(stok.getAltgrup2_kod());
        txtAltGrupAd2.setText(stok.getAltgrup2_adi());
        txtAciklama.setText(stok.getAltgrup2_aciklama());


    }

    public static STALTGRUP2 formData() {
        STALTGRUP2 reyon = new STALTGRUP2();
        reyon.setAltgrup2_adi(txtAltGrupAd2.getText().toString());
        reyon.setAltgrup2_aciklama(txtAciklama.getText().toString());
        reyon.setAltgrup2_reyon_kod(txtReyonKod.getText().toString());
        if (!HelpersRepository.isEmptyString(txtAltGrup2Recno.getText().toString()))
            reyon.setAltgrup2_recno(Integer.valueOf(txtAltGrup2Recno.getText().toString()));
        else
            reyon.setAltgrup2_recno(0);
        reyon.setAltgrup2_degisti(false);
        reyon.setAltgrup2_kod(txtAltGrupKod2.getText().toString());
        reyon.setAltgrup2_alt_grup_kod(txtAltGrupKod.getText().toString());
        reyon.setAltgrup2_grup_kod(txtGrupKod.getText().toString());


        return reyon;
    }
}