package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.EksikListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityTopluStokSilme extends AppCompatActivity {
    static CheckBox chkIceren;
    static Button btnAra, btnTopluSil;
    static EditText txtArama;
    static Activity activity;
    static Context context;
    static StokEksikRepository proRepo;
    static StokRepository stokRepo;
    private static List<StokEksikListesiView> _list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toplu_stok_silme);


        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        activity = this;
        context = getApplicationContext();
        proRepo = new StokEksikRepository();
        stokRepo = new StokRepository();
        _list = new ArrayList<>();
        btnAra = (Button) findViewById(R.id.btnAra);
        btnTopluSil = (Button) findViewById(R.id.btnTopluSil);
        txtArama = (EditText) findViewById(R.id.txtArama);
        final ListView exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);

        txtArama.requestFocus();
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

        txtArama.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            btnAra.performClick();
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtArama.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            btnAra.performClick();
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });


        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                    Toast.makeText(ActivityTopluStokSilme.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }

                String arama_tip="b";
                if (chkIceren.isChecked())
                        arama_tip="i";

                List<StokEksikListesiView> search = proRepo.getStokEksikArama(txtArama.getText().toString(),arama_tip);

                if (search.size() == 1) {
                    for (StokEksikListesiView ss :
                            search) {
                        _list.add(ss);
                    }

                    EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false,false);
                    exampleRecyclerView.setAdapter(adaptor);
                    adaptor.notifyDataSetChanged();
                    txtArama.setText("");
                    return;
                }

                if (search == null) {
                    Toast.makeText(ActivityTopluStokSilme.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (search.size() == 0) {
                    Toast.makeText(ActivityTopluStokSilme.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumunuSec);
                btnTamam.setVisibility(View.VISIBLE);
                btnTumunuSec.setVisibility(view.VISIBLE);
                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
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
                                _list.add(ss);
                            }
                        }

                        dialog.dismiss();
                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false,false);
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


        btnTopluSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Seçilen stok kartları kalıcı olarak silenecektir.Silmek istediğinizden emin misiniz?")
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

                                List<String> _stokRecno = new ArrayList<>();
                                for (StokEksikListesiView ss :
                                        _list) {
                                    _stokRecno.add(String.valueOf(ss.getStok_recno()));
                                }
                                Api2Result result = stokRepo.deleteStokAll(_stokRecno);
                                if (result != null) {
                                    if (result.getStatus().equals("success")) {
                                        Toast.makeText(ActivityTopluStokSilme.this, "Başarılı", Toast.LENGTH_SHORT).show();
                                        Intent intent = getIntent();
                                        activity.finish();
                                        startActivity(intent);
                                    } else {
                                        Toast.makeText(ActivityTopluStokSilme.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                }


                            }
                        })
                        .show();


            }
        });
    }
}