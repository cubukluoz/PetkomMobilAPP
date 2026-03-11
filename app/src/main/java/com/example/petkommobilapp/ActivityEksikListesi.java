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
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import com.example.petkommobilapp.ADAPTER.EksikListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter;
import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class
ActivityEksikListesi extends AppCompatActivity {

    static Button btnOkut, btnAra, btnKaydet;
    EditText txtAramas;
    static StokEksikRepository proRepo;
    static Activity activity;
    static Context context;
    private static ListView exampleRecyclerView;
    private static List<StokEksikListesiView> _list;
    boolean isKayit;
    static CheckBox chkIceren;

    @Override
    public void onBackPressed() {
        if (_list.size() == 0) {
            super.onBackPressed();
            super.onBackPressed();
            Intent intent = new Intent(activity, MainActivity.class);
            startActivity(intent);
        } else {
            new SweetAlertDialog(this, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Dikkat!")
                    .setContentText("Sayfadan ayrılıyorsunuz\n yaptığınız işlemler kaybolacaktır.?")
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
                            ActivityEksikListesi.super.onBackPressed();
                        }
                    })
                    .show();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eksik_listesi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        proRepo = new StokEksikRepository();
        activity = this;
        context = getApplicationContext();
        _list = new ArrayList<>();

        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        btnOkut = (Button) findViewById(R.id.btnBarkodOku);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtAramas = (EditText) findViewById(R.id.txtArama);
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (_list.size() == 0) {
                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Eksikler")
                            .setContentText("Herhangi bir ürün eklemediniz.")
                            .setConfirmText("Tamam")
                            .showCancelButton(false)
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                }
                            })
                            .show();

                    return;
                }
                List<RENKLER> renkRemoveList = new ArrayList<>();
                for (StokEksikListesiView ss :
                        _list) {
                    if (HelpersRepository.isEmptyString(ss.getBirim()))
                        ss.setBirim("Adet");
                    renkRemoveList = new ArrayList<>();
                    if (ss.getRenkList() != null)
                        for (RENKLER rr :
                                ss.getRenkList()) {

                            if (rr.getMiktar() == 0) {
                                renkRemoveList.add(rr);
                                continue;
                            }
                            if (HelpersRepository.isEmptyString(rr.getBirim()))
                                rr.setBirim("Adet");

                            rr.setStok_id(ss.getStok_recno());
                        }

                    ss.getRenkList().removeAll(renkRemoveList);


                }

                String json = new Gson().toJson(_list);
                ApiResult apiResult = proRepo.setStokEksik(_list);
                if (apiResult != null) {
                    if (apiResult.isSuccess()) {

                        new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("Eksikler")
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
                                .setTitleText("Eksikler")
                                .setContentText(apiResult.getErrorMessage())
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

        btnOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityEksikListesi";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (txtAramas.getText() == null) {
                    Toast.makeText(ActivityEksikListesi.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }


                //ProgressDialog progressDialog = new ProgressDialog(ActivityEksikListesi.this);
                //progressDialog.setMessage("Devam eden işleminiz bulunmaktadır. Lütfen bekleyiniz..");
                //progressDialog.show();
                String aramaTip = "b";
                if (chkIceren.isChecked())
                    aramaTip = "i";
                final List<StokEksikListesiView>[] search2 = new List[]{new ArrayList<>()};
                final List<StokEksikListesiView>[] search3 = new List[]{new ArrayList<>()};
                final List<StokEksikListesiView>[] search = new List[]{proRepo.getStokEksikArama(txtAramas.getText().toString(), aramaTip)};
                search3[0] = search[0];
                //progressDialog.hide();

                if (search[0] == null) {
                    Toast.makeText(ActivityEksikListesi.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (search[0].size() == 1) {

                    final Dialog dialog = new Dialog(activity);
                    dialog.setContentView(R.layout.custom_dailog_miktar);

                    // custom dialog elemanlarını tanımla - text, image ve button
                    Button btnKaydet = (Button) dialog.findViewById(R.id.btnKaydet);
                    Button btnIptal = (Button) dialog.findViewById(R.id.btnVazgec);
                    EditText txtMiktar = (EditText) dialog.findViewById(R.id.txtMiktar);
                    EditText txtAciklama = (EditText) dialog.findViewById(R.id.txtAciklama);
                    TextView txtKoliMiktari = (TextView) dialog.findViewById(R.id.txtKoliMiktari);


                    for (StokEksikListesiView ss :
                            search[0]) {
                        if (ss.getMiktar() == 0)
                            ss.setMiktar(1);
                        txtMiktar.setText(String.valueOf(ss.getMiktar()));
                        txtAciklama.setText(ss.getAciklama());
                        txtKoliMiktari.setText(String.valueOf(ss.getStok_birim2_mik()));
                    }

                    btnKaydet.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {


                            String _stokMiktar = txtMiktar.getText().toString();

                            if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                txtMiktar.setError("Miktar giriniz");
                                return;
                            }

                            int Miktar = 1;
                            if (txtMiktar.getText() != null)
                                Miktar = Integer.parseInt(_stokMiktar);

                            for (StokEksikListesiView ss :
                                    search[0]) {
                                ss.setAciklama(txtAciklama.getText().toString());
                                ss.setMiktar(Miktar);


                                if (ss.getCari_recno() == 0) {
                                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                            .setTitleText("Dikkat!")
                                            .setContentText("Yöneticinize danışın! \n Israr etmeyiniz...")
                                            .setCancelText("Tamam")
                                            .showCancelButton(true)
                                            .hideConfirmButton()
                                            .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                                @Override
                                                public void onClick(SweetAlertDialog sDialog) {
                                                    sDialog.cancel();
                                                }
                                            })
                                            .show();
                                }

                                for (StokEksikListesiView aa :
                                        _list) {
                                    if (aa.getStok_recno() == ss.getStok_recno()) {
                                        Toast.makeText(ActivityEksikListesi.this, ss.getStok_cinsi1() + " adlı stok daha önce eklenmiş.", Toast.LENGTH_SHORT).show();
                                        return;
                                    }
                                }


                                if (ss.getToplam_miktar() > 0) {

                                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                            .setTitleText("Dikkat!")
                                            .setContentText("Daha önce " + String.valueOf(ss.getToplam_miktar()) + " adet eklemişsiniz\n yinede eklemek ister misiniz?")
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
                                                    _list.add(0, ss);

                                                    EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, true, true, false);
                                                    exampleRecyclerView.setAdapter(adaptor);
                                                    dialog.dismiss();

                                                }
                                            })
                                            .show();

                                } else {

                                    _list.add(0, ss);

                                    EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, true, true, false);
                                    exampleRecyclerView.setAdapter(adaptor);
                                    dialog.dismiss();

                                }
                            }

                            txtAramas.setText("");

                        }
                    });
                    // iptal butonunun tıklanma olayları
                    btnIptal.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });
                    btnKaydet.performClick();
                    /*dialog.show();
                    dialog.dismiss();*/
                } else if (search[0].size() > 1) {

                    final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                    dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                    Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                    Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                    EditText txtArama = (EditText) dialog.findViewById(R.id.txtAramad);
                    btnTamam.setVisibility(View.VISIBLE);
                    ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                    final StokListesiAdapter[] adaptor = {new StokListesiAdapter(activity, search[0], context, false, false)};
                    exampleRecyclerView2.setAdapter(adaptor[0]);

                    btnKapat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });

                    exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                            StokEksikListesiView _views = search[0].get(i);

                            if (_views.isSelected()) {
                                _views.setSelected(false);
                            } else {
                                _views.setSelected(true);
                            }

                            adaptor[0].notifyDataSetChanged();

                        }
                    });

                    btnTamam.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            boolean varmi = false;
                            for (StokEksikListesiView ss :
                                    search[0]) {
                                if (ss.isSelected()) {

                                    for (StokEksikListesiView aa :
                                            _list) {
                                        if (aa.getStok_recno() == ss.getStok_recno()) {
                                            varmi = true;
                                        }
                                    }

                                    if (varmi) {
                                        varmi = false;
                                        Toast.makeText(ActivityEksikListesi.this, ss.getStok_cinsi1() + " adlı stok daha önce eklenmiş.", Toast.LENGTH_SHORT).show();
                                        continue;
                                    }

                                    if (ss.getToplam_miktar() > 0) {

                                        new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                                .setTitleText("Dikkat!")
                                                .setContentText("Daha önce " + String.valueOf(ss.getToplam_miktar()) + " adet eklemişsiniz\n yinede eklemek ister misiniz? \n" + ss.getAciklama())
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
                                                        _list.add(0, ss);
                                                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, true, true, false);
                                                        exampleRecyclerView.setAdapter(adaptor);
                                                    }
                                                })
                                                .show();

                                    } else {

                                        ss.setMiktar(1);
                                        _list.add(0, ss);
                                    }


                                }
                            }

                            dialog.dismiss();
                            EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, true, true, false);
                            exampleRecyclerView.setAdapter(adaptor);
                            txtAramas.setText("");
                        }
                    });


                    txtArama.addTextChangedListener(new TextWatcher() {
                        @Override
                        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                        }

                        @Override
                        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                            if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                                search[0] = search3[0];
                                adaptor[0] = new StokListesiAdapter(activity, search[0], context, false, false);
                                exampleRecyclerView2.setAdapter(adaptor[0]);
                                search2[0] = new ArrayList<>();
                                return;
                            }

                            search2[0] = new ArrayList<>();
                            search2[0] = search[0];

                            search[0] = new ArrayList<>();
                            for (StokEksikListesiView ss :
                                    search2[0]) {

                                if ((ss.getStok_kod().toUpperCase())
                                        .contains(txtArama.getText().toString().toUpperCase())) {
                                    search[0].add(ss);
                                }

                            }

                            adaptor[0] = new StokListesiAdapter(activity, search[0], context, false, false);
                            exampleRecyclerView2.setAdapter(adaptor[0]);

                        }

                        @Override
                        public void afterTextChanged(Editable editable) {

                        }
                    });

                    dialog.show();
                }

            }
        });


        txtAramas.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtAramas.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            btnAra.performClick();
                            txtAramas.setText("");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtAramas.requestFocus();
    }


    public static void sendData(String resultData) {

        StokEksikListesiView result = proRepo.getStokEksikBarkod(resultData);
        if (result != null) {

            final Dialog dialog = new Dialog(activity);
            dialog.setContentView(R.layout.custom_dailog_miktar);


            Button btnKaydet = (Button) dialog.findViewById(R.id.btnKaydet);
            Button btnIptal = (Button) dialog.findViewById(R.id.btnVazgec);
            EditText txtMiktar = (EditText) dialog.findViewById(R.id.txtMiktar);
            EditText txtAciklama = (EditText) dialog.findViewById(R.id.txtAciklama);


            txtMiktar.setText(String.valueOf(result.getMiktar()));
            txtAciklama.setText(result.getAciklama());

            btnKaydet.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                    String _stokMiktar = txtMiktar.getText().toString();
                    if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                        txtMiktar.setError("Miktar giriniz");
                        return;
                    }

                    int Miktar = 1;
                    if (txtMiktar.getText() != null)
                        Miktar = Integer.parseInt(_stokMiktar);

                    result.setAciklama(txtAciklama.getText().toString());
                    result.setMiktar(Miktar);


                    if (result.getCari_recno() == 0) {

                        new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                .setTitleText("Dikkat!")
                                .setContentText("Yöneticinize danışın! \n Israr etmeyiniz...")
                                .setCancelText("Tamam")
                                .showCancelButton(true)
                                .hideConfirmButton()
                                .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sDialog) {
                                        sDialog.cancel();
                                    }
                                })
                                .show();
                        return;
                    }

             /*       Kullanicilar _plasiyer = HelpersRepository.isLogin();
                    if (_plasiyer.getYetki() == 1) {
                        new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                .setTitleText("Dikkat!")
                                .setContentText("Eksik listesinde cari bilgisi tanım değildir!\n Tanımlamak için stok kartına girmek ister misiniz?")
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

                                        Intent intent = new Intent(activity, ActivityStok.class);
                                        FragmentStok.ARG_PARAM3 = "FATURA";
                                        activity.startActivity(intent);
                                        dialog.dismiss();
                                        btnOkut.callOnClick();
                                    }
                                })
                                .show();
                    } else {
                        new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                .setTitleText("Dikkat!")
                                .setContentText("Yöneticinize danışın! \n Israr etmeyiniz...")
                                .setCancelText("Tamam")
                                .showCancelButton(true)
                                .hideConfirmButton()
                                .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sDialog) {
                                        sDialog.cancel();
                                    }
                                })
                                .show();
                    }*/

                    if (result.getToplam_miktar() > 0) {

                        new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                .setTitleText("Dikkat!")
                                .setContentText("Daha önce " + String.valueOf(result.getToplam_miktar()) + " adet eklemişsiniz\n yinede eklemek ister misiniz?")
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

                                        boolean varmi = false;
                                        for (StokEksikListesiView aa :
                                                _list) {
                                            if (aa.getStok_recno() == result.getStok_recno()) {
                                                varmi = true;
                                            }
                                        }

                                        if (varmi) {
                                            varmi = false;
                                            Toast.makeText(activity, result.getStok_cinsi1() + " adlı stok daha önce eklenmiş.", Toast.LENGTH_SHORT).show();
                                            dialog.dismiss();
                                            return;
                                        }

                                        _list.add(0, result);

                                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, true, true, false);
                                        exampleRecyclerView.setAdapter(adaptor);
                                        dialog.dismiss();
                                        btnOkut.callOnClick();
                                    }
                                })
                                .show();

                    } else {

                        boolean varmi = false;
                        for (StokEksikListesiView aa :
                                _list) {
                            if (aa.getStok_recno() == result.getStok_recno()) {
                                varmi = true;
                            }
                        }

                        if (varmi) {
                            varmi = false;
                            Toast.makeText(activity, result.getStok_cinsi1() + " adlı stok daha önce eklenmiş.", Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                            return;
                        }

                        if (result.getMiktar() == 0)
                            result.setMiktar(1);
                        _list.add(0, result);

                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, true, true, false);
                        exampleRecyclerView.setAdapter(adaptor);
                        dialog.dismiss();
                        btnOkut.callOnClick();
                    }


                }
            });

            btnIptal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dialog.dismiss();
                    btnOkut.callOnClick();
                }
            });

            btnKaydet.performClick();

            //dialog.show();

        }

    }
}