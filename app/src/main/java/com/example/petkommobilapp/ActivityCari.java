package com.example.petkommobilapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.PETKOM_CARI;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityCari extends AppCompatActivity {

    static EditText txtOzelKod, txtEmail, startDate, endDate, txtNot, txtAciklama, txtLink, txtAylikOdeme, txtKredi, txtKapora, txtCariKod, txtArama, txtCariUnvan, txtCariUnvan2, txtTelefon, txtVergiDairesi, txtVergiNo, txtSahisAd, txtSahisSoyad, txtTcNo, txtAdres, txtCadde, txtSokak, txtMahalle, txtBinaNo, txtKapiNo, txtil, txtilce;
    static Button btnSil, btnAra, btnKaydet, btnTemizle;
    static TextView txtCariRecno, txtPetkomCariId;
    static CheckBox chkBaslayan;
    static RadioButton rdAlici, rdSatici;
    CariRepository cariRepo;
    static Activity activity;
    static Context context;

    DatePickerDialog datePickerDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cari);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        cariRepo = new CariRepository();
        activity = this;
        context = getApplicationContext();

        rdAlici = (RadioButton) findViewById(R.id.radioButton);
        rdSatici = (RadioButton) findViewById(R.id.radioButton2);
        txtCariKod = (EditText) findViewById(R.id.txtCariKod);
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtCariUnvan = (EditText) findViewById(R.id.txtCariUnvan);
        txtCariUnvan2 = (EditText) findViewById(R.id.txtCariUnvan2);
        txtTelefon = (EditText) findViewById(R.id.txtTelefon);
        txtVergiDairesi = (EditText) findViewById(R.id.txtVergiDairesi);
        txtVergiNo = (EditText) findViewById(R.id.txtVergiNo);
        txtSahisAd = (EditText) findViewById(R.id.txtSahisAd);
        txtSahisSoyad = (EditText) findViewById(R.id.txtSahisSoyad);
        txtTcNo = (EditText) findViewById(R.id.txtTcNo);
        txtAdres = (EditText) findViewById(R.id.txtAdres);
        txtCadde = (EditText) findViewById(R.id.txtCadde);
        txtSokak = (EditText) findViewById(R.id.txtSokak);
        txtMahalle = (EditText) findViewById(R.id.txtMahalle);
        txtBinaNo = (EditText) findViewById(R.id.txtBinaNo);
        txtKapiNo = (EditText) findViewById(R.id.txtKapiNo);
        txtil = (EditText) findViewById(R.id.txtIl);
        txtilce = (EditText) findViewById(R.id.txtIlce);
        txtKapora = (EditText) findViewById(R.id.txtKapora);
        txtKredi = (EditText) findViewById(R.id.txtKredi);
        txtAylikOdeme = (EditText) findViewById(R.id.txtAylikOdeme);
        txtLink = (EditText) findViewById(R.id.txtLink);
        txtAciklama = (EditText) findViewById(R.id.txtAciklama);
        txtNot = (EditText) findViewById(R.id.txtNot);
        startDate = (EditText) findViewById(R.id.txtBasTarih);
        endDate = (EditText) findViewById(R.id.txtBitTarih);
        txtEmail = (EditText) findViewById(R.id.txtEmailAdresi);
        txtOzelKod = (EditText) findViewById(R.id.txtOzelKod);


        txtCariRecno = (TextView) findViewById(R.id.txtCariRecno);
        txtPetkomCariId = (TextView) findViewById(R.id.txtPetkomCariId);


        btnTemizle = (Button) findViewById(R.id.btnTemizle);
        btnSil = (Button) findViewById(R.id.btnSil);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);

        Api2Result cariKodResult = cariRepo.getCariSonKod();
        if (cariKodResult != null) {
            txtCariKod.setText(cariKodResult.getCari_kod());
        }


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


                List<CARI_HESAPLAR> _carilist = cariRepo.getCariListesiByCariUnvan(txtArama.getText().toString(), "");
                final List<CARI_HESAPLAR>[] cariHesaplars = new List[]{new ArrayList<>()};

                if (_carilist == null) {
                    Toast.makeText(ActivityCari.this, "Cari bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (_carilist.size() == 0) {
                    Toast.makeText(ActivityCari.this, "Cari bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtarama = (EditText) dialog.findViewById(R.id.txtAramad);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                CariListesiAdapter adaptor = new CariListesiAdapter(activity, _carilist, context);
                exampleRecyclerView2.setAdapter(adaptor);


                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                        CARI_HESAPLAR _views = _carilist.get(i);
//                        loadData(_views);

                        CARI_HESAPLAR _views = null;
                        if (cariHesaplars[0].size() != 0) {
                            _views = cariHesaplars[0].get(i);
                        } else {
                            _views = _carilist.get(i);
                        }

                        loadData(_views);
                        dialog.dismiss();
                    }
                });

                txtarama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                        if (!HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                            CariListesiAdapter adaptor = new CariListesiAdapter(activity, _carilist, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            cariHesaplars[0] = new ArrayList<>();
                            return;
                        }

                        cariHesaplars[0] = new ArrayList<>();
                        for (CARI_HESAPLAR ss :
                                _carilist) {

                            if ((ss.getCari_unvan1().toUpperCase())
                                    .contains(txtarama.getText().toString().toUpperCase())) {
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


                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtarama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtarama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();

            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (HelpersRepository.isEmptyString(txtCariUnvan.getText().toString())) {
                    txtCariUnvan.setError("Cari Ünvan Giriniz...");
                    return;
                }


                CARI_HESAPLAR cariler = formData();
                Gson gson = new Gson();
                String json = gson.toJson(cariler);
                Api2Result result = cariRepo.postCari(cariler);
                if (result == null) {
                    Toast.makeText(ActivityCari.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (result.getStatus().equals("success")) {
                    Toast.makeText(ActivityCari.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                    Intent intent = getIntent();
                    finish();
                    startActivity(intent);
                    return;
                }
                Toast.makeText(ActivityCari.this, result.getMessage(), Toast.LENGTH_SHORT).show();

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
                                if (!HelpersRepository.isEmptyString(txtCariRecno.getText().toString()))
                                    stok_recno = Integer.valueOf(txtCariRecno.getText().toString());

                                Api2Result result = cariRepo.remove(stok_recno);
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

        endDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                endDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityCari.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                String days = "";
                                if (String.valueOf(day).length() < 2) {
                                    days = "0" + String.valueOf(day);
                                } else {
                                    days = String.valueOf(day);
                                }

                                String months = "";
                                month = month + 1;
                                if (String.valueOf(month).length() < 2) {
                                    months = "0" + String.valueOf(month);
                                } else {
                                    months = String.valueOf(month);
                                }

                                endDate.setText(days + "." + months + "." + year);
                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });

        startDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityCari.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                String days = "";
                                if (String.valueOf(day).length() < 2) {
                                    days = "0" + String.valueOf(day);
                                } else {
                                    days = String.valueOf(day);
                                }

                                String months = "";
                                month = month + 1;
                                if (String.valueOf(month).length() < 2) {
                                    months = "0" + String.valueOf(month);
                                } else {
                                    months = String.valueOf(month);
                                }

                                startDate.setText(days + "." + months + "." + year);

                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });

        txtLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(txtLink.getText().toString()));
                startActivity(browserIntent);
            }
        });

    }

    public static void loadData(CARI_HESAPLAR cari) {

        txtCariKod.setText(cari.getCari_kod());
        txtCariUnvan.setText(cari.getCari_unvan1());
        txtCariUnvan2.setText(cari.getCari_unvan2());
        txtTelefon.setText(cari.getCari_tel1());
        txtVergiDairesi.setText(cari.getCari_vdaire_adi());
        txtVergiNo.setText(cari.getCari_vergikimlikno());
        txtSahisSoyad.setText(cari.getCari_sahis_soyadi());
        txtSahisAd.setText(cari.getCari_sahis_adi());
        txtTcNo.setText(cari.getCari_tcno());
        txtAdres.setText(cari.getCari_adres1());
        txtCadde.setText(cari.getCari_cadde());
        txtSokak.setText(cari.getCari_sokak());
        txtMahalle.setText(cari.getCari_mahalle());
        txtBinaNo.setText(cari.getCari_bina_no());
        txtKapiNo.setText(cari.getCari_kapi_no());
        txtil.setText(cari.getCari_il());
        txtilce.setText(cari.getCari_ilce());
        txtCariRecno.setText(String.valueOf(cari.getCari_recno()));
        txtEmail.setText(cari.getCari_email());
        txtOzelKod.setText(cari.getCari_ozelkod1());
        if (cari.getPetkom_cari() != null) {
            txtLink.setText(cari.getPetkom_cari().getLink());
            txtAciklama.setText(cari.getPetkom_cari().getAciklama());
            txtNot.setText(cari.getPetkom_cari().getNot());
            txtKapora.setText(String.valueOf(cari.getPetkom_cari().getKapora()));
            txtKredi.setText(String.valueOf(cari.getPetkom_cari().getKredi_tutari()));
            txtAylikOdeme.setText(String.valueOf(cari.getPetkom_cari().getAylik_odeme_tutari()));
            txtPetkomCariId.setText(String.valueOf(cari.getPetkom_cari().getId()));
            if (cari.petkom_cari.isAlici())
                rdAlici.setChecked(true);

            if (cari.petkom_cari.isSatici())
                rdSatici.setChecked(true);


            if (!HelpersRepository.isEmptyString(cari.getPetkom_cari().getBaslangic_tarih())) {
                String[] basTarih = cari.getPetkom_cari().getBaslangic_tarih().split("T");
                String[] basTarih1 = basTarih[0].split("\\-");
                startDate.setText(basTarih1[2] + "." + basTarih1[1] + "." + basTarih1[0]);
            }

            if (!HelpersRepository.isEmptyString(cari.getPetkom_cari().getBitis_tarih())) {
                String[] bitTarih = cari.getPetkom_cari().getBitis_tarih().split("T");
                String[] bitTarih1 = bitTarih[0].split("\\-");
                endDate.setText(bitTarih1[2] + "." + bitTarih1[1] + "." + bitTarih1[0]);
            }

        }


    }

    public static CARI_HESAPLAR formData() {
        CARI_HESAPLAR cari = new CARI_HESAPLAR();


        if (!HelpersRepository.isEmptyString(txtCariRecno.getText().toString())) {
            cari.setCari_recno(Integer.valueOf(txtCariRecno.getText().toString()));
        }


        cari.setCari_gizle(false);
        cari.setCari_kilitli(false);
        cari.setCari_mobil_uyar(false);
        cari.setCari_not_gel(false);
        cari.setCari_efatura(false);
        cari.setCari_earsiv(false);
        cari.setCari_iade_sure(0);
        cari.setCari_net_ekstre(false);
        cari.setCari_rapor(false);
        cari.setCari_degisti(false);
        cari.setCari_iade(false);
        cari.setCari_sec(false);
        cari.setCari_no_puan(false);
        cari.setCari_yeterli_bakiye(false);
        cari.setCari_kullanici("");
        cari.setCari_kulkod("");
        cari.setCari_degisim_tarihi(null);
        cari.setCari_acma_tarihi(null);
        cari.setCari_dogum_tarihi(null);
        cari.setCari_dogum_tarihi3("");
        cari.setCari_kod(txtCariKod.getText().toString());
        cari.setCari_unvan1(txtCariUnvan.getText().toString());
        cari.setCari_unvan2(txtCariUnvan2.getText().toString());
        cari.setCari_sahis_adi(txtSahisAd.getText().toString());
        cari.setCari_sahis_soyadi(txtSahisSoyad.getText().toString());
        cari.setCari_fatura_acik("");
        cari.setCari_doviz_cinsi("TL");
        cari.setCari_resim("");
        cari.setCari_iskonto(0);
        cari.setCari_maxborc(0);
        cari.setCari_minborc(0);
        cari.setCari_konum_x("");
        cari.setCari_konum_y("");
        cari.setCari_vdaire_adi(txtVergiDairesi.getText().toString());
        cari.setCari_sicil_no("");
        cari.setCari_vergikimlikno(txtVergiNo.getText().toString());
        cari.setCari_opsiyon_gun(0);
        cari.setCari_ana_cari_kodu("");
        cari.setCari_sektor("");
        cari.setCari_bolge("");
        cari.setCari_grup("");
        cari.setCari_temsilci("");
        cari.setCari_email(txtEmail.getText().toString());
        cari.setCari_ceptel("");
        cari.setCari_depokodu("");
        cari.setCari_fiyno(1);
        cari.setCari_adres1(txtAdres.getText().toString());
        cari.setCari_adres2("");
        cari.setCari_mahalle(txtMahalle.getText().toString());
        cari.setCari_cadde(txtCadde.getText().toString());
        cari.setCari_sokak(txtSokak.getText().toString());
        cari.setCari_bina_no(txtBinaNo.getText().toString());
        cari.setCari_kapi_no(txtKapiNo.getText().toString());
        cari.setCari_fatura_adresi("");
        cari.setCari_web("");
        cari.setCari_il(txtil.getText().toString());
        cari.setCari_ilce(txtilce.getText().toString());
        cari.setCari_tel1(txtTelefon.getText().toString());
        cari.setCari_tel2("");
        cari.setCari_tel3("");
        cari.setCari_tel4("");
        cari.setCari_tel1_1("");
        cari.setCari_tel2_1("");
        cari.setCari_tel3_1("");
        cari.setCari_fax("");
        cari.setCari_ozelkod1(txtOzelKod.getText().toString());
        cari.setCari_ozelkod2("");
        cari.setCari_ozelkod3("");
        cari.setCari_ozelkod4("");
        cari.setCari_kart_tipi("");
        cari.setCari_plasiyerkodu("");
        cari.setCari_plasiyeradi("");
        cari.setCari_manyetik(txtTelefon.getText().toString());
        cari.setCari_kredi(0);
        cari.setCari_bakiye(0);
        cari.setCari_borc(0);
        cari.setCari_alacak(0);
        cari.setCari_tcno(txtTcNo.getText().toString());
        cari.setCari_not("");

        cari.petkom_cari = new PETKOM_CARI();
        if (!HelpersRepository.isEmptyString(txtCariRecno.getText().toString())) {
            cari.petkom_cari.setPetkom_cari_id(Integer.valueOf(txtCariRecno.getText().toString()));
        }

        if (!HelpersRepository.isEmptyString(txtKapora.getText().toString()) && !txtKapora.getText().toString().equals("null")) {
            cari.petkom_cari.setKapora(Double.valueOf(txtKapora.getText().toString()));
        }

        if (!HelpersRepository.isEmptyString(txtKredi.getText().toString()) && !txtKredi.getText().toString().equals("null")) {
            cari.petkom_cari.setKredi_tutari(Double.valueOf(txtKredi.getText().toString()));
        }

        if (!HelpersRepository.isEmptyString(txtAylikOdeme.getText().toString()) && !txtAylikOdeme.getText().toString().equals("null")) {
            cari.petkom_cari.setAylik_odeme_tutari(Double.valueOf(txtAylikOdeme.getText().toString()));
        }

        if (!HelpersRepository.isEmptyString(txtPetkomCariId.getText().toString())) {
            cari.petkom_cari.setId(Integer.valueOf(txtPetkomCariId.getText().toString()));
        }

        if (!HelpersRepository.isEmptyString(startDate.getText().toString())) {
            String datStart = startDate.getText().toString();
            String[] valueStartDate = datStart.split("\\.");
            cari.petkom_cari.setBaslangic_tarih(valueStartDate[2] + "-" + valueStartDate[1] + "-" + valueStartDate[0]);


        }

        if (!HelpersRepository.isEmptyString(endDate.getText().toString())) {
            String[] valueEndDate = endDate.getText().toString().split("\\.");
            cari.petkom_cari.setBitis_tarih(valueEndDate[2] + "-" + valueEndDate[1] + "-" + valueEndDate[0]);
        }

        cari.petkom_cari.setLink(txtLink.getText().toString());
        cari.petkom_cari.setAciklama(txtAciklama.getText().toString());
        cari.petkom_cari.setNot(txtNot.getText().toString());
        cari.petkom_cari.setAlici(rdAlici.isChecked());
        cari.petkom_cari.setSatici(rdSatici.isChecked());

        return cari;
    }
}