package com.example.petkommobilapp;


import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.PRINT.PrintContentUtil;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.LoginRepository;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;
import com.example.petkommobilapp.VIEW.UrunCiroSp;
import com.example.petkommobilapp.VIEW.YetkiView;
import com.newland.nsdk.core.api.common.exception.NSDKException;
import com.newland.nsdk.core.api.common.utils.LogLevel;
import com.newland.nsdk.core.api.common.utils.NativeDebugLevel;
import com.newland.nsdk.core.api.internal.printer.PrintingResultListener;
import com.newland.nsdk.core.internal.NSDKModuleManagerImpl;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Set;

import cn.pedant.SweetAlert.SweetAlertDialog;


public class MainActivity extends AppCompatActivity {

    static BluetoothAdapter mBluetoothAdapter;
    static BluetoothSocket mmSocket;
    static BluetoothDevice mmDevice;
    OutputStream mmOutputStream;
    InputStream mmInputStream;
    Thread workerThread;
    volatile boolean stopWorker;
    byte[] readBuffer;
    int readBufferPosition;
    protected NSDKModuleManagerImpl moduleManager;
    private static com.newland.nsdk.core.api.internal.printer.Printer mPrinter;
    private static final int INDEX_PRINT_STATUS = 1;
    private static final int INDEX_PRINT_SCRIPT = 2;
    public static String url = "";
    public static String url2 = "";
    TextView txtKullanici;
    static Activity activity;
    private HelpersRepository _helpers;
    private LoginRepository logRepo;
    public static String SERVER_IP = "192.168.1.108";
    public static TahsilatTediyeView tt;
    public static FaturaView ff;
    public static List<UrunCiroSp> ciroSp;

    @Override
    public void onBackPressed() {
        //super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
       //moduleManager = NSDKModuleManagerImpl.getInstance();
       //moduleManager.setDebugMode(LogLevel.DEBUG);
       //try {
       //    moduleManager.setNativeDebugMode(NativeDebugLevel.DRIVER_DETECT_CARD_OFF);
       //    moduleManager.init(getApplicationContext());
       //} catch (NSDKException e) {
       //    throw new RuntimeException(e);
       //}
       //mPrinter = (com.newland.nsdk.core.api.internal.printer.Printer) moduleManager.getInstance().getModule("PRINTER");
        txtKullanici = (TextView) findViewById(R.id.txtKullaniciAdi);
        _helpers = new HelpersRepository(getApplicationContext());
        logRepo = new LoginRepository();
        activity = this;

        AYARLAR ayar = HelpersRepository.getAyarlar();
        if (ayar != null) {
            if (HelpersRepository.isEmptyString(ayar.getDisIp())) {
                Toast.makeText(MainActivity.this, "İp ayarlarınızı yapınız", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, ActivityAyarlar.class);
                startActivity(intent);
                return;
            } else {
                if (ayar.getSeciliIP().equals("ic")) {
                    MainActivity.url = ayar.getIcIp() + "/api/";
                    MainActivity.url2 = ayar.getIcIp() + "/servis/api/";

                } else {
                    try {
                        MainActivity.url = ayar.getDisIp() + "/api/";
                        MainActivity.url2 = ayar.getDisIp() + "/servis/api/";
                    } catch (Exception e) {

                        String ss = e.getMessage();
                    }
                }

            }

        } else {
            Toast.makeText(MainActivity.this, "İp ayarlarınızı yapınız", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, ActivityAyarlar.class);
            startActivity(intent);
            return;
        }


        try {
            SERVER_IP = getLocalIpAddress();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }


        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer == null) {

            Intent intent = new Intent(MainActivity.this, ActivityLogin.class);
            startActivity(intent);

        }

        if (_plasiyer.getSifre() == "") {

            Intent intent = new Intent(MainActivity.this, ActivityLogin.class);
            startActivity(intent);

        }

        txtKullanici.setText(_plasiyer.getAdSoyad());
        txtKullanici.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Çıkış yapmak istediğinizden emin misiniz?")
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
                                Kullanicilar kk = new Kullanicilar();
                                kk.setYetki(0);
                                kk.setSifre(null);
                                kk.setAdSoyad(null);
                                kk.setKullanici(null);
                                HelpersRepository.login_insert(kk);

