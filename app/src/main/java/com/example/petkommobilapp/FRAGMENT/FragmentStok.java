package com.example.petkommobilapp.FRAGMENT;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.example.petkommobilapp.ADAPTER.AltKategoriListesiAdapter;
import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.ADAPTER.KategoriListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokFiyatHareketAdapter;
import com.example.petkommobilapp.ADAPTER.StokHareketAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter3;
import com.example.petkommobilapp.ActivityStokGiris;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.DATA.FIY_DEGISIMLERI;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.MainActivity;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.LoginRepository;
import com.example.petkommobilapp.REPOSITORY.ProductRepository;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.KategoriView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.PetkomStokHareket;
import com.example.petkommobilapp.VIEW.SonHareket;
import com.example.petkommobilapp.VIEW.StokAyarlar;
import com.example.petkommobilapp.VIEW.StokModelView;
import com.example.petkommobilapp.VIEW.YetkiView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import cn.pedant.SweetAlert.SweetAlertDialog;


public class FragmentStok extends Fragment {
    View myView;
    static EditText txtMarka, txtMaliyet, txtOzelKod, txtfiyat22, txtOncekiSatis, txtKdv, txtEnvanter, txtKoliMiktar, txtPaketMiktar, txtTanimLinki, txtFiyat2, txtNot, txtMiktar, txtCikan, txtEtiketMiktar, txtCariUnvan, txtArama, txtStokKod, txtKategoriPath, txtBarkod, txtBarkod2, txtBarkod3, txtBarkod4, txtBarkod5, txtBarkod6, txtBarkod7, txtBarkod8, txtBarkod9, txtBarkod10, txtStokAdi, txtAlis, txtSatis, txtFiyat3;
    static Button btnRenkler, btnGetStokKod, btnFiyatDegisimHareketleri, btnStokKodCopy, btntxtSatisCopy, btntxtStokAdiCopy, btnBarkodOkuCopy, btnAraCopy, btnSonHareket, btnArti, btnEksi, btnPDF, btnYazdir, btnHareket, btnA4Ikili, btnA4Dortlu, btnTemizle, btnA4Tekli, btnReyonEtiket, btnBack, btnSil, btnKaydet, btnSonBarkod, btnEtiket20x10, btnEtiket20x20, btnEtiket20x202, btnEtiket20x203, btnCariEkle, btnKategoriSec, btnAltKategoriSec, btnBarkodOku, btnBarkodOku2, btnBarkodOku3, btnBarkodOku4, btnBarkodOku5, btnBarkodOku6, btnBarkodOku7, btnBarkodOku8, btnBarkodOku9, btnBarkodOku10, btnStokAra;
    static TextView txtStokRecno, txtReyonKod, txtGrupKod, txtAltKategori, txtCariRecno, txtPcTusReyonRecno, txtPcTusUrunRecno;
    static CheckBox chkIceren, chkOtoYazdir;
    Spinner spnYaziciList;
    static AutoCompleteTextView birimAutoTV;
    static StokRepository stokRepo;
    static CariRepository cariRepo;
    static Activity activity;
    Context context;
    STREYON _kategoriView;
    STGRUP _altKategoriView;
    CARI_HESAPLAR cariHesap;
    static STOK_KARTLARI stokModel;
    static ProductRepository proRepo;
    static int PcTusReyonRecno;
    public static String ARG_PARAM3;
    DatabaseSqlite _db;
    boolean yetkisiz = false;
    static BluetoothAdapter mBluetoothAdapter;
    static BluetoothSocket mmSocket;
    static BluetoothDevice mmDevice;
    OutputStream mmOutputStream;
    InputStream mmInputStream;
    Thread workerThread;
    volatile boolean stopWorker;
    byte[] readBuffer;
    int readBufferPosition;

    String activityResult;
    public static final int PERMISSION_BLUETOOTH = 1;
    public static final int PERMISSION_BLUETOOTH_ADMIN = 2;
    public static final int PERMISSION_BLUETOOTH_CONNECT = 3;
    public static final int PERMISSION_BLUETOOTH_SCAN = 4;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public void onStart() {
        super.onStart();

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_stok, container, false);

        stokRepo = new StokRepository();
        cariRepo = new CariRepository();
        proRepo = new ProductRepository();
        activity = getActivity();
        context = getContext();
        _db = new DatabaseSqlite();
        chkOtoYazdir = (CheckBox) myView.findViewById(R.id.chkOtoYazdir);
        spnYaziciList = (Spinner) myView.findViewById(R.id.listYazici);
        txtEtiketMiktar = (EditText) myView.findViewById(R.id.txtEtiketMiktar);
        txtStokKod = (EditText) myView.findViewById(R.id.txtStokKod);
        txtKategoriPath = (EditText) myView.findViewById(R.id.txtKategori);
        txtAltKategori = (EditText) myView.findViewById(R.id.txtAltKategori);
        txtBarkod = (EditText) myView.findViewById(R.id.txtBarkod);
        txtBarkod2 = (EditText) myView.findViewById(R.id.txtBarkod2);
        txtBarkod3 = (EditText) myView.findViewById(R.id.txtBarkod3);
        txtBarkod4 = (EditText) myView.findViewById(R.id.txtBarkod4);
        txtBarkod5 = (EditText) myView.findViewById(R.id.txtBarkod5);
        txtBarkod6 = (EditText) myView.findViewById(R.id.txtBarkod6);
        txtBarkod7 = (EditText) myView.findViewById(R.id.txtBarkod7);
        txtBarkod8 = (EditText) myView.findViewById(R.id.txtBarkod8);
        txtBarkod9 = (EditText) myView.findViewById(R.id.txtBarkod9);
        txtBarkod10 = (EditText) myView.findViewById(R.id.txtBarkod10);
        txtArama = (EditText) myView.findViewById(R.id.txtArama);
        txtStokAdi = (EditText) myView.findViewById(R.id.txtStokAdi);
        txtAlis = (EditText) myView.findViewById(R.id.txtAlis);
        txtSatis = (EditText) myView.findViewById(R.id.txtSatis);
        txtReyonKod = (TextView) myView.findViewById(R.id.txtReyonKod);
        txtGrupKod = (TextView) myView.findViewById(R.id.txtGrupKod);
        txtMiktar = (EditText) myView.findViewById(R.id.txtMiktar);
        txtCikan = (EditText) myView.findViewById(R.id.txtCikan);
        txtNot = (EditText) myView.findViewById(R.id.txtAciklama);
        txtKdv = (EditText) myView.findViewById(R.id.txtKdv);
        txtOzelKod = (EditText) myView.findViewById(R.id.txtOzelKod);
        txtMarka = (EditText) myView.findViewById(R.id.txtMarka);

        txtEnvanter = (EditText) myView.findViewById(R.id.txtEnvanter);
        txtMaliyet = (EditText) myView.findViewById(R.id.txtMaliyet);

        txtKoliMiktar = (EditText) myView.findViewById(R.id.txtKoliMiktar);
        txtPaketMiktar = (EditText) myView.findViewById(R.id.txtPaketMiktar);

        txtPcTusReyonRecno = (TextView) myView.findViewById(R.id.txtPcTusReyonRecno);
        txtPcTusUrunRecno = (TextView) myView.findViewById(R.id.txtPcTusUrunRecno);

        txtFiyat2 = (EditText) myView.findViewById(R.id.txtFiyat2);
        txtFiyat3 = (EditText) myView.findViewById(R.id.txtFiyat3);
        txtTanimLinki = (EditText) myView.findViewById(R.id.txtTanitimLinki);
        txtOncekiSatis = (EditText) myView.findViewById(R.id.txtOncekiSatis);

