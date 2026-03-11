package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.ADAPTER.MyArrayAdapter;
import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.BANKA_KARTLARI;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.KASA_KARTLARI;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.REPOSITORY.BankaRepository;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.KasaRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.CariBakiyeView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;
import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityTahsilatTediye extends AppCompatActivity {
    static Activity activity;
    static Context context;
    CariRepository cariRepo;
    BankaRepository bankRepo;
    KasaRepository kasaRepo;
    Button btnGeri, btnKaydet;
    static TextView txtSecilenCariUnvan, txtSecilenCariBakiye;
    EditText txtTutar, txtBelgeno;
    Dialog dialog;
    public static TahsilatTediyeView tt;
    static String[] cari = null;
    List<CARI_HESAPLAR> _cariList;
    static PetkomCariViewList petkomCariModel;
    DatabaseSqlite db;

    public static CARI_HESAPLAR cariHesap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tahsilat_tediye);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        activity = this;
        context = getApplicationContext();
        cariRepo = new CariRepository();
        bankRepo = new BankaRepository();
        kasaRepo = new KasaRepository();
        db = new DatabaseSqlite();
        btnGeri = (Button) findViewById(R.id.btnGeri);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtSecilenCariBakiye = (TextView) findViewById(R.id.txtSecilenCariBakiye);
        txtSecilenCariUnvan = (TextView) findViewById(R.id.txtSecilenCariUnvan);
        txtTutar = (EditText) findViewById(R.id.txtTutar);
        txtBelgeno = (EditText) findViewById(R.id.txtBelgeNo);

        EditText txtArama = (EditText) findViewById(R.id.txtCariAdi);
        Button btnCariSec = (Button) findViewById(R.id.btnCariSec);


        final AutoCompleteTextView tahted = findViewById(R.id.tahTedTextView);
        ArrayList<String> tahtedList = getTipList();
        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, tahtedList);
        tahted.setAdapter(adapter2);


        final AutoCompleteTextView tahbanka = findViewById(R.id.bankTextView);
        ArrayList<String> bankList = getBankaList();
        ArrayAdapter<String> adapter3 = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, bankList);
        tahbanka.setAdapter(adapter3);

        final AutoCompleteTextView tahkasa = findViewById(R.id.kasaTextView);
        ArrayList<String> kasaList = getKasaList();
        ArrayAdapter<String> adapter4 = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, kasaList);
        tahkasa.setAdapter(adapter4);

        tahkasa.setText("1~001~ANAKASA");

        tahted.setText("TAH-TAHSİLAT");

        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityTahsilatTediye.super.onBackPressed();
            }
        });


        RadioButton rd = (RadioButton) findViewById(R.id.radioButton2);
        RadioButton rd1 = (RadioButton) findViewById(R.id.radioButton);
        Calendar myCalendar = Calendar.getInstance();
        String myFormat3 = "HHmmss";
        SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());

        String belgeNo = String.valueOf("T" + sdf3.format(myCalendar.getTime()));

        txtBelgeno.setText(belgeNo);

        rd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                LinearLayout lnBanka = (LinearLayout) findViewById(R.id.lnBanka);
                LinearLayout lnKasa = (LinearLayout) findViewById(R.id.lnKasa);
                if (rd.isChecked()) {
                    lnBanka.setVisibility(View.VISIBLE);
                    lnKasa.setVisibility(View.GONE);
                }
            }
        });

        rd1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                LinearLayout lnBanka = (LinearLayout) findViewById(R.id.lnBanka);
                LinearLayout lnKasa = (LinearLayout) findViewById(R.id.lnKasa);
                if (rd1.isChecked()) {
                    lnBanka.setVisibility(View.GONE);
                    lnKasa.setVisibility(View.VISIBLE);
                }
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (cariHesap == null) {
                    Toast.makeText(ActivityTahsilatTediye.this, "Lütfen cari seçiniz...!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (HelpersRepository.isEmptyString(tahted.getText().toString())) {
                    Toast.makeText(ActivityTahsilatTediye.this, "Lütfen tip seçiniz...!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (rd.isChecked()) {
                    if (HelpersRepository.isEmptyString(tahbanka.getText().toString())) {
                        Toast.makeText(ActivityTahsilatTediye.this, "Lütfen banka seçiniz...!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                if (rd1.isChecked()) {
                    if (HelpersRepository.isEmptyString(tahkasa.getText().toString())) {
                        Toast.makeText(ActivityTahsilatTediye.this, "Lütfen kasa seçiniz...!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }

                if (HelpersRepository.isEmptyString(txtTutar.getText().toString())) {
                    Toast.makeText(ActivityTahsilatTediye.this, "Lütfen tutar giriniz...!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                Date now = new Date();
                SimpleDateFormat tarih = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
                SimpleDateFormat saat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                String formattedDate = tarih.format(now);
                String formattedtime = saat.format(now);


                TahsilatTediyeView model = new TahsilatTediyeView();
                String[] tip = tahted.getText().toString().split("-");
                model.setTip(tip[0]);
                model.setOdeme_tip(tip[1]);
                model.setAciklama(tip[1]);
                model.setBelgeno(txtBelgeno.getText().toString());
                model.setTarih(formattedDate + " " + formattedtime);
                if (rd.isChecked()) {
                    String[] bank = tahbanka.getText().toString().split("~");
                    model.setKasa_adi("");
                    model.setKasa_kodu("");
                    model.setBanka_adi(bank[1]);
                    model.setBanka_kodu(bank[1]);
                    if (model.getTip().equals("TAH")) {
                        model.setTip("KRG");
                        model.setOdeme_tip("KRG");
                        model.setAciklama("Kredi Kartı Tahsilat");
                    } else if (model.getTip().equals("TED")) {
                        model.setTip("KRC");
                        model.setOdeme_tip("KRC");
                        model.setAciklama("Kredi Kartı Tediye");
                    }
                }
                if (rd1.isChecked()) {
                    String[] kasa = tahkasa.getText().toString().split("~");
                    model.setKasa_adi(kasa[2]);
                    model.setKasa_kodu(kasa[1]);
                    model.setBanka_adi("");
                    model.setBanka_kodu("");
                }


                model.setCari_kod(cariHesap.getCari_kod());
                model.setCari_recno(Integer.valueOf(cariHesap.getCari_recno()));
                model.setCari_unvan(cariHesap.getCari_unvan1());
                model.setDepo_adi("MERKEZ");
                model.setDepo_kod("001");

                model.setKullanici_ad(_plasiyer.getKullanici());
                model.setKullanici_kod(_plasiyer.getKullanici());
                model.setPlasiyer_adi("");
                model.setPlasiyer_kod("");
                model.setTutar(Double.valueOf(txtTutar.getText().toString()));

                AYARLAR ayar = HelpersRepository.getAyarlar();
                if (HelpersRepository.internetCheck(ActivityTahsilatTediye.this)) {
                    if (!ayar.isFatOffline()) {
                        CariBakiyeView Caribakiyeview = cariRepo.getCariBakiye(model.getCari_kod());
                        String json = new Gson().toJson(model);
                        Api2Result result = kasaRepo.post(model);
                        if (result == null) {
                            Toast.makeText(ActivityTahsilatTediye.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        if (result.getStatus().equals("success")) {
                            //Toast.makeText(ActivityTahsilatTediye.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();


                            new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                    .setTitleText("")
                                    .setContentText("Kayıt Tamamlandı Yazdırma İster misiniz?")
                                    .setCancelText("Hayır")
                                    .setConfirmText("Evet")
                                    .showCancelButton(true)
                                    .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                        @Override
                                        public void onClick(SweetAlertDialog sDialog) {
                                            sDialog.cancel();
                                            cari = null;
                                            Intent intent = getIntent();
                                            finish();
                                            startActivity(intent);
                                        }
                                    })
                                    .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                        @Override
                                        public void onClick(SweetAlertDialog sweetAlertDialog) {

                                            if (!HelpersRepository.isEmptyString(result.getPdf_url())) {
                                                result.setPdf_url(result.getPdf_url().replace("\"", ""));
                                                Intent intent = new Intent(Intent.ACTION_VIEW);
                                                intent.setDataAndType(Uri.parse(result.getPdf_url()), "application/pdf");
                                                intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                                                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                                                // Check if Chrome is installed
                                                //intent.setPackage("com.android.chrome");

                                                try {
                                                    startActivity(intent);
                                                } catch (ActivityNotFoundException e) {
                                                    // If Chrome is not installed, open with available PDF viewer
                                                    intent.setPackage(null);
                                                    startActivity(intent);
                                                }
                                            }
                                            MainActivity activityMain = new MainActivity();
                                            MainActivity.tt = model;
                                            activityMain.printT();

                                        }
                                    })
                                    .show();

                            return;
                        }
                    } else {
                        DatabaseSqlite db = new DatabaseSqlite();
                        db.TahsilatTediyeInsert(getApplicationContext(), model);
                        new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("")
                                .setContentText("Locale Kayıt Tamamlandı Yazdırma İster misiniz?")
                                .setCancelText("Hayır")
                                .setConfirmText("Evet")
                                .showCancelButton(true)
                                .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sDialog) {
                                        sDialog.cancel();
                                        cari = null;
                                        Intent intent = getIntent();
                                        finish();
                                        startActivity(intent);
                                    }
                                })
                                .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sweetAlertDialog) {

                                        MainActivity activityMain = new MainActivity();
                                        Double tutar = db.GetLocalBakiye(activity, model.getCari_recno());
                                        model.setEski_bakiye(tutar + model.getTutar());
                                        model.setYeni_bakiye(tutar);


                                        MainActivity.tt = model;
                                        activityMain.printT();


                                        cari = null;
                                        Intent intent = getIntent();
                                        finish();
                                        startActivity(intent);
                                    }
                                })
                                .show();
                    }
                } else {

                    DatabaseSqlite db = new DatabaseSqlite();
                    db.TahsilatTediyeInsert(getApplicationContext(), model);
                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                            .setTitleText("")
                            .setContentText("Locale Kayıt Tamamlandı Yazdırma İster misiniz?")
                            .setCancelText("Hayır")
                            .setConfirmText("Evet")
                            .showCancelButton(true)
                            .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    sDialog.cancel();
                                    cari = null;
                                    Intent intent = getIntent();
                                    finish();
                                    startActivity(intent);
                                }
                            })
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {

                                    MainActivity activityMain = new MainActivity();
                                    Double tutar = db.GetLocalBakiye(activity, model.getCari_recno());
                                    model.setEski_bakiye(tutar + model.getTutar());
                                    model.setYeni_bakiye(tutar);

                                    MainActivity.tt = model;
                                    activityMain.printT();


                                    cari = null;
                                    Intent intent = getIntent();
                                    finish();
                                    startActivity(intent);
                                }
                            })
                            .show();
                }


            }
        });

        if (cari != null) {
            AYARLAR ayar = HelpersRepository.getAyarlar();
            if (!ayar.isFatOffline()) {
                CariBakiyeView bakiyeView = cariRepo.getCariBakiye(cari[1]);
                if (bakiyeView != null) {
                    txtSecilenCariBakiye.setText("Bakiye:" + String.valueOf(bakiyeView.getBakiye()) + " TL - " + bakiyeView.getDurum());
                    txtSecilenCariUnvan.setText(bakiyeView.getCari_unvan1().trim());
                    tahted.setText("TAH-TAHSİLAT");

                }
            } else {
                DatabaseSqlite dbCari = new DatabaseSqlite();
                List<CARI_HESAPLAR> caria = dbCari.getCariHesaplar(context, Integer.valueOf(cari[0]));
                CARI_HESAPLAR cariBakiye = dbCari.getCariHesaplarBakiye(context, Integer.valueOf(cari[0]));
                for (CARI_HESAPLAR cc :
                        caria) {
                    double toplam = cc.getCari_bakiye() + cariBakiye.getCari_bakiye();
                    txtSecilenCariBakiye.setText("Bakiye:" + String.valueOf(toplam) + " TL - ");
                    txtSecilenCariUnvan.setText(cc.getCari_unvan1().trim());
                    continue;
                }

            }

        }

        btnCariSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                AYARLAR ayar = HelpersRepository.getAyarlar();
                if (ayar.isFatOffline()) {
                    _cariList = db.getCariHesaplar(context);
                } else {
                    _cariList = cariRepo.getCariListesiByCariUnvan("", _plasiyer.getKullanici());
                    if (_cariList == null) {
                        _cariList = db.getCariHesaplar(context);
                    }
                }


                if (_cariList == null) {
                    Toast.makeText(activity, "Cari Listesi Çekilemedi", Toast.LENGTH_SHORT).show();
                    return;
                }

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

                        if (cariHesap != null) {
                            AYARLAR ayar = HelpersRepository.getAyarlar();
                            if (!ayar.isFatOffline()) {
                                CariBakiyeView bakiyeView = cariRepo.getCariBakiye(cariHesap.getCari_kod());
                                if (bakiyeView != null) {
                                    txtSecilenCariBakiye.setText("Bakiye:" + String.valueOf(bakiyeView.getBakiye()) + " TL - " + bakiyeView.getDurum());
                                    txtSecilenCariUnvan.setText(bakiyeView.getCari_unvan1().trim());
                                    tahted.setText("TAH-TAHSİLAT");

                                }
                            } else {
                                DatabaseSqlite dbCari = new DatabaseSqlite();
                                List<CARI_HESAPLAR> caria = dbCari.getCariHesaplar(context, cariHesap.getCari_recno());
                                CARI_HESAPLAR cariBakiye = dbCari.getCariHesaplarBakiye(context, cariHesap.getCari_recno());
                                for (CARI_HESAPLAR cc :
                                        caria) {
                                    double toplam = cc.getCari_bakiye() + cariBakiye.getCari_bakiye();
                                    txtSecilenCariBakiye.setText("Bakiye:" + String.valueOf(toplam) + " TL - ");
                                    txtSecilenCariUnvan.setText(cc.getCari_unvan1().trim());
                                    continue;
                                }

                            }

                        }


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
    }

    private ArrayList<String> getCustomerList() {
        ArrayList<String> customers = new ArrayList<>();
        DatabaseSqlite db = new DatabaseSqlite();
        /*List<CARI_HESAPLAR> _cariList = cariRepo.getCariListesiByCariUnvan("");
        if (_cariList == null)
            return customers;*/
        List<CARI_HESAPLAR> _cariList = new ArrayList<>();
        AYARLAR ayar = HelpersRepository.getAyarlar();
        if (ayar.isFatOffline()) {
            _cariList = db.getCariHesaplar(context);
        } else {
            _cariList = cariRepo.getCariListesiByCariUnvan("", "");
            if (_cariList == null) {
                _cariList = db.getCariHesaplar(context);
            }
        }

        if (_cariList == null) return customers;

        for (CARI_HESAPLAR cc :
                _cariList) {
            customers.add(cc.getCari_recno() + "~" + cc.getCari_kod().trim() + "~" + cc.getCari_unvan1().trim());
        }

        return customers;
    }
    private ArrayList<String> getBankaList() {
        ArrayList<String> customers = new ArrayList<>();

        List<BANKA_KARTLARI> _cariList = bankRepo.getBankaList();
        if (_cariList == null)
            return customers;

        for (BANKA_KARTLARI cc :
                _cariList) {
            customers.add(cc.getBanka_recno() + "~" + cc.getBanka_kod().trim() + "~" + cc.getBanka_adi().trim());
        }

        return customers;
    }
    private ArrayList<String> getKasaList() {
        ArrayList<String> customers = new ArrayList<>();

        List<KASA_KARTLARI> _cariList = kasaRepo.getKasaList();
        if (_cariList == null)
            return customers;

        for (KASA_KARTLARI cc :
                _cariList) {
            customers.add(cc.getKasa_recno() + "~" + cc.getKasa_kodu().trim() + "~" + cc.getKasa_adi().trim());
        }

        return customers;
    }
    private ArrayList<String> getTipList() {
        ArrayList<String> customers = new ArrayList<>();

        customers.add("TAH-TAHSİLAT");
        customers.add("TED-TEDİYE");

        return customers;
    }

    public static void setCari(String _cari) {
        cari = _cari.split("~");

    }
}