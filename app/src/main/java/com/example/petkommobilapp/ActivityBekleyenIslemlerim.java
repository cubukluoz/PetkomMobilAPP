package com.example.petkommobilapp;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.FaturaLocalDbAdapter;
import com.example.petkommobilapp.DATA.Fatura;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.DepoRepository;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.KasaRepository;
import com.example.petkommobilapp.REPOSITORY.PluRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityBekleyenIslemlerim extends AppCompatActivity {
    Button btnVerileriTemizle, btnVerileriAl, btnVerileriGonder;
    DatabaseSqlite db;
    ListView exampleRecyclerView;
    Switch rdAktarilmayanlar;
    StokRepository stokRepo;
    CariRepository cariRepo;
    FaturaRepository fatRepo;
    PluRepository pluRepo;
    DepoRepository depoRepo;

    private static String errorMessage = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bekleyen_islemlerim);


        db = new DatabaseSqlite();
        stokRepo = new StokRepository();
        cariRepo = new CariRepository();
        fatRepo = new FaturaRepository();
        pluRepo = new PluRepository();
        depoRepo = new DepoRepository();

        TextView txtResult = findViewById(R.id.txtResult);
        rdAktarilmayanlar = (Switch) findViewById(R.id.rdAktarilmayanlar);

        btnVerileriTemizle = (Button) findViewById(R.id.btnVerileriTemizle);
        btnVerileriAl = (Button) findViewById(R.id.btnVeriAl);
        btnVerileriGonder = (Button) findViewById(R.id.btnVerileriGonder);
        Kullanicilar _plasiyer = HelpersRepository.isLogin();

        btnVerileriTemizle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                new SweetAlertDialog(ActivityBekleyenIslemlerim.this, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Verileri silmek istediğinizden emin misiniz?")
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
                                db.DeleteFaturaViewTable(getApplicationContext());
                                db.DeleteStokKartlariTable(getApplicationContext());
                                db.DeleteCariTable(getApplicationContext());
                                db.DeleteFaturaView(getApplicationContext());
                                db.DeleteTrendyolAyarTable(getApplicationContext());
                                db.DeleteTahsilatTable(getApplicationContext());
                                db.DeletePCTUSReyonTable(getApplicationContext());
                                db.DeletePCTUSUrunTable(getApplicationContext());
                                db.DeleteDepoKartTable(getApplicationContext());


                                db.CreateCariTable(getApplicationContext());
                                db.CreateFaturaViewTable(getApplicationContext());
                                db.CreateStokKartlariTable(getApplicationContext());
                                db.CreateFaturaView(getApplicationContext());
                                db.CreateTrendyolAyarTable(getApplicationContext());
                                db.CreateTahsilatTable(getApplicationContext());
                                db.CreatePCTUSReyonTable(getApplicationContext());
                                db.CreatePCTUSUrunTable(getApplicationContext());
                                db.CreatedDepoKartTable(getApplicationContext());

                                Intent intent = getIntent();
                                ActivityBekleyenIslemlerim.this.finish();
                                startActivity(intent);

                                Toast.makeText(ActivityBekleyenIslemlerim.this, "İşlem Tamamlandı", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .show();


            }
        });

        List<FaturaHareketView> _list = db.getFaturaViewListAll(getApplicationContext());
        if (_list != null) {
            List<FaturaHareketView> _list2 = db.getTahsilatTediyeViewList(getApplicationContext());
            if (_list2 != null)
                _list.addAll(_list2);
        }

        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        if (_list == null) {
            Toast.makeText(getApplicationContext(), "Hata!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (_list.size() == 0) {
            txtResult.setVisibility(View.VISIBLE);
            exampleRecyclerView.setVisibility(View.GONE);

        }
        FaturaLocalDbAdapter adaptor = new FaturaLocalDbAdapter(ActivityBekleyenIslemlerim.this, _list, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);

        rdAktarilmayanlar.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (rdAktarilmayanlar.isChecked()) {
                    List<FaturaHareketView> _list = db.getFaturaViewList(getApplicationContext());
                    if (_list != null) {
                        List<FaturaHareketView> _list2 = db.getTahsilatTediyeViewList(getApplicationContext());
                        if (_list2 != null)
                            _list.addAll(_list2);
                    }
                    if (_list.size() == 0) {
                        txtResult.setVisibility(View.VISIBLE);
                        exampleRecyclerView.setVisibility(View.GONE);
                    } else {
                        txtResult.setVisibility(View.GONE);
                        exampleRecyclerView.setVisibility(View.VISIBLE);
                    }
                    FaturaLocalDbAdapter adaptor = new FaturaLocalDbAdapter(ActivityBekleyenIslemlerim.this, _list, getApplicationContext());
                    exampleRecyclerView.setAdapter(adaptor);
                } else {
                    List<FaturaHareketView> _list = db.getFaturaViewListAll(getApplicationContext());
                    if (_list.size() == 0) {
                        txtResult.setVisibility(View.VISIBLE);
                        exampleRecyclerView.setVisibility(View.GONE);
                    } else {
                        txtResult.setVisibility(View.GONE);
                        exampleRecyclerView.setVisibility(View.VISIBLE);
                    }
                    FaturaLocalDbAdapter adaptor = new FaturaLocalDbAdapter(ActivityBekleyenIslemlerim.this, _list, getApplicationContext());
                    exampleRecyclerView.setAdapter(adaptor);
                }
            }
        });

        btnVerileriAl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (!HelpersRepository.internetCheck(ActivityBekleyenIslemlerim.this)) {
                    Toast.makeText(ActivityBekleyenIslemlerim.this, "İnternet bağlantınızı kontrol ediniz...", Toast.LENGTH_SHORT).show();
                    return;
                }

                ProgressDialog loading = Loading();
                loading.show();
                AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
                    @Override
                    protected Void doInBackground(Void... voids) {


                        try {
                           Api2Result stokQuery = stokRepo.getQuery();
                           db.insert(getApplicationContext(), stokQuery.getMessage());

                           Api2Result cariQuery = cariRepo.getQueryV2(_plasiyer.getKullanici());
                           db.insert(getApplicationContext(), cariQuery.getMessage());


                           Api2Result pluQueryReyon = pluRepo.getQueryReyon();
                           db.insert(getApplicationContext(), pluQueryReyon.getMessage());

                           Api2Result pluQueryUrun = pluRepo.getQueryUrun();
                           db.insert(getApplicationContext(), pluQueryUrun.getMessage());

                            Api2Result pluQueryDepo = depoRepo.getQuery();
                            db.insert(getApplicationContext(), pluQueryDepo.getMessage());
                        } catch (Exception e) {
                            errorMessage = e.getMessage();
                        }

                        return null;
                    }

                    @Override
                    protected void onPostExecute(Void unused) {
                        loading.hide();

                        if (HelpersRepository.isEmptyString(errorMessage))
                            Toast.makeText(ActivityBekleyenIslemlerim.this, "Tamamlandı", Toast.LENGTH_SHORT).show();
                        else {
                            new SweetAlertDialog(ActivityBekleyenIslemlerim.this, SweetAlertDialog.ERROR_TYPE)
                                    .setTitleText("Hata!")
                                    .setContentText(errorMessage)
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

                        super.onPostExecute(unused);
                    }
                };

                task.execute((Void[]) null);
            }
        });

        btnVerileriGonder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                KasaRepository kasaRepo = new KasaRepository();

                if (!HelpersRepository.internetCheck(ActivityBekleyenIslemlerim.this)) {
                    Toast.makeText(ActivityBekleyenIslemlerim.this, "İnternet bağlanıtınız kontrol ediniz.!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                List<FaturaHareketView> _hareketGonderilmeyenler = db.getFaturaViewList(getApplicationContext());
                for (FaturaHareketView ff :
                        _hareketGonderilmeyenler) {
                    Fatura _faturaModel = new Fatura();
                    List<FaturaHareketView> _hareket = db.getFaturaViewBelgeNo(getApplicationContext(), ff.getFth_belgeno());
                    for (FaturaHareketView f1 :
                            _hareket) {
                        _faturaModel = f1.getFatura(_hareket);

                        _faturaModel.setFat_tip(f1.getFth_tip());
                        _faturaModel.setFat_cari_recno(f1.getFth_cari_recno());

                        if (f1.getFth_tip().equals("TSA")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                            _faturaModel.setFat_turu("TOPTAN SATIŞ FATURASI");
                        } else if (f1.getFth_tip().equals("PSA")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                            _faturaModel.setFat_turu("PERAKENDE SATIŞ FATURASI");
                        } else if (f1.getFth_tip().equals("ALS")) {
                            ff.setFth_cikan(0);
                            ff.setFth_giren(ff.getFth_miktar());
                            _faturaModel.setFat_turu("MAL ALIM FATURASI");
                        } else if (f1.getFth_tip().equals("IMA")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                            _faturaModel.setFat_turu("ALIŞ İADE FATURASI");
                        } else if (f1.getFth_tip().equals("DCF")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                            _faturaModel.setFat_turu("DEPO GİRİŞ FİŞİ");
                        } else if (f1.getFth_tip().equals("DGF")) {
                            ff.setFth_cikan(0);
                            ff.setFth_giren(ff.getFth_miktar());
                            _faturaModel.setFat_turu("DEPO ÇIKIŞ FİŞİ");
                        } else if (f1.getFth_tip().equals("ENT")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                            _faturaModel.setFat_turu("SATIŞ FİŞİ");
                        }


                    }

                    _faturaModel.setFat_depokodu(_plasiyer.getDepoKodu());
                    _faturaModel.setFat_tarih(ff.getFth_tarih());
                    _faturaModel.setFat_rectarih(ff.getFth_rectarih());
                    _faturaModel.setFat_degisim_tarihi(ff.getFth_degisim_tarihi());
                    _faturaModel.setFat_belge_tarihi(ff.getFth_tarih());
                    _faturaModel.setFat_cari_kod(ff.getFth_cari_kod());
                    _faturaModel.setFat_cari_unvan1(ff.getFth_cari_unvan1());
                    _faturaModel.setFat_cari_unvan2("");
                    _faturaModel.setFat_vadesi(ff.getFth_tarih());
                    _faturaModel.setFat_vade_gun(Byte.valueOf("1"));
                    _faturaModel.setFat_kdv_dahilmi("Haric");
                    _faturaModel.setFat_aciklama("");
                    _faturaModel.setFat_belgeno(ff.getFth_belgeno());
                    _faturaModel.setFat_nakit(0);
                    _faturaModel.setFat_kredi(0);
                    _faturaModel.setFat_kapali(false);


                    FaturaView faturaView = new FaturaView();
                    faturaView.setFatura(_faturaModel);
                    faturaView.setFaturaHareket(_hareket);

                    Api2Result result = fatRepo.postFatura(faturaView);
                    if (result == null) {
                        Toast.makeText(ActivityBekleyenIslemlerim.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                        return;
                    } else {
                        db.FaturaAktarim(ActivityBekleyenIslemlerim.this, 1, ff.getFth_belgeno());
                    }
                }


                List<TahsilatTediyeView> _hareketGonderilmeyenlerTah = db.getTahsilatTediyViewList(getApplicationContext());
                for (TahsilatTediyeView ff :
                        _hareketGonderilmeyenlerTah) {
                    Api2Result result = kasaRepo.post(ff);
                    if (result == null) {
                        Toast.makeText(ActivityBekleyenIslemlerim.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                        return;
                    } else {
                        db.TahsilatAktarim(ActivityBekleyenIslemlerim.this, 1, ff.getBelgeno());
                    }
                }


                Intent intent = getIntent();
                ActivityBekleyenIslemlerim.this.finish();
                startActivity(intent);

                Toast.makeText(ActivityBekleyenIslemlerim.this, "İşlem Tamamlandı", Toast.LENGTH_SHORT).show();

            }
        });
    }


    private ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }
}