                                Intent intent = new Intent(activity, ActivityLogin.class);
                                startActivity(intent);
                            }
                        })
                        .show();
            }
        });


        DatabaseSqlite _data = new DatabaseSqlite();

        _data.CreateStokSonHareketTable(getApplicationContext());
        _data.CreateAyarlarTable(getApplicationContext());
        _data.CreateStokKartlariTable(getApplicationContext());
        _data.CreateFaturaViewTable(getApplicationContext());
        _data.CreateCariTable(getApplicationContext());
        _data.CreateFaturaView(getApplicationContext());
        _data.CreateTrendyolAyarTable(getApplicationContext());
        _data.CreateTahsilatTable(getApplicationContext());
        _data.CreatePCTUSReyonTable(getApplicationContext());
        _data.CreatePCTUSUrunTable(getApplicationContext());
        _data.CreateIPTable(getApplicationContext());

        TextView txtKullanici = (TextView) findViewById(R.id.txtKullaniciAdi);
        TextView txtYetki = (TextView) findViewById(R.id.txtYetki);
        ImageButton btnYedekAl = (ImageButton) findViewById(R.id.btnYedekAl);
        ImageButton profileB = (ImageButton) findViewById(R.id.profileB);
        ImageButton btnPcPosUrunAktar = (ImageButton) findViewById(R.id.btnPcPosUrunAktar);
        Button btntodo = (Button) findViewById(R.id.todoB);
        ImageButton btnayarlar = (ImageButton) findViewById(R.id.btnAyarlar);
        ImageButton btnCikisYap = (ImageButton) findViewById(R.id.btnCikisYap);
        CardView btnFatura = (CardView) findViewById(R.id.btnFatura);
        CardView btnFaturaOffline = (CardView) findViewById(R.id.btnFaturaOffline);
        CardView btnTahsilatTediye = (CardView) findViewById(R.id.btnTahsilatTediye);
        CardView btnTahsilatOffline = (CardView) findViewById(R.id.btnTahsilatOffline);
        CardView btnSayim = (CardView) findViewById(R.id.btnSayim);
        CardView btnCari = (CardView) findViewById(R.id.btnCari);
        CardView btnPcpos = (CardView) findViewById(R.id.btnPcPos);
        CardView btnPCPOSOffline = (CardView) findViewById(R.id.btnPCPOSOffline);
        CardView btnListeler = (CardView) findViewById(R.id.btnListeler);
        CardView btnStokGirisi = (CardView) findViewById(R.id.btnStokGirisi);
        CardView btnFiyatGor = (CardView) findViewById(R.id.btnFiyatGor);
        CardView btnRenkler = (CardView) findViewById(R.id.btnRenk);
        CardView btnEtiketBas = (CardView) findViewById(R.id.btnEtiketBas);
        CardView btnRaporlar = (CardView) findViewById(R.id.btnRaporlar);
        CardView btnStokIade = (CardView) findViewById(R.id.btnStokIade);
        CardView btnTopluEtiketBas = (CardView) findViewById(R.id.btnTopluEtiketBas);
        CardView btnTopluFiyat = (CardView) findViewById(R.id.btnTopluFiyat);
        CardView btnStokReyonTanimla = (CardView) findViewById(R.id.btnStokReyonTanimla);
        CardView btnA4Etiket = (CardView) findViewById(R.id.btnA4Etiket);
        CardView btnStokRafSayisi = (CardView) findViewById(R.id.btnStokRafSayisi);
        CardView btnTopluStokSilme = (CardView) findViewById(R.id.btnTopluStokSilme);
        CardView btnReyon = (CardView) findViewById(R.id.btnReyon);
        CardView btnEksikListesi = (CardView) findViewById(R.id.btnEksikListesi);
        CardView btnCariEksikListesi = (CardView) findViewById(R.id.btnCariEksikListesi);
        CardView btnTamamlananEksikler = (CardView) findViewById(R.id.btnTamamlananEksikler);
        CardView btnPlu = (CardView) findViewById(R.id.btnPlu);
        CardView btnRop = (CardView) findViewById(R.id.btnRop);
        CardView btnUrunSatisRaporu = (CardView) findViewById(R.id.btnUrunSatisRaporu);
        CardView btnTablet = (CardView) findViewById(R.id.btnTablet);
        CardView btnStokDegisimTalepleri = (CardView) findViewById(R.id.btnStokDegisimTalepleri);
        CardView btnStokDegisimTalepleriList = (CardView) findViewById(R.id.btnStokDegisimTalepleriOnayList);


        btnCikisYap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Çıkış yapmak istediğinizden emin misiniz?")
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
                                Kullanicilar kk = new Kullanicilar();
                                kk.setYetki(0);
                                kk.setSifre(null);
                                kk.setAdSoyad(null);
                                kk.setKullanici(null);
                                HelpersRepository.login_insert(kk);

                                Intent intent = new Intent(activity, ActivityLogin.class);
                                startActivity(intent);
                            }
                        })
                        .show();
            }
        });


        CardView btnStokIslemleri = (CardView) findViewById(R.id.btnUrunler);

        btnStokDegisimTalepleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivityStokDegisim.class);
                startActivity(intent);
            }
        });

        btnStokDegisimTalepleriList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivityDegisimOnay.class);
                startActivity(intent);
            }
        });

        btnStokIslemleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ActivityStok.class);
                startActivity(intent);
            }
        });

        btntodo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityBekleyenIslemlerim.class);
                startActivity(intent);
            }
        });

        btnayarlar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityAyarlar.class);
                startActivity(intent);
            }
        });

        btnFatura.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                try {
                    Intent intent = new Intent(activity, ActivityFatura.class);
                    startActivity(intent);
                } catch (Exception ex) {
                    Toast.makeText(MainActivity.this, ex.getMessage(), Toast.LENGTH_SHORT).show();

                }
            }
        });

        btnFaturaOffline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    Intent intent = new Intent(activity, ActivityFatura.class);
                    startActivity(intent);
                } catch (Exception ex) {
                    Toast.makeText(MainActivity.this, ex.getMessage(), Toast.LENGTH_SHORT).show();

                }


            }
        });

        btnTahsilatTediye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityTahsilatTediye.class);
                startActivity(intent);
            }
        });

        btnTahsilatOffline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityTahsilatTediye.class);
                startActivity(intent);
            }
        });

        btnSayim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivitySayim.class);
                startActivity(intent);
            }
        });

        btnCari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityCari.class);
                startActivity(intent);
            }
        });

        btnPcpos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityPcPOS.class);
                startActivity(intent);
            }
        });

        btnPCPOSOffline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityPcPOS.class);
                startActivity(intent);
            }
        });

        btnListeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityListeler.class);
                startActivity(intent);
            }
        });

        btnStokGirisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityStokGiris.class);
                startActivity(intent);
            }
        });

        btnFiyatGor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityFiyatGor.class);
                startActivity(intent);
            }
        });

        btnRenkler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityRenkler.class);
                startActivity(intent);
            }
        });

        btnEtiketBas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityEtiketBas.class);
                startActivity(intent);
            }
        });

        btnRaporlar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityRaporlarMenu.class);
                startActivity(intent);
            }
        });

        btnTopluEtiketBas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityTopluEtiketBas.class);
                startActivity(intent);
            }
        });

        btnStokIade.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityUrunIadeList.class);
                startActivity(intent);
            }
        });

        btnTopluFiyat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityTopluFiyatDegistirme.class);
                startActivity(intent);
            }
        });

        btnStokReyonTanimla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityStokReyonTanimla.class);
                startActivity(intent);
            }
        });

        btnA4Etiket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityA4Etiket.class);
                startActivity(intent);
            }
        });

        btnStokRafSayisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityStokRafSayisi.class);
                startActivity(intent);
            }
        });

        btnTopluStokSilme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityTopluStokSilme.class);
                startActivity(intent);
            }
        });

        btnEksikListesi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityEksikListesi.class);
                startActivity(intent);
            }
        });

        btnCariEksikListesi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityCariStokEksikListesi.class);
                startActivity(intent);
            }
        });

        btnTamamlananEksikler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityTamamlananEksikler.class);
                startActivity(intent);
            }
        });

        btnReyon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityReyonTanimlamalari.class);
                startActivity(intent);
            }
        });

        btnRop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityRop.class);
                startActivity(intent);
            }
        });

        btnPlu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityPlu.class);
                startActivity(intent);
            }
        });

        profileB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });

        btnUrunSatisRaporu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ActivityUrunSatisRaporu.class);
                showGirisYap(intent);
            }
        });

        btnTablet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ActivityTablet.class);
                startActivity(intent);
            }
        });

        if (_plasiyer != null) {
            txtKullanici.setText(_plasiyer.getAdSoyad());
            switch (_plasiyer.getYetki()) {
                case 2:
                    txtYetki.setText("Personel");
                    btnYedekAl.setVisibility(View.GONE);
                    profileB.setEnabled(false);
                    btnPcPosUrunAktar.setVisibility(View.GONE);
                    break;
                case 1:
                    txtYetki.setText("Admin");
                    break;
            }

            if (!HelpersRepository.internetCheck(activity)) {
                ScrollView viewScrool = findViewById(R.id.menuler);
                viewScrool.setVisibility(View.GONE);
                LinearLayout lnConnection = findViewById(R.id.lnConnectionClosed);
                lnConnection.setVisibility(View.VISIBLE);
            } else {
                try {
                    KULLANICI kullanici = logRepo.getKullaniciLogout(_plasiyer.getKullanici());
                    if (kullanici.isLogin) {
                        Kullanicilar kk = new Kullanicilar();
                        kk.setYetki(0);
                        kk.setSifre(null);
                        kk.setAdSoyad(null);
                        kk.setKullanici(null);
                        HelpersRepository.login_insert(kk);

                        Intent intent = new Intent(MainActivity.this, ActivityLogin.class);
                        startActivity(intent);
                    }
                } catch (Exception ex) {
                    ScrollView viewScrool = findViewById(R.id.menuler);
                    viewScrool.setVisibility(View.GONE);
                    LinearLayout lnConnection = findViewById(R.id.lnConnectionClosed);
                    lnConnection.setVisibility(View.VISIBLE);
                }
            }


            List<YetkiView> yetkiList = logRepo.getKullaniciYetki(String.valueOf(_plasiyer.getId()));
            if (yetkiList != null) {
                for (YetkiView tt :
                        yetkiList) {

                    if (!tt.isGoremez()) continue;

                    switch (tt.getMenu_adi()) {
                        case "EKSIK OLUSTURMA":
                            btnEksikListesi.setVisibility(View.GONE);
                            break;

                        case "ETIKET BAS":
                            btnEtiketBas.setVisibility(View.GONE);
                            break;

                        case "FIYAT GOR":
                            btnFiyatGor.setVisibility(View.GONE);
                            break;

                        case "BEKLENEN EKSIK LISTESI":
                            btnCariEksikListesi.setVisibility(View.GONE);
                            break;

                        case "TAMAMLANAN EKSIK LISTESI":
                            btnTamamlananEksikler.setVisibility(View.GONE);
                            break;

                        case "RAPORLAR":
                            btnRaporlar.setVisibility(View.GONE);
                            break;

                        case "TOPLU FIYAT DEGISTIR":
                            btnTopluFiyat.setVisibility(View.GONE);
                            break;

                        case "TOPLU ETIKET BAS":
                            btnTopluEtiketBas.setVisibility(View.GONE);
                            break;

                        case "CARI ISLEMLERI":
                            btnCari.setVisibility(View.GONE);
                            break;

                        case "FATURA ISLEMLERI":
                            btnFatura.setVisibility(View.GONE);
                            break;

                        case "STOK ISLEMLERI":
                            btnStokIslemleri.setVisibility(View.GONE);
                            break;

                        case "REYON ISLEMLERI":
                            btnReyon.setVisibility(View.GONE);
                            break;

                        case "PLULAR":
                            btnPlu.setVisibility(View.GONE);
                            break;

                        case "SAYIM":
                            btnSayim.setVisibility(View.GONE);
                            break;

                        case "RENKLER":
                            btnRenkler.setVisibility(View.GONE);
                            break;

                        case "TOPLU STOK SİLME":
                            btnTopluStokSilme.setVisibility(View.GONE);
                            break;

                        case "STOK GİRİŞİ":
                            btnStokGirisi.setVisibility(View.GONE);
                            break;

                        case "LİSTELER":
                            btnListeler.setVisibility(View.GONE);
                            break;

                        case "TAHSİLAT-TEDİYE":
                            btnTahsilatTediye.setVisibility(View.GONE);
                            break;

                        case "BEKLEYEN İŞLEMLERİM":
                            btntodo.setVisibility(View.GONE);
                            break;

                        case "RAF ADET":
                            btnStokRafSayisi.setVisibility(View.GONE);
                            break;

                        case "ROP":
                            btnRop.setVisibility(View.GONE);
                            break;

                        case "A4 RAF ETİKET":
                            btnA4Etiket.setVisibility(View.GONE);
                            break;

                        case "PCPOS":
                            btnPcpos.setVisibility(View.GONE);
                            break;

                        case "ANONS":
                            //btnAnons.setVisibility(View.GONE);
                            break;

                        case "AYARLAR":
                            btnayarlar.setVisibility(View.GONE);
                            break;

                        case "STOK REYON TANIMLAMA":
                            btnStokReyonTanimla.setVisibility(View.GONE);
                            break;

                        case "STOK İADE":
                            btnStokIade.setVisibility(View.GONE);
                            break;

                        case "ÜRÜN SATIŞ RAPORU":
                            btnUrunSatisRaporu.setVisibility(View.GONE);
                            break;

                        case "STOK DEĞİŞİM TALEP":
                            btnStokDegisimTalepleri.setVisibility(View.GONE);
                            break;

                        case "STOK DEĞİŞİM TALEPLERİ":
                            btnStokDegisimTalepleriList.setVisibility(View.GONE);
                            break;

                        case "TABLET":
                            btnTablet.setVisibility(View.GONE);
                            break;


                    }

                }
            }

        } else {

        }




    }

    @SuppressLint("MissingPermission")
    public void findBT() {

        try {
            mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

            if (mBluetoothAdapter == null) {
                //myLabel.setText("No bluetooth adapter available");
            }

            if (!mBluetoothAdapter.isEnabled()) {
                Intent enableBluetooth = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(enableBluetooth, 0);
            }

            Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();

            if (pairedDevices.size() > 0) {
                for (BluetoothDevice device : pairedDevices) {

                    String nmame=device.getName();
                    // RPP300 is the name of the bluetooth printer device
                    // we got this name from the list of paired devices
                    if (device.getName().equals("BlueTooth Printer")) {
                        mmDevice = device;
                        break;
                    }
                }
            }

            //myLabel.setText("Bluetooth device found.");

        } catch (Exception e) {
            Toast.makeText(activity, e.getMessage(), Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    @SuppressLint("MissingPermission")
    void openBT(String baslik, String satir, String son_satir) throws IOException {
        try {


            Method m = mmDevice.getClass().getMethod("createRfcommSocket", new Class[]{int.class});
            mmSocket = (BluetoothSocket) m.invoke(mmDevice, 1);
            mBluetoothAdapter.cancelDiscovery();
            //mmSocket=mmDevice.createRfcommSocketToServiceRecord(uuid);
            //mmSocket=mmDevice.createInsecureRfcommSocketToServiceRecord(uuid);

            mmSocket.connect();
            mmOutputStream = mmSocket.getOutputStream();
            mmInputStream = mmSocket.getInputStream();


            // Standard SerialPortService ID
//            UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");
//            mmSocket = mmDevice.createRfcommSocketToServiceRecord(uuid);
//            mmSocket.connect();
//            mmOutputStream = mmSocket.getOutputStream();
//            mmInputStream = mmSocket.getInputStream();

            beginListenForData();
            sendData(baslik, satir, son_satir);


            //myLabel.setText("Bluetooth Opened");
            Toast.makeText(this, "Bluetooth Açıldı", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    void beginListenForData() {
        try {
            final Handler handler = new Handler();

            // this is the ASCII code for a newline character
            final byte delimiter = 10;

            stopWorker = false;
            readBufferPosition = 0;
            readBuffer = new byte[1024];

            workerThread = new Thread(new Runnable() {
                public void run() {

                    while (!Thread.currentThread().isInterrupted() && !stopWorker) {

                        try {

                            int bytesAvailable = mmInputStream.available();

                            if (bytesAvailable > 0) {

                                byte[] packetBytes = new byte[bytesAvailable];
                                mmInputStream.read(packetBytes);

                                for (int i = 0; i < bytesAvailable; i++) {

                                    byte b = packetBytes[i];
                                    if (b == delimiter) {

                                        byte[] encodedBytes = new byte[readBufferPosition];
                                        System.arraycopy(
                                                readBuffer, 0,
                                                encodedBytes, 0,
                                                encodedBytes.length
                                        );

                                        // specify US-ASCII encoding
                                        final String data = new String(encodedBytes, "US-ASCII");
                                        readBufferPosition = 0;

                                        // tell the user data were sent to bluetooth printer device
                                        handler.post(new Runnable() {
                                            public void run() {
                                                //myLabel.setText(data);
                                            }
                                        });

                                    } else {
                                        readBuffer[readBufferPosition++] = b;
                                    }
                                }
                            }

                        } catch (IOException ex) {
                            stopWorker = true;
                        }

                    }
                }
            });

            workerThread.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void sendData(String baslik, String satir, String son_satir) throws IOException {
        try {
//            File ss = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
//            String download = "/storage/emulated/0/Download/print.pdf";
//            mmOutputStream.write(GetPdfBytes(download));
//            mmOutputStream.flush();

            mmOutputStream.write(baslik.getBytes());
            mmOutputStream.flush();


            mmOutputStream.write(satir.getBytes());
            mmOutputStream.flush();

            mmOutputStream.write(son_satir.getBytes());
            mmOutputStream.flush();
            // tell the user data were sent
            //myLabel.setText("Data sent.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void closeBT() throws IOException {
        try {
            stopWorker = true;
            mmOutputStream.close();
            mmInputStream.close();
            mmSocket.close();
            //myLabel.setText("Bluetooth Closed");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public String TurkishKarakterTranslate(String value) {

        //ş ü ö İ ğ ı ç
        String value1 = value.replace("ş", "s");
        String value2 = value1.replace("ü", "u");
        String value3 = value2.replace("ö", "o");
        String value4 = value3.replace("İ", "I");
        String value5 = value4.replace("ğ", "g");
        String value6 = value5.replace("ı", "i");
        String value7 = value6.replace("Ç", "C");
        String value8 = value7.replace("Ş", "S");
        String value9 = value8.replace("Ü", "U");
        String value10 = value9.replace("Ö", "O");
        String value11 = value10.replace("İ", "I");
        String value12 = value11.replace("Ğ", "G");
        String value13 = value12.replace("İ", "I");
        String value14 = value13.replace("Ç", "C");
        return value14;


    }

    private String[] getRequiredPermissions() {
        int targetSdkVersion = activity.getApplicationInfo().targetSdkVersion;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && targetSdkVersion >= Build.VERSION_CODES.S) {
            return new String[]{android.Manifest.permission.BLUETOOTH_SCAN, android.Manifest.permission.BLUETOOTH_CONNECT};
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && targetSdkVersion >= Build.VERSION_CODES.Q) {
            return new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION};
        } else return new String[]{Manifest.permission.ACCESS_COARSE_LOCATION};
    }
    private void showGirisYap(Intent intent) {
        // Inflate the custom dialog layout
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.custom_dailog_sifre, null);

        // Find the ImageView in the dialog layout,
        EditText txtsifre = (EditText) dialogView.findViewById(R.id.txtSifreniz);
        txtsifre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtsifre.selectAll();
            }
        });
        Button btnBaslat = dialogView.findViewById(R.id.btnGirisYap);
        File directory = new File(Environment.getExternalStorageDirectory().getAbsolutePath());
        if (!directory.exists()) {
            directory.mkdirs();  // Eğer dizin yoksa oluştur
        }

        // Build and show the dialog
        AlertDialog.Builder dialogBuilder = new AlertDialog.Builder(MainActivity.this);

        dialogBuilder.setView(dialogView)
                .setCancelable(true)
                .setNegativeButton("KAPAT", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
        ;
        AlertDialog dialog = dialogBuilder.create();

        btnBaslat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                if (txtsifre.getText().toString().equals("99"))
                    startActivity(intent);
                else
                    Toast.makeText(MainActivity.this, "Şifrenizi kontrol ediniz!", Toast.LENGTH_SHORT).show();

                dialog.dismiss();

            }
        });
        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            @Override
            public void onShow(DialogInterface dialogInterface) {
                txtsifre.requestFocus();  // EditText'e odaklan
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtsifre, InputMethodManager.SHOW_IMPLICIT);  // Klavyeyi aç
            }
        });

        dialog.show();


    }

    private String getLocalIpAddress() throws UnknownHostException {
        try {
            WifiManager wifiManager = (WifiManager) getApplicationContext().getSystemService(WIFI_SERVICE);
            assert wifiManager != null;
            WifiInfo wifiInfo = wifiManager.getConnectionInfo();
            int ipInt = wifiInfo.getIpAddress();
            return InetAddress.getByAddress(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(ipInt).array()).getHostAddress();
        } catch (Exception ex) {
            Toast.makeText(activity, ex.getMessage(), Toast.LENGTH_SHORT).show();
            return "";
        }
    }

    public void printT() {
        printByScript(MainActivity.this, tt);
    }

    public void printC() {
        printByScript(MainActivity.this, ciroSp);
    }

    public void printF() {
        printByScript(MainActivity.this, ff);
    }

    private static void printByScript(Context context, TahsilatTediyeView faturaView) {
        long startTime = System.currentTimeMillis();
        byte[] bitmap = PrintContentUtil.getInstance().getPrintImage2(context, activity, faturaView);
        int width = PrintContentUtil.getInstance().getWidth();
        int height = PrintContentUtil.getInstance().getHeight();
        try {
            mPrinter.printImage(bitmap, 0, width, height, new PrintingResultListener() {

                @Override
                public void onEventRaised(int status) {
                    //showMessage(String.format(">>>Print event, status=%d, time=%d", status, System.currentTimeMillis()-startTime));
                }
            });
        } catch (NSDKException e) {
            //showErrorMessage(e, "print");
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private static void printByScript(Context context, List<UrunCiroSp> faturaView) {
        long startTime = System.currentTimeMillis();
        byte[] bitmap = PrintContentUtil.getInstance().getPrintImage2(context, activity, faturaView);
        int width = PrintContentUtil.getInstance().getWidth();
        int height = PrintContentUtil.getInstance().getHeight();
        try {
            mPrinter.printImage(bitmap, 0, width, height, new PrintingResultListener() {

                @Override
                public void onEventRaised(int status) {
                    //showMessage(String.format(">>>Print event, status=%d, time=%d", status, System.currentTimeMillis()-startTime));
                }
            });
        } catch (NSDKException e) {
            //showErrorMessage(e, "print");
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private static void printByScript(Context context, FaturaView faturaView) {
        long startTime = System.currentTimeMillis();
        byte[] bitmap = PrintContentUtil.getInstance().getPrintImage2(context, activity, faturaView);
        int width = PrintContentUtil.getInstance().getWidth();
        int height = PrintContentUtil.getInstance().getHeight();
        try {
            mPrinter.printImage(bitmap, 0, width, height, new PrintingResultListener() {

                @Override
                public void onEventRaised(int status) {
                    //showMessage(String.format(">>>Print event, status=%d, time=%d", status, System.currentTimeMillis()-startTime));
                }
            });
        } catch (NSDKException e) {
            //showErrorMessage(e, "print");
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }


}