        btnGetStokKod = (Button) myView.findViewById(R.id.btnGetStokKod);
        btnKategoriSec = (Button) myView.findViewById(R.id.btnKategoriEkle);
        btnAltKategoriSec = (Button) myView.findViewById(R.id.btnAltKategoriEkle);
        btnStokAra = (Button) myView.findViewById(R.id.btnAra);
        btnCariEkle = (Button) myView.findViewById(R.id.btnCariEkle);
        btnEtiket20x10 = (Button) myView.findViewById(R.id.btnEtiket20x10);
        btnEtiket20x20 = (Button) myView.findViewById(R.id.btnEtiket20x20);
        btnEtiket20x202 = (Button) myView.findViewById(R.id.btnEtiket20x202);
        btnEtiket20x203 = (Button) myView.findViewById(R.id.btnEtiket20x203);
        btnSonBarkod = (Button) myView.findViewById(R.id.btnSonBarkod);
        btnKaydet = (Button) myView.findViewById(R.id.btnKaydet);
        btnSil = (Button) myView.findViewById(R.id.btnSil);
        btnBack = (Button) myView.findViewById(R.id.btnBack);
        btnReyonEtiket = (Button) myView.findViewById(R.id.btnReyonEtiket);
        btnA4Tekli = (Button) myView.findViewById(R.id.btnA4Tekli);
        btnTemizle = (Button) myView.findViewById(R.id.btnTemizle);

        btnHareket = (Button) myView.findViewById(R.id.btnHareket);
        btnFiyatDegisimHareketleri = (Button) myView.findViewById(R.id.btnFiyatDegisimHareketleri);

        txtStokRecno = (TextView) myView.findViewById(R.id.txtStokRecno);
        txtCariUnvan = (EditText) myView.findViewById(R.id.txtCari);
        txtCariRecno = (TextView) myView.findViewById(R.id.txtCariRecno);

        btnBarkodOku = (Button) myView.findViewById(R.id.btnBarkodOku);
        btnBarkodOku2 = (Button) myView.findViewById(R.id.btnBarkodOku2);
        btnBarkodOku3 = (Button) myView.findViewById(R.id.btnBarkodOku3);
        btnBarkodOku4 = (Button) myView.findViewById(R.id.btnBarkodOku4);
        btnBarkodOku5 = (Button) myView.findViewById(R.id.btnBarkodOku5);
        btnBarkodOku6 = (Button) myView.findViewById(R.id.btnBarkodOku6);
        btnBarkodOku7 = (Button) myView.findViewById(R.id.btnBarkodOku7);
        btnBarkodOku8 = (Button) myView.findViewById(R.id.btnBarkodOku8);
        btnBarkodOku9 = (Button) myView.findViewById(R.id.btnBarkodOku9);
        btnBarkodOku10 = (Button) myView.findViewById(R.id.btnBarkodOku10);

        btnSonHareket = (Button) myView.findViewById(R.id.btnOncekiUrun);

        btnA4Ikili = (Button) myView.findViewById(R.id.btnA4Ikili);
        btnA4Dortlu = (Button) myView.findViewById(R.id.btnA4Dortlu);

        chkIceren = (CheckBox) myView.findViewById(R.id.chkIceren);

        btnYazdir = (Button) myView.findViewById(R.id.btnYazdir);
        btnPDF = (Button) myView.findViewById(R.id.btnPDF);
        btnRenkler = (Button) myView.findViewById(R.id.btnRenkler);


        btnArti = (Button) myView.findViewById(R.id.btnArti);
        btnEksi = (Button) myView.findViewById(R.id.btnEksi);


        btnArti.setBackgroundColor(Color.TRANSPARENT);
        btnEksi.setBackgroundColor(Color.TRANSPARENT);

