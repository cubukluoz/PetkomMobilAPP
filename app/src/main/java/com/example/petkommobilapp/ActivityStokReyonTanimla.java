package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;


import com.example.petkommobilapp.ADAPTER.AltKategori2ListesiAdapter;
import com.example.petkommobilapp.ADAPTER.AltKategori3ListesiAdapter;
import com.example.petkommobilapp.ADAPTER.AltKategoriListesiAdapter;
import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.ADAPTER.KategoriListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokReyonTanimlaAdapter;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.KategoriView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.StokKategoriGuncellemeView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityStokReyonTanimla extends AppCompatActivity {
    STREYON _kategoriView;
    STGRUP _altKategoriView;
    STALTGRUP _altKategoriView2;
    STALTGRUP2 _altKategoriView3;
    CARI_HESAPLAR cariHesap;
    static StokEksikRepository proRepo;
    private static List<StokEksikListesiView> _list;
    static EditText txtArama, txtKategori, txtAltKategori;
    static TextView txtReyonKod, txtGrupKod, txtCari;
    static Button btnOkut, btnAra, btnKategoriEkle, btnAltKategoriEkle, btnAltKategoriEkle2, btnAltKategoriEkle3, btnKaydet, btnCariEkle;
    private static ListView exampleRecyclerView;
    static ListView exampleRecyclerView2;
    static Activity activity;
    static Context context;
    static StokRepository stokRepo;
    static CariRepository cariRepo;
    static CheckBox chkIceren;
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        _list.clear();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_reyon_tanimla);
        activity = this;
        context = getApplicationContext();
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        if (_list == null)
            _list = new ArrayList<>();

        proRepo = new StokEksikRepository();
        cariRepo = new CariRepository();
        stokRepo = new StokRepository();
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtKategori = (EditText) findViewById(R.id.txtKategori);
        txtAltKategori = (EditText) findViewById(R.id.txtAltKategori);
        txtReyonKod = (TextView) findViewById(R.id.txtReyonKod);
        txtGrupKod = (TextView) findViewById(R.id.txtGrupKod);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        btnOkut = (Button) findViewById(R.id.btnBarkod);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnKategoriEkle = (Button) findViewById(R.id.btnKategoriEkle);
        btnAltKategoriEkle = (Button) findViewById(R.id.btnAltKategoriEkle);
        btnAltKategoriEkle2 = (Button) findViewById(R.id.btnAltKategoriEkle2);
        btnAltKategoriEkle3 = (Button) findViewById(R.id.btnAltKategoriEkle3);
        txtCari = (TextView) findViewById(R.id.txtCari);
        btnCariEkle = (Button) findViewById(R.id.btnCariEkle);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);
        txtArama.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtArama.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataV2(txtArama.getText().toString());
                            txtArama.setText("");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }
        });

        btnOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityStokReyonTanimla";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                    Toast.makeText(ActivityStokReyonTanimla.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }
                String aramaTip = "b";
                if (chkIceren.isChecked())
                    aramaTip = "i";

                List<StokEksikListesiView> search = proRepo.getStokEksikArama(txtArama.getText().toString(), aramaTip);

                if (search.size() == 0) {
                    Toast.makeText(ActivityStokReyonTanimla.this, txtArama.getText().toString() + " nolu barkod bulunamadı!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (search.size() == 1) {
                    for (StokEksikListesiView ss :
                            search) {
                        _list.add(0, ss);
                    }

                    StokReyonTanimlaAdapter adaptor = new StokReyonTanimlaAdapter(activity, _list, context, false, false, false);
                    exampleRecyclerView.setAdapter(adaptor);
                    adaptor.notifyDataSetChanged();
                    txtArama.performClick();
                    return;
                }

                if (search == null) {
                    Toast.makeText(ActivityStokReyonTanimla.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (search.size() == 0) {
                    Toast.makeText(ActivityStokReyonTanimla.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumunuSec);
                btnTamam.setVisibility(View.VISIBLE);
                btnTumunuSec.setVisibility(view.VISIBLE);
                exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                StokListesiAdapter adaptor = new StokListesiAdapter(activity, search, context, false, false);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        StokEksikListesiView _views = search.get(i);

                        if (_views.isSelected()) {
                            _views.setSelected(false);
                        } else {
                            _views.setSelected(true);
                        }

                        adaptor.notifyDataSetChanged();
                    }
                });

                btnTamam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        for (StokEksikListesiView ss :
                                search) {
                            if (ss.isSelected()) {
                                _list.add(0,ss);
                            }
                        }

                        dialog.dismiss();
                        StokReyonTanimlaAdapter adaptor = new StokReyonTanimlaAdapter(activity, _list, context, false, false, false);
                        exampleRecyclerView.setAdapter(adaptor);
                        txtArama.setText("");
                    }
                });

                btnTumunuSec.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (StokEksikListesiView ss :
                                search) {

                            if (ss.isSelected()) {
                                ss.setSelected(false);
                            } else {
                                ss.setSelected(true);
                            }
                            adaptor.notifyDataSetChanged();
                        }
                    }
                });

                dialog.show();

            }
        });

        btnKategoriEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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

                       /* kategoriList2[0] = new ArrayList<>();
                        for (STREYON ss :
                                kategoriList) {

                            if ((ss.getReyon_kod().toUpperCase())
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
                 /*       if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else*/
                        _kategoriView = kategoriList.get(i);
                        txtKategori.setText(_kategoriView.getReyon_adi());
                        btnAltKategoriEkle.performClick();
                        dialog.dismiss();

                    }
                });

                txtArama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        btnAltKategoriEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<STGRUP> kategoriList = stokRepo.getAltKategori(_kategoriView.getReyon_kod());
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

                       /* kategoriList2[0] = new ArrayList<>();
                        for (STREYON ss :
                                kategoriList) {

                            if ((ss.getReyon_kod().toUpperCase())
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
                 /*       if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else*/
                        _altKategoriView = kategoriList.get(i);
                        if (_altKategoriView == null) {
                            dialog.dismiss();
                            return;
                        }
                        txtAltKategori.setText(_altKategoriView.getGrup_adi());
                        txtGrupKod.setText(_altKategoriView.getGrup_kod());

                        txtKategori.setText(txtKategori.getText() + " > " + _altKategoriView.getGrup_adi());
                        btnAltKategoriEkle2.performClick();
                        dialog.dismiss();

                    }
                });

                txtArama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        btnAltKategoriEkle2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {

                    List<STALTGRUP> kategoriList = stokRepo.getAltKategori2(_altKategoriView.getGrup_kod());
                    final List<STALTGRUP>[] kategoriList2 = new List[]{new ArrayList<>()};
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

                       /* kategoriList2[0] = new ArrayList<>();
                        for (STREYON ss :
                                kategoriList) {

                            if ((ss.getReyon_kod().toUpperCase())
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
                 /*       if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else*/
                            _altKategoriView2 = kategoriList.get(i);
                            if (_altKategoriView == null) {
                                dialog.dismiss();
                                return;
                            }

                            txtKategori.setText(txtKategori.getText() + " > " + _altKategoriView2.getAltgrup_adi());

                            btnAltKategoriEkle3.performClick();
                            dialog.dismiss();

                        }
                    });

                    txtArama.requestFocus();
                    InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

                    dialog.show();

                } catch (Exception e) {
                    Toast.makeText(ActivityStokReyonTanimla.this, e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnAltKategoriEkle3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<STALTGRUP2> kategoriList = stokRepo.getAltKategori3(_altKategoriView2.getAltgrup_kod());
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

                       /* kategoriList2[0] = new ArrayList<>();
                        for (STREYON ss :
                                kategoriList) {

                            if ((ss.getReyon_kod().toUpperCase())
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
                 /*       if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else*/
                        _altKategoriView3 = kategoriList.get(i);
                        if (_altKategoriView == null) {
                            dialog.dismiss();
                            return;
                        }

                        txtKategori.setText(txtKategori.getText() + " > " + _altKategoriView3.getAltgrup2_adi());

                        dialog.dismiss();

                    }
                });

                txtArama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                StokKategoriGuncellemeView viewModel = new StokKategoriGuncellemeView();

                if (_kategoriView != null) {
                    viewModel.setReyon(_kategoriView.getReyon_adi());
                    viewModel.setReyon_kod(_kategoriView.getReyon_kod());
                } else {
                    viewModel.setReyon("");
                    viewModel.setReyon_kod("");
                }


                if (_altKategoriView != null) {
                    viewModel.setGrup(_altKategoriView.getGrup_adi());
                    viewModel.setGrup_kod(_altKategoriView.getGrup_kod());
                } else {
                    viewModel.setGrup("");
                    viewModel.setGrup_kod("");
                }

                if (_altKategoriView2 != null) {
                    viewModel.setAltgrup(_altKategoriView2.getAltgrup_adi());
                    viewModel.setAltgrup_kod(_altKategoriView2.getAltgrup_kod());
                } else {
                    viewModel.setAltgrup("");
                    viewModel.setAltgrup_kod("");
                }

                if (_altKategoriView3 != null) {
                    viewModel.setAltgrup2(_altKategoriView3.getAltgrup2_adi());
                    viewModel.setAltgrup2_kod(_altKategoriView3.getAltgrup2_kod());
                } else {
                    viewModel.setAltgrup2("");
                    viewModel.setAltgrup2_kod("");
                }

                if (cariHesap != null)
                    viewModel.setCari_recno(cariHesap.getCari_recno());
                else
                    viewModel.setCari_recno(0);

                viewModel.setList(_list);
                Api2Result apiResult = stokRepo.kategori_guncelle(viewModel);
                if (apiResult != null) {
                    if (apiResult.getStatus().equals("success")) {

                        new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("STOK REYON TANIMLAMA")
                                .setContentText("Kayıt Tamamlandı")
                                .setConfirmText("Tamam")
                                .showCancelButton(false)
                                .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sweetAlertDialog) {
                                        Intent intent = getIntent();
                                        activity.finish();
                                        startActivity(intent);
                                        sweetAlertDialog.cancel();


                                    }
                                })
                                .show();


                    } else {
                        new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("STOK REYON TANIMLAMA")
                                .setContentText(apiResult.getMessage())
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

                }


            }
        });

        btnCariEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<CARI_HESAPLAR> _cariList = cariRepo.getCariListesiByCariUnvan("", "");
                final List<CARI_HESAPLAR>[] cariHesaplars = new List[]{new ArrayList<>()};

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                CariListesiAdapter adaptor = new CariListesiAdapter(activity, _cariList, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        CARI_HESAPLAR _views = null;
                        if (cariHesaplars[0].size() != 0) {
                            _views = cariHesaplars[0].get(i);
                        } else {
                            _views = _cariList.get(i);
                        }
                        cariHesap = _views;
                        txtCari.setText(_views.getCari_unvan1());
                        dialog.dismiss();

                    }
                });

                txtaramas.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {


                        String arama = txtaramas.getText().toString();
                        if (HelpersRepository.isEmptyString(txtaramas.getText().toString())) {
                            CariListesiAdapter adaptor = new CariListesiAdapter(activity, _cariList, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            cariHesaplars[0] = new ArrayList<>();
                            return;
                        }

                        cariHesaplars[0] = new ArrayList<>();
                        for (CARI_HESAPLAR ss :
                                _cariList) {

                            if ((ss.getCari_unvan1().toUpperCase())
                                    .contains(txtaramas.getText().toString().toUpperCase())) {
                                cariHesaplars[0].add(ss);
                            }

                        }

                        CariListesiAdapter adaptor = new CariListesiAdapter(activity, cariHesaplars[0], context);
                        exampleRecyclerView2.setAdapter(adaptor);
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtaramas.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtaramas, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer.getYetki() == 2) {
            btnCariEkle.setVisibility(View.GONE);
            txtCari.setVisibility(View.GONE);
        }

        txtArama.requestFocus();

        StokReyonTanimlaAdapter adaptor = new StokReyonTanimlaAdapter(activity, _list, context, false, false, false);
        exampleRecyclerView.setAdapter(adaptor);
        adaptor.notifyDataSetChanged();

    }

    public static void sendData(String resultData) {
        String aramaTip = "b";
        if (chkIceren.isChecked())
            aramaTip = "i";
        List<StokEksikListesiView> search = proRepo.getStokEksikArama(resultData, aramaTip);

        if (search.size() == 1) {
            for (StokEksikListesiView ss :
                    search) {
                _list.add(0, ss);
            }

            StokReyonTanimlaAdapter adaptor = new StokReyonTanimlaAdapter(activity, _list, context, false, false, false);
            exampleRecyclerView.setAdapter(adaptor);
            adaptor.notifyDataSetChanged();
            txtArama.setText("");
            btnOkut.performClick();

        } else {
            Toast.makeText(activity, "Bulunamadı!", Toast.LENGTH_SHORT).show();
        }


    }

    public static void sendDataV2(String resultData) {
        String aramaTip = "b";
        if (chkIceren.isChecked())
            aramaTip = "i";
        List<StokEksikListesiView> search = proRepo.getStokEksikArama(resultData, aramaTip);

        if (search.size() == 1) {
            for (StokEksikListesiView ss :
                    search) {
                _list.add(0, ss);
            }

            StokReyonTanimlaAdapter adaptor = new StokReyonTanimlaAdapter(activity, _list, context, false, false, false);
            exampleRecyclerView.setAdapter(adaptor);
            adaptor.notifyDataSetChanged();
            txtArama.setText("");

        } else {
            Toast.makeText(activity, "Bulunamadı!", Toast.LENGTH_SHORT).show();
        }


    }

    public static void sendData(List<StokEksikListesiView> model) {
        if(_list==null)
            _list   =new ArrayList<>();

        _list.addAll(model);


    }
}