        txtMiktar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtMiktar.requestFocus();
                txtMiktar.selectAll();
            }
        });

        txtCikan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtCikan.requestFocus();
                txtCikan.selectAll();
            }
        });


        txtKoliMiktar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtKoliMiktar.requestFocus();
                txtKoliMiktar.selectAll();
            }
        });

        txtPaketMiktar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtPaketMiktar.requestFocus();
                txtPaketMiktar.selectAll();
            }
        });


        btnRenkler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*Intent intent = new Intent(getActivity(), ActivityRenkler.class);
                ActivityRenkler.ARG_PARAM3 = "STOK";
                startActivity(intent);*/
            }
        });

        btnGetStokKod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Api2Result result = stokRepo.getSonStokKod();
                if (result != null) {
                    txtStokKod.setText(result.getStok_kod());
                }


            }
        });

        btnFiyatDegisimHareketleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                List<FIY_DEGISIMLERI> _stokHareket = null;

                if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString())) {
                    _stokHareket = stokRepo.getFiyatDegisimHareket(txtStokRecno.getText().toString());
                    final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                    dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                    Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                    EditText txtArama = (EditText) dialog.findViewById(R.id.txtAramad);
                    txtArama.setVisibility(View.GONE);

                    ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                    StokFiyatHareketAdapter adaptor = new StokFiyatHareketAdapter(activity, _stokHareket, context);
                    exampleRecyclerView2.setAdapter(adaptor);

                    btnKapat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });


                    dialog.show();
                }
            }
        });

        btnAraCopy = (Button) myView.findViewById(R.id.btnAraCopy);
        btnStokKodCopy = (Button) myView.findViewById(R.id.btnStokKodCopy);
        btnBarkodOkuCopy = (Button) myView.findViewById(R.id.btnBarkodOkuCopy);
        btntxtStokAdiCopy = (Button) myView.findViewById(R.id.btntxtStokAdiCopy);
        btntxtSatisCopy = (Button) myView.findViewById(R.id.btntxtSatisCopy);


        txtBarkod.requestFocus();

        btnStokKodCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStokKod.requestFocus();
                txtStokKod.selectAll();
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("kod", txtStokKod.getText().toString());
                clipboard.setPrimaryClip(clip);
            }
        });

        txtStokKod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStokKod.requestFocus();
                txtStokKod.selectAll();
            }
        });

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }
        });


        btnAraCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("arama", txtArama.getText().toString());
                clipboard.setPrimaryClip(clip);
            }
        });

        txtBarkod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.requestFocus();
                txtBarkod.selectAll();
            }
        });

        txtEtiketMiktar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtEtiketMiktar.requestFocus();
                txtEtiketMiktar.selectAll();
            }
        });

        btnBarkodOkuCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.requestFocus();
                txtBarkod.selectAll();
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("barkod", txtBarkod.getText().toString());
                clipboard.setPrimaryClip(clip);
            }
        });

        btntxtStokAdiCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStokAdi.requestFocus();
                txtStokAdi.selectAll();
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("StokAdi", txtStokAdi.getText().toString());
                clipboard.setPrimaryClip(clip);
            }
        });

        txtStokAdi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStokAdi.requestFocus();
                txtStokAdi.selectAll();
            }
        });

        btntxtSatisCopy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtSatis.requestFocus();
                txtSatis.selectAll();
                ClipboardManager clipboard = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("SatisFiyat", txtSatis.getText().toString());
                clipboard.setPrimaryClip(clip);
            }
        });


        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HelpersRepository.isEmptyString(txtEtiketMiktar.getText().toString())) {
                    Toast.makeText(context, "Miktar giriniz.", Toast.LENGTH_SHORT).show();
                    return;
                }

                int miktar = Integer.parseInt(txtEtiketMiktar.getText().toString());
                miktar = miktar + 1;
                txtEtiketMiktar.setText(String.valueOf(miktar));
            }
        });

        btnEksi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HelpersRepository.isEmptyString(txtEtiketMiktar.getText().toString())) {
                    Toast.makeText(context, "Miktar giriniz.", Toast.LENGTH_SHORT).show();
                    return;
                }

                int miktar = Integer.parseInt(txtEtiketMiktar.getText().toString());
                miktar = miktar - 1;
                txtEtiketMiktar.setText(String.valueOf(miktar));
            }
        });

        btnSonHareket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SonHareket sonHareket = _db.GetSonHareket(context);
                if (sonHareket == null)
                    return;

                STOK_KARTLARI stokModel = stokRepo.getStokByStokRecno(String.valueOf(sonHareket.getStok_recno()));
                loadData(stokModel);

            }
        });
        birimAutoTV = myView.findViewById(R.id.spnBirim);
        ArrayList<String> customerList = getBirim();

        //Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

        //Set adapter
        birimAutoTV.setAdapter(adapter);


        Api2Result apiResult = stokRepo.getSonStokKod();
        txtStokKod.setText(apiResult.getStok_kod());


        StokAyarlar ayarlar = _db.GetAyarlar(context);
        ArrayList listYazici = new ArrayList();
        List<DIZAYNLAR> _dizaynList = stokRepo.getDizaynList();
        if (_dizaynList != null) {
            AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
            builderSingle.setTitle("Dizayn Seçiniz:-");
            int index = 0;
            int selectionIndex = 0;
            for (DIZAYNLAR dd :
                    _dizaynList) {
                listYazici.add(dd.getAdi().trim());
                if ((dd.getAdi().trim()).equals(ayarlar.getYazici_adi())) {
                    selectionIndex = index;
                }
                index++;
            }

            ArrayAdapter ad = new ArrayAdapter(activity, android.R.layout.simple_spinner_item, listYazici);

            // set simple layout resource file
            // for each item of spinner
            ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

            // Set the ArrayAdapter (ad) data on the
            // Spinner which binds data to spinner
            spnYaziciList.setAdapter(ad);
            spnYaziciList.setSelection(selectionIndex);
        }


        if (ayarlar.isOto_yazdir()) {
            chkOtoYazdir.setChecked(true);
        }


        List<YetkiView> yetkiList = null;
        LoginRepository logRepo = new LoginRepository();
        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer != null) {
            yetkiList = logRepo.getKullaniciYetki(String.valueOf(_plasiyer.getId()));
            for (YetkiView ss :
                    yetkiList) {
                if (!ss.isGoremez()) continue;

                switch (ss.getMenu_adi()) {
                    case "STOK İŞLEMLERİ SADECE FİYAT":
                        yetkisiz = true;
                        LinearLayout lnAciklama = myView.findViewById(R.id.lnAciklama);
                        lnAciklama.setVisibility(View.GONE);
                        LinearLayout lnGirenCikan = myView.findViewById(R.id.lnGirenCikan);
                        lnGirenCikan.setVisibility(View.GONE);
                        LinearLayout lnKategori = myView.findViewById(R.id.lnKategori);
                        lnKategori.setVisibility(View.GONE);
                        LinearLayout lnBirOncekiSatis = myView.findViewById(R.id.lnBirOncekiSatis);
                        lnBirOncekiSatis.setVisibility(View.GONE);
                        LinearLayout lnCari = myView.findViewById(R.id.lnCari);
                        lnCari.setVisibility(View.GONE);

                        //TextInputLayout txtFiyat2Ln = myView.findViewById(R.id.txtFiyat2Ln);
                        //txtFiyat2Ln.setVisibility(View.GONE);
                        TextInputLayout txtSatisLn = myView.findViewById(R.id.txtSatisLn);

                        //btnGetStokKod.setVisibility(View.GONE);
                        //chkIceren.setVisibility(View.GONE);
                        btnStokKodCopy.setVisibility(View.GONE);
                        btnAraCopy.setVisibility(View.GONE);
                        btnBarkodOkuCopy.setVisibility(View.GONE);
                        btntxtStokAdiCopy.setVisibility(View.GONE);
                        btntxtSatisCopy.setVisibility(View.GONE);
                        //txtFiyat2.setVisibility(View.GONE);
                        txtTanimLinki.setVisibility(View.GONE);
                        btnFiyatDegisimHareketleri.setVisibility(View.GONE);
                        txtStokAdi.setSelectAllOnFocus(false);
                        txtStokKod.setSelectAllOnFocus(false);
                        txtArama.setSelectAllOnFocus(false);
                        txtBarkod.setSelectAllOnFocus(false);
                        txtSatis.setSelectAllOnFocus(false);
                        txtEtiketMiktar.setSelectAllOnFocus(false);

                        break;
                }
            }
        }

        btnYazdir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

             /*   String ithal = "", barkod = "";
                STOK_KARTLARI stok = stokRepo.getStokByStokRecno(txtStokRecno.getText().toString());
                if (!stok.getStok_barkod1().startsWith("869")) {
                    ithal = "[L]  <font size='normal'>ITHAL</font>";
                }

                if (stok.getStok_barkod1().length() == 13) {
                    barkod = "[R]<barcode type='ean13' height='7'>" + txtBarkod.getText().toString().trim() + "</barcode>\n";
                } else if (stok.getStok_barkod1().length() == 8) {
                    barkod = "[R]<barcode type='ean8' height='7'>" + txtBarkod.getText().toString().trim() + "</barcode>\n";
                } else {
                    barkod = "[R]<barcode type='ean13' height='7'>" + txtBarkod.getText().toString().trim() + "</barcode>\n";
                }

                String stokAdi = HelpersRepository.TurkishKarakterTranslate(txtStokAdi.getText().toString().trim());

                if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.BLUETOOTH) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.BLUETOOTH}, 1);
                } else {
                    EscPosPrinter printer = null;
                    try {

                        if (stok.getStok_barkod1().startsWith("869")) {
                            printer = new EscPosPrinter(BluetoothPrintersConnections.selectFirstPaired(), 203, 30f, 1, new EscPosCharsetEncoding("utf-8", 48));
                            printer.printFormattedTextAndCut(
                                    //"[C]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, getApplicationContext().getResources().getDrawableForDensity(R.drawable.printer2, DisplayMetrics.DENSITY_LOW)) + "</img>\n" +
                                    "[C]----------------------------------------------" +
                                            "[C]<b><font size='wide'>" + stokAdi + "</font></b>[C]" +
                                            "[L]\n" +
                                            "[R]            <b><font size='big-4'>" + String.format("%.2f", Double.valueOf(txtSatis.getText().toString().trim())) + "</font>TL</b>\n" +
                                            "[L]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, context.getResources().getDrawableForDensity(R.drawable.yerli_uretim
                                            , DisplayMetrics.DENSITY_MEDIUM)) + "</img>\n" +
                                            ithal +
                                            "\n" +
                                            barkod +
                                            "[C]--------------------------------------------"
                            );
                        } else {
                            printer = new EscPosPrinter(BluetoothPrintersConnections.selectFirstPaired(), 203, 30f, 1, new EscPosCharsetEncoding("utf-8", 48));
                            printer.printFormattedTextAndCut(
                                    //"[C]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, getApplicationContext().getResources().getDrawableForDensity(R.drawable.printer2, DisplayMetrics.DENSITY_LOW)) + "</img>\n" +
                                    "[C]----------------------------------------------" +
                                            "[C]<b><font size='wide'>" + stokAdi + "</font></b>[C]" +
                                            "[L]\n" +
                                            "[R]            <b><font size='big-4'>" + String.format("%.2f", Double.valueOf(txtSatis.getText().toString().trim())) + "</font>TL</b>\n" +
                                            ithal +
                                            "\n" +
                                            barkod +
                                            "[C]--------------------------------------------"
                            );
                        }


                        printer.disconnectPrinter();
                    } catch (EscPosConnectionException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Broken connection")
                                .setMessage(e.getMessage())
                                .show();
                    } catch (EscPosParserException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Invalid formatted text")
                                .setMessage(e.getMessage())
                                .show();
                    } catch (EscPosEncodingException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Bad selected encoding")
                                .setMessage(e.getMessage())
                                .show();
                    } catch (EscPosBarcodeException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Invalid barcode")
                                .setMessage(e.getMessage())
                                .show();
                    }
                }*/


                if (yetkisiz) {
                    EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), txtBarkod.getText().toString(), "", txtEtiketMiktar.getText().toString());
                    return;
                }
                List<DIZAYNLAR> _dizaynList = stokRepo.getDizaynList();
                AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                builderSingle.setTitle("Dizayn Seçiniz:-");


                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_item);

                for (DIZAYNLAR dd :
                        _dizaynList) {
                    arrayAdapter.add(dd.getAdi().trim() + " " + dd.getYazici().trim());
                }
                arrayAdapter.add("bluetooth printers ");

                builderSingle.setNegativeButton("Vazgeç", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String strName = arrayAdapter.getItem(which);

                        if (strName.equals("bluetooth printers ")) {

                            try {
                                getRequiredPermissions();
                                findBT();
                                openBT("BlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth PrinterBlueTooth Printer", "test", "test");
                                closeBT();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }

                            return;
                        }


                        for (DIZAYNLAR dd :
                                _dizaynList) {
                            String name = dd.getAdi().trim() + " " + dd.getYazici().trim();

                            if (name.equals(strName)) {
                                if (!dd.isSor()) {
                                    stokRepo.etiketBasV2(stokModel.getStok_barkod1(), dd.getAdi().trim(), txtEtiketMiktar.getText().toString());
                                } else {
                                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                            .setTitleText("Dikkat!")
                                            .setContentText("Yazdırmak istediğinizden emin misiniz?")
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
                                                    stokRepo.etiketBasV2(stokModel.getStok_barkod1(), dd.getAdi().trim(), txtEtiketMiktar.getText().toString());
                                                    sweetAlertDialog.cancel();
                                                }
                                            })
                                            .show();
                                }
                            }
                        }

                        txtEtiketMiktar.setText("1");
                        dialog.dismiss();
                        txtBarkod.requestFocus();
                    }
                });
                builderSingle.show();


            }
        });

        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

             /*   String ithal = "", barkod = "";
                STOK_KARTLARI stok = stokRepo.getStokByStokRecno(txtStokRecno.getText().toString());
                if (!stok.getStok_barkod1().startsWith("869")) {
                    ithal = "[L]  <font size='normal'>ITHAL</font>";
                }

                if (stok.getStok_barkod1().length() == 13) {
                    barkod = "[R]<barcode type='ean13' height='7'>" + txtBarkod.getText().toString().trim() + "</barcode>\n";
                } else if (stok.getStok_barkod1().length() == 8) {
                    barkod = "[R]<barcode type='ean8' height='7'>" + txtBarkod.getText().toString().trim() + "</barcode>\n";
                } else {
                    barkod = "[R]<barcode type='ean13' height='7'>" + txtBarkod.getText().toString().trim() + "</barcode>\n";
                }

                String stokAdi = HelpersRepository.TurkishKarakterTranslate(txtStokAdi.getText().toString().trim());

                if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.BLUETOOTH) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.BLUETOOTH}, 1);
                } else {
                    EscPosPrinter printer = null;
                    try {

                        if (stok.getStok_barkod1().startsWith("869")) {
                            printer = new EscPosPrinter(BluetoothPrintersConnections.selectFirstPaired(), 203, 30f, 1, new EscPosCharsetEncoding("utf-8", 48));
                            printer.printFormattedTextAndCut(
                                    //"[C]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, getApplicationContext().getResources().getDrawableForDensity(R.drawable.printer2, DisplayMetrics.DENSITY_LOW)) + "</img>\n" +
                                    "[C]----------------------------------------------" +
                                            "[C]<b><font size='wide'>" + stokAdi + "</font></b>[C]" +
                                            "[L]\n" +
                                            "[R]            <b><font size='big-4'>" + String.format("%.2f", Double.valueOf(txtSatis.getText().toString().trim())) + "</font>TL</b>\n" +
                                            "[L]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, context.getResources().getDrawableForDensity(R.drawable.yerli_uretim
                                            , DisplayMetrics.DENSITY_MEDIUM)) + "</img>\n" +
                                            ithal +
                                            "\n" +
                                            barkod +
                                            "[C]--------------------------------------------"
                            );
                        } else {
                            printer = new EscPosPrinter(BluetoothPrintersConnections.selectFirstPaired(), 203, 30f, 1, new EscPosCharsetEncoding("utf-8", 48));
                            printer.printFormattedTextAndCut(
                                    //"[C]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, getApplicationContext().getResources().getDrawableForDensity(R.drawable.printer2, DisplayMetrics.DENSITY_LOW)) + "</img>\n" +
                                    "[C]----------------------------------------------" +
                                            "[C]<b><font size='wide'>" + stokAdi + "</font></b>[C]" +
                                            "[L]\n" +
                                            "[R]            <b><font size='big-4'>" + String.format("%.2f", Double.valueOf(txtSatis.getText().toString().trim())) + "</font>TL</b>\n" +
                                            ithal +
                                            "\n" +
                                            barkod +
                                            "[C]--------------------------------------------"
                            );
                        }


                        printer.disconnectPrinter();
                    } catch (EscPosConnectionException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Broken connection")
                                .setMessage(e.getMessage())
                                .show();
                    } catch (EscPosParserException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Invalid formatted text")
                                .setMessage(e.getMessage())
                                .show();
                    } catch (EscPosEncodingException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Bad selected encoding")
                                .setMessage(e.getMessage())
                                .show();
                    } catch (EscPosBarcodeException e) {
                        e.printStackTrace();
                        new AlertDialog.Builder(getActivity())
                                .setTitle("Invalid barcode")
                                .setMessage(e.getMessage())
                                .show();
                    }
                }*/


                if (yetkisiz) {
                    EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), txtBarkod.getText().toString(), "", txtEtiketMiktar.getText().toString());
                    return;
                }
                List<DIZAYNLAR> _dizaynList = stokRepo.getDizaynList();
                AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                builderSingle.setTitle("Dizayn Seçiniz:-");


                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_item);

                for (DIZAYNLAR dd :
                        _dizaynList) {
                    arrayAdapter.add(dd.getAdi().trim() + " " + dd.getYazici().trim());
                }


                builderSingle.setNegativeButton("Vazgeç", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String strName = arrayAdapter.getItem(which);


                        for (DIZAYNLAR dd :
                                _dizaynList) {
                            String name = dd.getAdi().trim() + " " + dd.getYazici().trim();

                            if (name.equals(strName)) {
                                if (!dd.isSor()) {
                                    EtiketResult resultEtiket = stokRepo.etiketBasPDF(stokModel.getStok_barkod1(), dd.getAdi().trim(), txtEtiketMiktar.getText().toString());
                                    if (resultEtiket.isStatus()) {
                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                        intent.setDataAndType(Uri.parse(resultEtiket.getMessage()), "application/pdf");
                                        intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                                        // Check if Chrome is installed
                                        intent.setPackage("com.android.chrome");
                                        try {
                                            startActivity(intent);
                                        } catch (ActivityNotFoundException e) {
                                            // If Chrome is not installed, open with available PDF viewer
                                            intent.setPackage(null);
                                            startActivity(intent);
                                        }
                                    }
                                } else {
                                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                            .setTitleText("Dikkat!")
                                            .setContentText("Yazdırmak istediğinizden emin misiniz?")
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
                                                    EtiketResult resultEtiket = stokRepo.etiketBasPDF(stokModel.getStok_barkod1(), dd.getAdi().trim(), txtEtiketMiktar.getText().toString());
                                                    if (resultEtiket.isStatus()) {
                                                        Intent intent = new Intent(Intent.ACTION_VIEW);
                                                        intent.setDataAndType(Uri.parse(resultEtiket.getMessage()), "application/pdf");
                                                        intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                                                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                                                        // Check if Chrome is installed
                                                        intent.setPackage("com.android.chrome");
                                                    }
                                                    sweetAlertDialog.cancel();
                                                }
                                            })
                                            .show();
                                }
                            }
                        }

                        txtEtiketMiktar.setText("1");
                        dialog.dismiss();
                        txtBarkod.requestFocus();
                    }
                });
                builderSingle.show();


            }
        });

        btnHareket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<PetkomStokHareket> _stokHareket = null;

                if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString())) {
                    _stokHareket = stokRepo.getStokHareket(txtStokRecno.getText().toString());
                    final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                    dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                    Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);


                    ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                    StokHareketAdapter adaptor = new StokHareketAdapter(activity, _stokHareket, context);
                    exampleRecyclerView2.setAdapter(adaptor);

                    btnKapat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.dismiss();
                        }
                    });


                    dialog.show();
                }

            }
        });

        btnTemizle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = activity.getIntent();
                intent.putExtra("barkod", "");
                intent.putExtra("barkod2", "");
                activity.finish();
                startActivity(intent);
            }
        });

        btnA4Tekli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("A4 Tekli yazdırılacaktır.\n Onaylıyor musunuz?")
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
                                stokRepo.a4Tekli(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
                                sweetAlertDialog.cancel();

                            }
                        }).show();


            }
        });

        btnA4Ikili.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("A4 ikili yazdırılacaktır.\n Onaylıyor musunuz?")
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
                                stokRepo.a4Ikili(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
                                sweetAlertDialog.cancel();

                            }
                        }).show();


            }
        });

        btnA4Dortlu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("A4 dörtlü yazdırılacaktır.\n Onaylıyor musunuz?")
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
                                stokRepo.a4Dortlu(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
                                sweetAlertDialog.cancel();

                            }
                        }).show();

            }
        });

        btnReyonEtiket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = 1;
                if (!HelpersRepository.isEmptyString(txtEtiketMiktar.getText().toString()))
                    miktar = Integer.parseInt(txtEtiketMiktar.getText().toString());

                EtiketResult result = proRepo.etiketBas(txtBarkod.getText().toString(), miktar);
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (!HelpersRepository.isEmptyString(ARG_PARAM3)) {

                    if (ARG_PARAM3 == "FATURA") {
                        activity.finish();
                        //SiparisUrunFragment.sendData(txtBarkod.getText().toString());
                        ARG_PARAM3 = "";
                        return;
                    } else if (ARG_PARAM3 == "PLU") {
                        activity.finish();
                        ARG_PARAM3 = "";
                        return;
                    } else if (ARG_PARAM3 == "FIYAT_GOR") {
                        activity.finish();
                        ARG_PARAM3 = "";
                        return;
                    } else if (ARG_PARAM3 == "ETIKET_BAS") {
                        activity.finish();
                        ARG_PARAM3 = "";
                        return;
                    } else if (ARG_PARAM3 == "ActivityStokGiris") {
                        ActivityStokGiris.sendData2(txtBarkod.getText().toString());
                        activity.finish();
                        ARG_PARAM3 = "";

                        return;
                    } else if (ARG_PARAM3 == "StokDegisimOnayListAdapter") {

                        activity.finish();
                        ARG_PARAM3 = "";

                        return;
                    } else if (ARG_PARAM3 == "ActivityPluUrun") {
                        activity.finish();
                        ARG_PARAM3 = "";
                    }

                } else {
                    ARG_PARAM3 = "";
                    Intent intent = new Intent(activity, MainActivity.class);
                    startActivity(intent);
                }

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
                                if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString()))
                                    stok_recno = Integer.valueOf(txtStokRecno.getText().toString());

                                Kullanicilar k = HelpersRepository.isLogin();

                                Api2Result result = stokRepo.deleteStok(stok_recno, k.getKullanici());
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

                if (HelpersRepository.isEmptyString(txtStokAdi.getText().toString())) {
                    txtStokAdi.setError("Lütfen ürün adını giriniz...");
                    return;
                }


                StokModelView stokView = new StokModelView();
                stokView.setStok(formData());


                if (!HelpersRepository.isEmptyString(txtCariRecno.getText().toString())) {
                    stokView.setCari_recno(Integer.parseInt(txtCariRecno.getText().toString()));
                    if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                        stokView.setMiktar(Integer.parseInt(txtMiktar.getText().toString()));
                    else {
                        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                            stokView.setMiktar(Integer.parseInt(txtMiktar.getText().toString()));
                    }
                } else
                    stokView.setCari_recno(0);

                if (!HelpersRepository.isEmptyString(txtCikan.getText().toString()))
                    stokView.setCikan(Integer.parseInt(txtCikan.getText().toString()));

                if (!HelpersRepository.isEmptyString(FragmentStokResim.imagesArray)) {
                    stokView.setImages(FragmentStokResim.imagesArray);
                }

                if (!HelpersRepository.isEmptyString(txtPcTusReyonRecno.getText().toString())) {
                    stokView.setPctus_reyon(Integer.valueOf(txtPcTusReyonRecno.getText().toString()));
                }
                Gson gson = new Gson();
                String json = gson.toJson(stokView);
                Api2Result result = stokRepo.postStok(stokView);

                if (result == null) {
                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Hata!")
                            .setContentText("Bişeyler ters gitti! Yöneticinize başvurun.")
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
                if (result.getStatus().equals("success")) {
                    FragmentStokResim.imagesArray = null;

                    if (!HelpersRepository.isEmptyString(ARG_PARAM3)) {
                        /*activity.finish();
                        SiparisUrunFragment.sendData(txtBarkod.getText().toString());
                        ARG_PARAM3 = "";
                        return;*/
                        if (ARG_PARAM3 == "FATURA") {
                            activity.finish();
                            //SiparisUrunFragment.sendData(txtBarkod.getText().toString());
                            ARG_PARAM3 = "";
                            return;
                        } else if (ARG_PARAM3 == "PLU") {
                            activity.finish();
                            ARG_PARAM3 = "";
                            return;
                        } else if (ARG_PARAM3 == "FIYAT_GOR") {
                            activity.finish();
                            ARG_PARAM3 = "";
                            return;
                        } else if (ARG_PARAM3 == "ETIKET_BAS") {
                            activity.finish();
                            ARG_PARAM3 = "";
                            return;
                        } else if (ARG_PARAM3 == "ActivityStokGiris") {
                            ActivityStokGiris.sendData2(txtBarkod.getText().toString());
                            activity.finish();
                            ARG_PARAM3 = "";
                            return;
                        } else if (ARG_PARAM3 == "StokDegisimOnayListAdapter") {
                            StokDegisimRepository stokDegisimRepo = new StokDegisimRepository();
                            stokDegisimRepo.remove(stokView.getStok().getStok_barkod1());
                            activity.finish();
                            ARG_PARAM3 = "";
                            return;
                        }
                    }


                    _db.InserSonHareket(context, result.resultId, stokView.getStok().getStok_kod(), stokView.getStok().getStok_cinsi1());
                    if (chkOtoYazdir.isChecked()) {
                        //stokRepo.etiketBasV2(stokView.getStok().getStok_barkod1(), ayarlar.getYazici_adi().trim(), txtEtiketMiktar.getText().toString());
                    }
                    //Toast.makeText(context, "Kayıt Tamamlandı", Toast.LENGTH_SHORT).show();
                    Intent intent = activity.getIntent();
                    intent.putExtra("barkod", "");
                    intent.putExtra("barkod2", "");
                    activity.finish();
                    startActivity(intent);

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
        });

        btnSonBarkod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Api2Result apiResult = null;
                String birimStr = birimAutoTV.getText().toString();
                if (HelpersRepository.isEmptyString(birimAutoTV.getText().toString()))
                    apiResult = stokRepo.getSonBarkod();
                else if (birimAutoTV.getText().toString().equals("KG"))
                    apiResult = stokRepo.getSonTeraziBarkod();
                else
                    apiResult = stokRepo.getSonBarkod();

                if (apiResult == null) {
                    Toast.makeText(activity, "Son Barkod Çekilemedi", Toast.LENGTH_SHORT).show();
                    return;
                }
                long barkod = Long.valueOf(apiResult.getStok_barkod());
                txtBarkod.setText(String.valueOf(barkod));
            }
        });

        btnEtiket20x20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stokRepo.etiketBas20x20(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
            }
        });

        btnEtiket20x202.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stokRepo.etiketBas20x202(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
            }
        });

        btnEtiket20x203.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stokRepo.etiketBas20x203(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
            }
        });

        btnEtiket20x10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                stokRepo.etiketBas20x10(stokModel.getStok_barkod1(), txtEtiketMiktar.getText().toString());
            }
        });

        btnKategoriSec.setOnClickListener(new View.OnClickListener() {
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
                        if (_kategoriView == null) {
                            dialog.dismiss();
                            return;
                        }
                        txtKategoriPath.setText(_kategoriView.getReyon_adi());
                        txtReyonKod.setText(_kategoriView.getReyon_kod());

                        dialog.dismiss();

                    }
                });

                txtArama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        btnAltKategoriSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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
                        txtGrupKod.setText(_altKategoriView.getGrup_reyon_kod());

                        dialog.dismiss();

                    }
                });

                txtArama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        btnBarkodOku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "FragmentStok";
                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnStokAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String tip = "";
                if (chkIceren.isChecked())
                    tip = "i";
                else
                    tip = "b";

                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Arama")
                            .setContentText("Arama değer giriniz...")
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


                List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(txtArama.getText().toString(), tip);

                if (_stokKart == null) {
                    Toast.makeText(context, "Stok bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (_stokKart.size() == 0) {
                    Toast.makeText(context, "Stok bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (_stokKart.size() == 1) {
                    for (STOK_KARTLARI ss :
                            _stokKart) {
                        loadData(ss);
                        return;
                    }
                }


                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                StokListesiAdapter3 adaptor = new StokListesiAdapter3(activity, _stokKart, context);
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
                        STOK_KARTLARI _views = _stokKart.get(i);
                        loadData(_views);
                        dialog.dismiss();

                    }
                });


                dialog.show();
            }
        });

        btnCariEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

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
                        txtCariUnvan.setText(_views.getCari_unvan1());
                        txtCariRecno.setText(String.valueOf(_views.getCari_recno()));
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

        btnBarkodOku2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod2";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod3";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod4";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod5";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod6";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod7";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod8";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod9";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnBarkodOku10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "barkod10";

                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        chkOtoYazdir.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if (b) {
                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText("Uyarı!")
                            .setContentText("Otomatik yazdırı işaretlediniz, her kayıtta otomatik yazdıracaktır. İşlemi Onaylıyor musunuz?")
                            .setCancelText("Hayır")
                            .setConfirmText("Evet")
                            .showCancelButton(true)
                            .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sDialog) {
                                    sDialog.cancel();
                                    chkOtoYazdir.setChecked(false);
                                }
                            })
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {

                                    sweetAlertDialog.cancel();

                                    _db.InsertAyarlar(context, chkOtoYazdir.isChecked(), spnYaziciList.getSelectedItem().toString());

                                }
                            })
                            .show();
                } else {
                    _db.InsertAyarlar(context, chkOtoYazdir.isChecked(), spnYaziciList.getSelectedItem().toString());
                }
            }
        });

        txtBarkod.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(txtBarkod.getText().toString(), "");
                            if (_stokKart == null) {
                                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                        .setTitleText("Arama!")
                                        .setContentText(txtBarkod.getText().toString() + " Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                                        .setCancelText("Hayır")
                                        .setConfirmText("Evet")
                                        .showCancelButton(true)
                                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sDialog) {
                                                sDialog.cancel();
                                                Intent intent = activity.getIntent();
                                                activity.finish();
                                                activity.startActivity(intent);
                                            }
                                        })
                                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                                sweetAlertDialog.cancel();
                                                Intent intent = activity.getIntent();
                                                intent.putExtra("barkod2", txtBarkod.getText().toString());
                                                activity.finish();
                                                activity.startActivity(intent);


                                            }
                                        }).show();

                            }

                            if (_stokKart.size() == 0) {

                                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                        .setTitleText("Arama!")
                                        .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                                        .setCancelText("Hayır")
                                        .setConfirmText("Evet")
                                        .showCancelButton(true)
                                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sDialog) {
                                                sDialog.cancel();
                                                Intent intent = activity.getIntent();
                                                activity.finish();
                                                activity.startActivity(intent);
                                            }
                                        })
                                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                                sweetAlertDialog.cancel();
                                                Intent intent = activity.getIntent();
                                                intent.putExtra("barkod2", txtBarkod.getText().toString());
                                                activity.finish();
                                                activity.startActivity(intent);


                                            }
                                        }).show();


                            }

                            for (STOK_KARTLARI ss :
                                    _stokKart) {
                                loadData(ss);
                                /*if (chkOtoYazdir.isChecked()) {
                                    stokRepo.etiketBasV2(ss.getStok_barkod1(), ayarlar.getYazici_adi().trim(), txtEtiketMiktar.getText().toString());
                                }*/
                            }
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });
        txtSatis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtSatis.requestFocus();
                txtSatis.selectAll();
            }
        });

        txtFiyat2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtFiyat2.requestFocus();
                txtFiyat2.selectAll();
            }
        });


        txtBarkod2.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod2.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod2.getText().toString(), "barkod2");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod3.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod3.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod3.getText().toString(), "barkod3");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod4.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod4.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod4.getText().toString(), "barkod4");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod5.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod5.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod5.getText().toString(), "barkod5");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod6.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod6.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod6.getText().toString(), "barkod6");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });


        txtBarkod7.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod7.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod7.getText().toString(), "barkod7");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod8.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod8.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod8.getText().toString(), "barkod8");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod9.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod9.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod9.getText().toString(), "barkod9");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtBarkod10.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod10.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendDataBarkodV2(txtBarkod10.getText().toString(), "barkod10");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });


        Bundle extras = activity.getIntent().getExtras();
        if (extras != null) {
            String barkods = extras.getString("barkod");
            String kod = extras.getString("kod");
            Double fiyat = extras.getDouble("fiyat");
            String ad = extras.getString("ad");
            String activity = extras.getString("activity");
            activityResult = activity;
            if (!HelpersRepository.isEmptyString(barkods)) {
                txtArama.setText(barkods);

                if (!HelpersRepository.isEmptyString(kod)) {
                    txtStokKod.setText(kod);
                    txtBarkod.setText(barkods);
                }
                if (fiyat != 0) {
                    txtSatis.setText(String.valueOf(fiyat));
                }
                if (!HelpersRepository.isEmptyString(ad)) {
                    txtStokAdi.setText(String.valueOf(ad));
                }

            } else {
                String barkods2 = extras.getString("barkod2");
                if (!HelpersRepository.isEmptyString(barkods2)) {
                    txtBarkod.setText(barkods2);
                    //btnStokAra.performClick();

                }
            }


        }


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            String[] permissions = {
                    Manifest.permission.BLUETOOTH_CONNECT,
                    Manifest.permission.BLUETOOTH_SCAN
            };

            ActivityCompat.requestPermissions(activity, permissions, 1);
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            // For Android 6–11: need location permission for BLE
            String[] permissions = {
                    Manifest.permission.ACCESS_FINE_LOCATION
            };
            ActivityCompat.requestPermissions(activity, permissions, 1);
        }

        return myView;
    }

    private ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(getActivity());
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }

    public static void sendData(String barkod, String urun_adi, String stokkod, double fiyat) {

        txtStokAdi.setText(urun_adi);
        txtBarkod.setText(barkod);
        txtStokKod.setText(stokkod);
        txtSatis.setText(String.valueOf(fiyat));
    }

    public static void sendDataBarkod(String resultData, String barkod) {

        //txtBarkod.setText(resultData);
        List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(resultData, "i");
        if (barkod == "FragmentStok") {

            if (_stokKart == null) {
                HelpersRepository.beeep(activity);
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Arama!")
                        .setContentText("Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                                Intent intent = activity.getIntent();
                                activity.finish();
                                activity.startActivity(intent);
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                Intent intent = activity.getIntent();
                                intent.putExtra("barkod", resultData);
                                activity.finish();
                                activity.startActivity(intent);


                            }
                        }).show();

            }

            if (_stokKart.size() == 0) {
                HelpersRepository.beeep(activity);
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Arama!")
                        .setContentText("Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                                Intent intent = activity.getIntent();
                                activity.finish();
                                activity.startActivity(intent);
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                Intent intent = activity.getIntent();
                                intent.putExtra("barkod2", resultData);
                                activity.finish();
                                activity.startActivity(intent);


                            }
                        }).show();

                return;
            }

            for (STOK_KARTLARI ss :
                    _stokKart) {
                loadData(ss);
            }

            return;
        }

        if (barkod == "barkod2") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod2.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod2.setText(resultData);
                btnBarkodOku3.callOnClick();
            }


        }

        if (barkod == "barkod3") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod3.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod3.setText(resultData);
                btnBarkodOku4.callOnClick();
            }


        }

        if (barkod == "barkod4") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod4.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod4.setText(resultData);
                btnBarkodOku5.callOnClick();
            }

        }

        if (barkod == "barkod5") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod5.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod5.setText(resultData);
                btnBarkodOku6.callOnClick();
            }

        }

        if (barkod == "barkod6") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod6.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod6.setText(resultData);
                btnBarkodOku7.callOnClick();
            }

        }

        if (barkod == "barkod7") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod7.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod7.setText(resultData);
                btnBarkodOku8.callOnClick();
            }


        }

        if (barkod == "barkod8") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod8.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod8.setText(resultData);
                btnBarkodOku9.callOnClick();
            }


        }

        if (barkod == "barkod9") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod9.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod9.setText(resultData);
                btnBarkodOku10.callOnClick();
            }


        }

        if (barkod == "barkod10") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod10.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod10.setText(resultData);
            }


        }


    }

    public static void sendDataBarkodV2(String resultData, String barkod) {

        //txtBarkod.setText(resultData);
        List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(resultData, "i");
        if (barkod == "FragmentStok") {

            if (_stokKart == null) {
                HelpersRepository.beeep(activity);
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Arama!")
                        .setContentText("Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                                Intent intent = activity.getIntent();
                                activity.finish();
                                activity.startActivity(intent);
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                Intent intent = activity.getIntent();
                                intent.putExtra("barkod", resultData);
                                activity.finish();
                                activity.startActivity(intent);


                            }
                        }).show();

            }

            if (_stokKart.size() == 0) {
                HelpersRepository.beeep(activity);
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Arama!")
                        .setContentText("Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                                Intent intent = activity.getIntent();
                                activity.finish();
                                activity.startActivity(intent);
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                Intent intent = activity.getIntent();
                                intent.putExtra("barkod2", resultData);
                                activity.finish();
                                activity.startActivity(intent);


                            }
                        }).show();

                return;
            }

            for (STOK_KARTLARI ss :
                    _stokKart) {
                loadData(ss);
            }

            return;
        }

        if (barkod == "barkod2") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod2.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod2.setText(resultData);
            }


        }

        if (barkod == "barkod3") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod3.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod3.setText(resultData);
            }


        }

        if (barkod == "barkod4") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod4.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod4.setText(resultData);
            }

        }

        if (barkod == "barkod5") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod5.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod5.setText(resultData);
            }

        }

        if (barkod == "barkod6") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod6.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod6.setText(resultData);
            }

        }

        if (barkod == "barkod7") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod7.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod7.setText(resultData);
            }


        }

        if (barkod == "barkod8") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod8.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod8.setText(resultData);
            }


        }

        if (barkod == "barkod9") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod9.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod9.setText(resultData);
            }


        }

        if (barkod == "barkod10") {

            if (_stokKart != null && _stokKart.size() > 0) {
                HelpersRepository.beeep(activity);
                txtBarkod10.setText("");
                /*new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                        .setTitleText("Arama")
                        .setContentText(resultData + " Barkod daha önceden kaydedilmiş")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                                txtBarkod2.setText("");
                            }
                        })
                        .show();*/

                return;
            } else {
                txtBarkod10.setText(resultData);
            }


        }


    }

    public static void sendDataBarkodInput(String resultData) {
        txtBarkod.setText(resultData);

    }


    public static void loadData(STOK_KARTLARI stok) {

        stokModel = stok;
        txtKategoriPath.setText(stok.getStok_reyon());
        txtAltKategori.setText(stok.getStok_grup());
        txtBarkod.setText(stok.getStok_barkod1());
        txtBarkod2.setText(stok.getStok_barkod2());
        txtBarkod3.setText(stok.getStok_barkod3());
        txtBarkod4.setText(stok.getStok_barkod4());
        txtBarkod5.setText(stok.getStok_barkod5());
        txtBarkod6.setText(stok.getStok_barkod6());
        txtBarkod7.setText(stok.getStok_barkod7());
        txtBarkod8.setText(stok.getStok_barkod8());
        txtBarkod9.setText(stok.getStok_barkod9());
        txtBarkod10.setText(stok.getStok_barkod10());
        txtStokAdi.setText(stok.getStok_cinsi1());
        txtStokKod.setText(stok.getStok_kod());
        txtAlis.setText(String.valueOf(stok.getStok_alis()));
        txtSatis.setText(String.valueOf(stok.getStok_fiyati1()));
        txtStokRecno.setText(String.valueOf(stok.getStok_recno()));
        txtCariUnvan.setText(stok.getCari_unvan());
        txtCariRecno.setText(String.valueOf(stok.getCari_recno()));
        txtNot.setText(stok.getStok_not());
        txtPcTusReyonRecno.setText(String.valueOf(stok.getPctus_reyon_recno()));
        txtPcTusUrunRecno.setText(String.valueOf(stok.getPctus_recno()));
        txtOncekiSatis.setText(String.valueOf(stok.getStok_on_satis()));
        birimAutoTV.setText(stok.getStok_birim1());
        txtKdv.setText(String.valueOf(stok.getStok_satis_kdv()));
        txtMarka.setText(stok.getStok_marka());

        if (stok.getStok_bakiye() != 0)
            txtEnvanter.setText(String.valueOf(stok.getStok_bakiye()));
        else
            txtEnvanter.setText("");

        txtReyonKod.setText(stok.getStok_reyonkod());
        txtGrupKod.setText(stok.getStok_grupkod());
        txtFiyat2.setText(String.valueOf(stok.getStok_fiyati2()));
        txtFiyat3.setText(String.valueOf(stok.getStok_fiyati3()));
        txtTanimLinki.setText(stok.getStok_resim2_url());
        txtKoliMiktar.setText(String.valueOf(stok.getStok_birim2_mik()));
        txtPaketMiktar.setText(String.valueOf(stok.getStok_birim3_mik()));
        txtOzelKod.setText(stok.getStok_ozelkod1());
        txtMaliyet.setText(String.valueOf(stok.getStok_maliyet()));
        FragmentStokResim.sendImageData(stokModel);
        FragmentStokResim.stok_recno = stokModel.getStok_recno();
        FragmentStokResim.stok_kod = stokModel.getStok_kod();
        FragmentStokResim.sendPluReyon(stokModel.getPctus_reyon_adi(), stokModel.getPctus_recno());

        txtBarkod.performClick();
    }

    public static STOK_KARTLARI formData() {
        STOK_KARTLARI stokKart = new STOK_KARTLARI();
        Date currentTime = Calendar.getInstance().getTime();
        double alis_fiyat = 0, satis_fiyat = 0, satis_fiyat2 = 0, satis_fiyat3 = 0, maliyet = 0;
        int kdv = 0;
        if (!HelpersRepository.isEmptyString(txtAlis.getText().toString()))
            alis_fiyat = Double.parseDouble(txtAlis.getText().toString());
        if (!HelpersRepository.isEmptyString(txtSatis.getText().toString()))
            satis_fiyat = Double.parseDouble(txtSatis.getText().toString());
        if (!HelpersRepository.isEmptyString(txtKdv.getText().toString()))
            kdv = Integer.parseInt(txtKdv.getText().toString());
        if (!HelpersRepository.isEmptyString(txtMaliyet.getText().toString()))
            maliyet = Double.parseDouble(txtMaliyet.getText().toString());

        String ss = txtFiyat2.getText().toString();

        if (!HelpersRepository.isEmptyString(txtFiyat2.getText().toString()))
            satis_fiyat2 = Double.parseDouble(txtFiyat2.getText().toString());

        if (!HelpersRepository.isEmptyString(txtFiyat3.getText().toString()))
            satis_fiyat3 = Double.parseDouble(txtFiyat3.getText().toString());


        stokKart.setStok_alis(alis_fiyat);
        stokKart.setStok_fiyati1(satis_fiyat);
        stokKart.setStok_fiyati2(satis_fiyat2);
        stokKart.setStok_fiyati3(satis_fiyat3);
        stokKart.setStok_reyon(txtKategoriPath.getText().toString());
        stokKart.setStok_reyonkod(txtReyonKod.getText().toString());
        stokKart.setStok_grup(txtAltKategori.getText().toString());
        stokKart.setStok_grupkod(txtGrupKod.getText().toString());
        stokKart.setStok_cinsi1(txtStokAdi.getText().toString());
        stokKart.setStok_barkod1(txtBarkod.getText().toString());
        stokKart.setStok_barkod2(txtBarkod2.getText().toString());
        stokKart.setStok_barkod3(txtBarkod3.getText().toString());
        stokKart.setStok_barkod4(txtBarkod4.getText().toString());
        stokKart.setStok_barkod5(txtBarkod5.getText().toString());
        stokKart.setStok_barkod6(txtBarkod6.getText().toString());
        stokKart.setStok_barkod7(txtBarkod7.getText().toString());
        stokKart.setStok_barkod8(txtBarkod8.getText().toString());
        stokKart.setStok_barkod9(txtBarkod9.getText().toString());
        stokKart.setStok_barkod10(txtBarkod10.getText().toString());
        stokKart.setStok_kod(txtStokKod.getText().toString());
        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer != null) {
            stokKart.setStok_kuladi(_plasiyer.getKullanici());
            stokKart.setStok_kulkod(_plasiyer.getKullanici());
            stokKart.setStok_kullanici(_plasiyer.getKullanici());
            stokKart.setStok_depo_kod(_plasiyer.getDepoKodu());
        } else {
            stokKart.setStok_kuladi("MOB");
            stokKart.setStok_kulkod("MOB");
            stokKart.setStok_kullanici("MOB");
        }


        stokKart.setStok_image_data(null);
        stokKart.setStok_not(txtNot.getText().toString());

        stokKart.setStok_marka(txtMarka.getText().toString());
        stokKart.setCari_kod("");
        stokKart.setStok_alisdursun(false);
        stokKart.setStok_alis_kdv(kdv);
        stokKart.setStok_alt_recno(0);
        stokKart.setStok_alt_urun("");
        stokKart.setStok_altgrup("");
        stokKart.setStok_altgrup2("");
        stokKart.setStok_altgrupkod("");
        stokKart.setStok_altgrupkod2("");
        stokKart.setStok_asorti(false);
        stokKart.setStok_bakiye(0);
        stokKart.setStok_barkod_tipi("");
        stokKart.setStok_beden("");
        stokKart.setStok_birim1(birimAutoTV.getText().toString());
        stokKart.setStok_birim2("");
        stokKart.setStok_birim2_barkod("");
        stokKart.setStok_birim2_fiy(0);
        stokKart.setStok_birim2_mik(0);
        stokKart.setStok_birim3("");
        stokKart.setStok_birim3_barkod("");
        stokKart.setStok_birim3_fiy(0);
        stokKart.setStok_birim3_mik(0);
        stokKart.setStok_cikan(0);
        stokKart.setStok_cinsi2("");
        stokKart.setStok_degisim_tarihi(null);
        stokKart.setStok_degisti(false);
        stokKart.setStok_departman("");
        stokKart.setStok_depo_kod("");
        stokKart.setStok_desi(0);
        stokKart.setStok_doviz_cinsi("");
        stokKart.setStok_firmakod("");
        stokKart.setStok_fiyat_grup("");

        stokKart.setStok_fiyati4(0);
        stokKart.setStok_fiyati5(0);
        stokKart.setStok_fiysor(false);
        stokKart.setStok_fth_formul1("");
        stokKart.setStok_fth_formul2("");
        stokKart.setStok_fth_formul3("");
        stokKart.setStok_gecici(null);
        stokKart.setStok_giren(0);
        stokKart.setStok_gizle(false);
        stokKart.setStok_gramaj(0);
        stokKart.setStok_gramaj_carpan(0);
        stokKart.setStok_havale_isk(0);
        stokKart.setStok_isk1(0);
        stokKart.setStok_isk2(0);
        stokKart.setStok_isk3(0);
        stokKart.setStok_iskontoyok(false);
        stokKart.setStok_ithal(false);
        stokKart.setStok_karmarj1(0);
        stokKart.setStok_karmarj2(0);
        stokKart.setStok_karmarj3(0);
        stokKart.setStok_kilitli(false);
        stokKart.setStok_kolibarkod("");
        stokKart.setStok_kons_tarihi2(null);
        stokKart.setStok_maliyet(maliyet);
        stokKart.setStok_marka("");
        stokKart.setStok_marka2("");
        stokKart.setStok_merkez_recno(0);
        stokKart.setStok_model_kod("");
        stokKart.setStok_mutfak_tip("");
        stokKart.setStok_mutfak_tip2("");
        stokKart.setStok_mutfak_tip3("");
        stokKart.setStok_nodepo(false);
        stokKart.setStok_norm_isk(0);
        stokKart.setStok_on_alis(0);
        stokKart.setStok_on_maliyet(0);
        stokKart.setStok_on_satis(0);
        stokKart.setStok_oto_bir(0);
        stokKart.setStok_oto_bir2(0);
        stokKart.setStok_oto_urun(false);
        stokKart.setStok_ozelkod1(txtOzelKod.getText().toString());
        stokKart.setStok_ozelkod2("");
        stokKart.setStok_ozelkod3("");
        stokKart.setStok_ozelkod4("");
        stokKart.setStok_ozelkod5("");
        stokKart.setStok_ozelkod6("");
        stokKart.setStok_ozelkod7("");
        stokKart.setStok_pisir(false);
        stokKart.setStok_plasiyerkodu("");
        stokKart.setStok_plu_no(0);
        stokKart.setStok_raf_bolen(0);
        stokKart.setStok_raf_calibre(0);
        stokKart.setStok_raf_no("");
        stokKart.setStok_rafomru(0);
        stokKart.setStok_rapordayok(false);
        stokKart.setStok_rectarih(null);
        stokKart.setStok_renk("");
        stokKart.setStok_renk_no(0);

        if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString()))
            stokKart.setStok_recno(Integer.valueOf(txtStokRecno.getText().toString()));

        stokKart.setStok_resim("");
        stokKart.setStok_resim1_url("");
        stokKart.setStok_resim2_url(txtTanimLinki.getText().toString());
        stokKart.setStok_resim3_url("");
        stokKart.setStok_resim4_url("");
        stokKart.setStok_satis_kdv(kdv);
        stokKart.setStok_satisdursun(false);
        stokKart.setStok_sec(false);
        stokKart.setStok_serino("");
        stokKart.setStok_sezon("");
        stokKart.setStok_temin("");
        stokKart.setStok_terazi(false);
        stokKart.setStok_tevkifat_oran("");
        stokKart.setStok_toptan_kdv(kdv);
        stokKart.setStok_web_kod("");
        stokKart.setStok_ysepet_fiy(0);
        stokKart.setStok_ysepet_id("");
        stokKart.setStok_ysepet_idi("");


        if (!HelpersRepository.isEmptyString(txtPaketMiktar.getText().toString())) {
            stokKart.setStok_birim3("Paket");
            stokKart.setStok_birim3_mik(Double.parseDouble(txtPaketMiktar.getText().toString()));
        }


        if (!HelpersRepository.isEmptyString(txtKoliMiktar.getText().toString()))
            if (txtKoliMiktar.getText().toString() != "0.0") {

                String miktarKoli = txtKoliMiktar.getText().toString().replace(".0", "");
                stokKart.setStok_birim2_mik(Integer.valueOf(miktarKoli));
            }


        return stokKart;
    }

    public static void Kaydet() {
        btnKaydet.callOnClick();
    }

    public static void sendPcTusRecno(int _recno) {
        PcTusReyonRecno = _recno;
        txtPcTusReyonRecno.setText(String.valueOf(_recno));

    }

    private static ArrayList<String> getBirim() {
        ArrayList<String> _birimList = new ArrayList<>();
        _birimList.add("ADET");
        _birimList.add("KG");
        _birimList.add("MT");
        return _birimList;
    }


    @Override
    public void onCreateContextMenu(@NonNull ContextMenu menu, @NonNull View v, @Nullable ContextMenu.ContextMenuInfo menuInfo) {
        MenuInflater inflater = getActivity().getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) menuInfo;
        menu.setHeaderTitle("title");
    }

    public interface OnBluetoothPermissionsGranted {
        void onPermissionsGranted();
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

                    // RPP300 is the name of the bluetooth printer device
                    // we got this name from the list of paired devices
                    if (device.getName().equals("FATURA")) {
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
            Toast.makeText(getActivity(), "Bluetooth Açıldı", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(getActivity(), e.getMessage(), Toast.LENGTH_SHORT).show();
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
            return new String[]{Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT};
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && targetSdkVersion >= Build.VERSION_CODES.Q) {
            return new String[]{Manifest.permission.ACCESS_FINE_LOCATION};
        } else return new String[]{Manifest.permission.ACCESS_COARSE_LOCATION};
    }

}