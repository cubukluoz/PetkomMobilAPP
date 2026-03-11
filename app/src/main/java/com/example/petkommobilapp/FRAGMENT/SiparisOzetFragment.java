package com.example.petkommobilapp.FRAGMENT;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import com.example.petkommobilapp.ActivityTahsilatTediye;
import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.DATA.Fatura;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.MainActivity;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.DepoRepository;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import cn.pedant.SweetAlert.SweetAlertDialog;


public class SiparisOzetFragment extends Fragment {
    public static Activity activity_;
    View myView;
    static BluetoothAdapter mBluetoothAdapter;
    static BluetoothSocket mmSocket;
    static BluetoothDevice mmDevice;
    OutputStream mmOutputStream;
    InputStream mmInputStream;
    Thread workerThread;

    byte[] readBuffer;
    int readBufferPosition;
    volatile boolean stopWorker;
    FaturaView faturaView;
    public static TextView txtAraToplam;
    public static TextView txtIskontoTutar;
    public static TextView txtKdvTutar;
    public static TextView txtYekun;
    public static TextView txtGenelToplam;
    private Button btnKayit, btnTahsilat, btnYazdir, btnYeni, btnKapat;
    FaturaRepository fatRepo;

    DepoRepository depoRepo;

    public static String pdf;
    double oncekiBakiye;
    double sonrakiBakiye;


    /*   public InternalBaseFragment(Context context, LayoutMode layoutMode) {
           super(context, layoutMode);
           this.moduleManager = NSDKModuleManagerImpl.getInstance();
       }*/
    public SiparisOzetFragment() {

    }

    private static double Nakit = 0;
    private static double KrediKarti = 0;

    public static SiparisOzetFragment newInstance(String param1, String param2) {
        SiparisOzetFragment fragment = new SiparisOzetFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onStart() {
        /*SiparisUrunFragment._hareket = null;
        SiparisCariFragment.cariHesap = null;
        SiparisCariFragment.tip = "";
        SiparisCariFragment.belgeNo = "";

        Intent intent2 = getActivity().getIntent();
        getActivity().finish();
        startActivity(intent2);*/
        super.onStart();
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_siparis_ozet, container, false);
        fatRepo = new FaturaRepository();
        depoRepo = new DepoRepository();
        txtAraToplam = (TextView) myView.findViewById(R.id.txtAraToplam);
        txtIskontoTutar = (TextView) myView.findViewById(R.id.txtIskontoTutar);
        txtKdvTutar = (TextView) myView.findViewById(R.id.txtKdvTutar);
        txtYekun = (TextView) myView.findViewById(R.id.txtYekun);
        txtGenelToplam = (TextView) myView.findViewById(R.id.txtGenelToplam);
        btnKayit = (Button) myView.findViewById(R.id.btnKayit);
        btnTahsilat = (Button) myView.findViewById(R.id.btnTahsilat);
        btnYazdir = (Button) myView.findViewById(R.id.btnYazdir);
        btnYeni = (Button) myView.findViewById(R.id.btnYeni);
        btnKapat = (Button) myView.findViewById(R.id.btnKapat);

        checkBluetoothPermissions();
        SiparisUrunFragment.SendDataOzet();

        btnKayit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                //printByScript(getContext());

                try {

                    int siraNo = SiparisUrunFragment._hareket.size();
                    String[] tip = SiparisCariFragment.tip.split("-");
                    for (FaturaHareketView ff :
                            SiparisUrunFragment._hareket) {

                        ff.setFth_belgeno(SiparisCariFragment.belgeNo);
                        ff.setFth_tip(tip[1].trim());
                        ff.setFth_sirano(siraNo);
                        ff.setFth_kdv_dahilmi("");
                        ff.setFth_tarih(SiparisCariFragment.tarih);
                        ff.setFth_degisim_tarihi(SiparisCariFragment.tarih);
                        ff.setFth_rectarih(SiparisCariFragment.tarih);
                        if (tip[1].trim().equals("TSA")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                        } else if (tip[1].trim().equals("PSA")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                        } else if (tip[1].trim().equals("ALS")) {
                            ff.setFth_cikan(0);
                            ff.setFth_giren(ff.getFth_miktar());
                        } else if (tip[1].trim().equals("IMA")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                        } else if (tip[1].trim().equals("DCF")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                        } else if (tip[1].trim().equals("DGF")) {
                            ff.setFth_cikan(0);
                            ff.setFth_giren(ff.getFth_miktar());
                        } else if (tip[1].trim().equals("SIS")) {
                            ff.setFth_cikan(ff.getFth_miktar());
                            ff.setFth_giren(0);
                        }

                        ff.setFth_cari_recno(SiparisCariFragment.cariHesap.getCari_recno());
                        ff.setFth_cari_kod(SiparisCariFragment.cariHesap.getCari_kod());
                        ff.setFth_cari_unvan1(SiparisCariFragment.cariHesap.getCari_unvan1());

                        if (_plasiyer != null) {
                            ff.setFth_depokodu(_plasiyer.getDepoKodu());
                        } else {
                            ff.setFth_depokodu("001");
                        }


                        siraNo--;
                    }

                    if (!HelpersRepository.isEmptyString(SiparisCariFragment.fat_recno))
                        SiparisUrunFragment._faturaModel.setFat_recno(Integer.valueOf(SiparisCariFragment.fat_recno));
                    SiparisUrunFragment._faturaModel.setFat_tip(tip[1].trim());
                    SiparisUrunFragment._faturaModel.setFat_turu(tip[0].trim());
                    SiparisUrunFragment._faturaModel.setFat_tarih(SiparisCariFragment.tarih);
                    SiparisUrunFragment._faturaModel.setFat_tarih_str(SiparisCariFragment.tarihStr);
                    SiparisUrunFragment._faturaModel.setFat_rectarih(SiparisCariFragment.tarih);
                    SiparisUrunFragment._faturaModel.setFat_degisim_tarihi(SiparisCariFragment.tarih);
                    SiparisUrunFragment._faturaModel.setFat_belge_tarihi(SiparisCariFragment.tarih);
                    SiparisUrunFragment._faturaModel.setFat_cari_kod(SiparisCariFragment.cariHesap.getCari_kod());
                    SiparisUrunFragment._faturaModel.setFat_cari_unvan1(SiparisCariFragment.cariHesap.getCari_unvan1());
                    SiparisUrunFragment._faturaModel.setFat_cari_unvan2(SiparisCariFragment.cariHesap.getCari_unvan2());
                    SiparisUrunFragment._faturaModel.setFat_cari_recno(SiparisCariFragment.cariHesap.getCari_recno());
                    SiparisUrunFragment._faturaModel.setFat_vadesi(SiparisCariFragment.tarih);
                    SiparisUrunFragment._faturaModel.setFat_vade_gun(Byte.valueOf("1"));
                    SiparisUrunFragment._faturaModel.setFat_kdv_dahilmi("Haric");
                    SiparisUrunFragment._faturaModel.setFat_aciklama("");
                    SiparisUrunFragment._faturaModel.setFat_belgeno(SiparisCariFragment.getBelgeNo());
                    SiparisUrunFragment._faturaModel.setFat_kulkod(_plasiyer.getAdSoyad());
                    SiparisUrunFragment._faturaModel.setFat_kuladi(_plasiyer.getKullanici());

                    if (!HelpersRepository.isEmptyString(SiparisCariFragment.giren_depo_kod)) {
                        SiparisUrunFragment._faturaModel.setFat_giren_depo(SiparisCariFragment.giren_depo_kod);
                        SiparisUrunFragment._faturaModel.setFat_tr_depokodu(SiparisCariFragment.giren_depo_kod);

                        DEPO_KART depoModel = depoRepo.getDepo(SiparisCariFragment.giren_depo_kod);
                        if (depoModel != null)
                            SiparisUrunFragment._faturaModel.setFat_depoadi(depoModel.getDepo_adi());
                    }


                    if (!HelpersRepository.isEmptyString(SiparisCariFragment.depo_kod)) {
                        SiparisUrunFragment._faturaModel.setFat_depokodu(SiparisCariFragment.depo_kod);
                    } else if (_plasiyer != null) {
                        SiparisUrunFragment._faturaModel.setFat_depokodu(_plasiyer.getDepoKodu());
                    } else {
                        SiparisUrunFragment._faturaModel.setFat_depokodu("001");
                    }


                    if (Nakit != 0) {
                        SiparisUrunFragment._faturaModel.setFat_nakit(Nakit);
                        SiparisUrunFragment._faturaModel.setFat_kapali(true);
                    }

                    if (KrediKarti != 0) {
                        SiparisUrunFragment._faturaModel.setFat_kredi(KrediKarti);
                        SiparisUrunFragment._faturaModel.setFat_kapali(true);
                    }

                    faturaView = new FaturaView();
                    faturaView.setFatura(SiparisUrunFragment._faturaModel);
                    faturaView.setFaturaHareket(SiparisUrunFragment._hareket);

                    String json = new Gson().toJson(faturaView);

                    DatabaseSqlite db = new DatabaseSqlite();

                    Calendar myCalendar = Calendar.getInstance();
                    String myFormat3 = "HHmmss";
                    SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());
                    String belgeNo = "";

                    for (FaturaHareketView hh :
                            SiparisUrunFragment._hareket) {
                        hh.setTamamlandi(1);
                    }
                    //db.FaturaAktarimDelete(getContext(), SiparisCariFragment.belgeNo);
                    db.FaturaInsert(getContext(), SiparisUrunFragment._hareket);


                    AYARLAR ayar = HelpersRepository.getAyarlar();
                    if (!ayar.isFatOffline()) {
                        Api2Result result = fatRepo.postFatura(faturaView);
                        if (result == null) {
                            Toast.makeText(getActivity(), result.getMessage(), Toast.LENGTH_SHORT).show();
                            return;
                        }
                        if (!HelpersRepository.isEmptyString(result.getPdf_url()))
                            result.setPdf_url(result.getPdf_url().replace("\"", ""));

                        pdf = result.getPdf_url();
                        faturaView.getFatura().setFat_recno(result.getResultId());
                        SiparisCariFragment.fat_recno = String.valueOf(result.getResultId());
                        db.FaturaAktarim(getContext(), 1, belgeNo);
                        oncekiBakiye = result.getEski_bakiye();
                        sonrakiBakiye = result.getYeni_bakiye();
                        if (result.getStatus().equals("success")) {
                            oncekiBakiye = result.getEski_bakiye();
                            sonrakiBakiye = result.getYeni_bakiye();
                            new SweetAlertDialog(getActivity(), SweetAlertDialog.SUCCESS_TYPE)
                                    .setTitleText("")
                                    .setContentText("Kayıt Tamamlandı Yazdırma İster misiniz?")
                                    .setCancelText("Hayır")
                                    .setConfirmText("Evet")
                                    .showCancelButton(true)
                                    .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                        @Override
                                        public void onClick(SweetAlertDialog sDialog) {
                                            sDialog.cancel();
                                            db.FaturaAktarim(getContext(), 1, belgeNo);
                                        }
                                    })
                                    .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                        @Override
                                        public void onClick(SweetAlertDialog sweetAlertDialog) {
                                            sweetAlertDialog.cancel();
                                            btnYazdir.performClick();

                                        }
                                    })
                                    .show();


                            return;
                        }

                        new SweetAlertDialog(getActivity(), SweetAlertDialog.ERROR_TYPE)
                                .setTitleText("Hata!")
                                .setContentText(result.getMessage() + " Fatura locale kaydedildi.")
                                .setConfirmText("Tamam")
                                .showCancelButton(false)
                                .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sweetAlertDialog) {
                                        sweetAlertDialog.cancel();
                                    }
                                })
                                .show();

                    } else {
                        new SweetAlertDialog(getActivity(), SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("")
                                .setContentText("Fatura locale kaydedildi.")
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


                } catch (Exception ex) {
                    new SweetAlertDialog(getActivity(), SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Hata!")
                            .setContentText(ex.getMessage())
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
        });

        btnTahsilat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityTahsilatTediye.setCari(SiparisCariFragment.cariHesap.getCari_recno() + "~" + SiparisCariFragment.cariHesap.getCari_kod() + "~" + SiparisCariFragment.cariHesap.getCari_unvan1());
                Intent intent = new Intent(getActivity(), ActivityTahsilatTediye.class);
                startActivity(intent);
            }
        });

        btnYazdir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    List<String> _dizaynList = new ArrayList<>();
                    _dizaynList.add("Bluetooth");
                    _dizaynList.add("Merkez");
                    _dizaynList.add("PDF");
                    _dizaynList.add("Paygo");
                    AlertDialog.Builder builderSingle = new AlertDialog.Builder(getActivity());
                    builderSingle.setTitle("Dizayn Seçiniz:-");
                    final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(getActivity(), android.R.layout.select_dialog_item);
                    arrayAdapter.addAll(_dizaynList);
                    builderSingle.setNegativeButton("Vazgeç", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            switch (which) {
                                case 0:
                                    try {
                                        getRequiredPermissions();
                                        findBT();
                                        openBT("TEKE TEK TOPTAN GIDA \n\n FIRMA UNVANI:"+SiparisCariFragment.cariHesap.getCari_unvan1() + "\n\n\n", SiparisUrunFragment._hareket, "Toplam Tutar: " + String.valueOf(SiparisUrunFragment._faturaModel.getFat_genel_toplam()) + "\n\n\n");
                                        closeBT();
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }

                                    break;
                                case 1:
                                    FisRepository fisRepo = new FisRepository();
                                    EtiketResult value = fisRepo.fisYazdir(String.valueOf(SiparisCariFragment.fat_recno));
                                    if (value != null) {
                                        Toast.makeText(getActivity(), value.getMessage(), Toast.LENGTH_SHORT).show();
                                    }
                                    break;

                                case 2:
                                    //Toast.makeText(getActivity(), pdf, Toast.LENGTH_SHORT).show();
                                    Intent intent = new Intent(Intent.ACTION_VIEW);
                                    intent.setDataAndType(Uri.parse(pdf), "application/pdf");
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
                                    break;

                                case 3:

                                    MainActivity activityMain = new MainActivity();
                                    faturaView.setEski_bakiye(SiparisCariFragment.cariHesap.getCari_bakiye());
                                    faturaView.setYeni_bakiye(SiparisCariFragment.cariHesap.getCari_bakiye() + faturaView.getFatura().getFat_genel_toplam());
                                    MainActivity.ff = faturaView;
                                    activityMain.printF();
                                    //SiparisUrunFragment._hareket.clear();
                                    break;
                            }


                            dialog.dismiss();
                        }
                    });
                    builderSingle.show();


                } catch (Exception ex) {
                    new SweetAlertDialog(getActivity(), SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Hata!")
                            .setContentText(ex.getMessage())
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
        });

        btnYeni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SiparisUrunFragment._hareket = null;
                SiparisCariFragment.cariHesap = null;
                SiparisCariFragment.tip = "";
                SiparisCariFragment.belgeNo = "";
                SiparisCariFragment.fat_recno = "0";
                SiparisUrunFragment._hareket = new ArrayList<>();
                Intent intent = getActivity().getIntent();
                getActivity().finish();
                startActivity(intent);
            }
        });

        btnKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SiparisUrunFragment._hareket = null;
                SiparisCariFragment.cariHesap = null;
                SiparisCariFragment.tip = "";
                SiparisCariFragment.belgeNo = "";
                SiparisCariFragment.fat_recno = "0";
                SiparisUrunFragment._hareket = new ArrayList<>();
                Intent intent = getActivity().getIntent();
                getActivity().finish();
            }
        });


        return myView;
    }

    private String[] getRequiredPermissions() {
        int targetSdkVersion = activity_.getApplicationInfo().targetSdkVersion;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && targetSdkVersion >= Build.VERSION_CODES.S) {
            return new String[]{android.Manifest.permission.BLUETOOTH_SCAN, android.Manifest.permission.BLUETOOTH_CONNECT};
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q && targetSdkVersion >= Build.VERSION_CODES.Q) {
            return new String[]{android.Manifest.permission.ACCESS_FINE_LOCATION};
        } else return new String[]{Manifest.permission.ACCESS_COARSE_LOCATION};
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
                    if (device.getName().equals("BlueTooth Printer")) {
                        mmDevice = device;
                        break;
                    }
                }
            }

            //myLabel.setText("Bluetooth device found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void checkBluetoothPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Android 12+ (API 31+)
            if (ActivityCompat.checkSelfPermission(activity_, Manifest.permission.BLUETOOTH_SCAN) != PackageManager.PERMISSION_GRANTED
                    || ActivityCompat.checkSelfPermission(activity_, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(activity_,
                        new String[]{
                                Manifest.permission.BLUETOOTH_SCAN,
                                Manifest.permission.BLUETOOTH_CONNECT
                        },
                        1);
            }
        }
    }


    @SuppressLint("MissingPermission")
    void openBT(String baslik, List<FaturaHareketView> _hareket, String son_satir) throws IOException {
        try {


            UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");
            Method m = mmDevice.getClass().getMethod("createRfcommSocket", new Class[]{int.class});
            mmSocket = (BluetoothSocket) m.invoke(mmDevice, 1);
            mBluetoothAdapter.cancelDiscovery();
            //mmSocket=mmDevice.createRfcommSocketToServiceRecord(uuid);
            //mmSocket=mmDevice.createInsecureRfcommSocketToServiceRecord(uuid);

            mmSocket.connect();
            mmOutputStream = mmSocket.getOutputStream();
            mmInputStream = mmSocket.getInputStream();


            beginListenForData();
            sendData(baslik, _hareket, son_satir);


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

    void sendData(String baslik, List<FaturaHareketView> _hareket, String son_satir) throws IOException {
        try {
//            File ss = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
//            String download = "/storage/emulated/0/Download/print.pdf";
//            mmOutputStream.write(GetPdfBytes(download));
//            mmOutputStream.flush();


            byte[] boldOn = new byte[]{0x1B, 0x45, 0x01};
            byte[] boldOff = new byte[]{0x1B, 0x45, 0x00};
            byte[] newLine = new byte[]{0x0A};

            mmOutputStream.write(boldOn);
            mmOutputStream.write(baslik.getBytes());
            mmOutputStream.write(boldOff);

            mmOutputStream.write("             URUN FIYAT LISTESI              \n".getBytes());
            for (FaturaHareketView hh :
                    _hareket) {
                String satir = HelpersRepository.TurkishKarakterTranslate(hh.getFth_stokcinsi()) + "\nx" + String.valueOf(hh.getFth_miktar()) + "    " + String.valueOf(hh.getFth_fiyati()) + "    " + String.valueOf(hh.getFth_tutari()) + "\n";
                mmOutputStream.write(satir.getBytes());
                mmOutputStream.write("----------------------------------------\n".getBytes());
            }

            mmOutputStream.write(newLine);
            mmOutputStream.write(son_satir.getBytes());
            mmOutputStream.write(newLine);

        /*    byte[] boldOn = new byte[]{0x1B, 0x45, 0x01};
            byte[] boldOff = new byte[]{0x1B, 0x45, 0x00};
            byte[] newLine = new byte[]{0x0A};

            mmOutputStream.write(boldOn);
            mmOutputStream.write(baslik.getBytes());
            mmOutputStream.write(boldOff);
            mmOutputStream.flush();
            for (FaturaHareketView hh :
                    _hareket) {
                String satir = "x" + String.valueOf(hh.getMiktar()) + "    " + String.valueOf(hh.getFth_fiyati()) + "    " + String.valueOf(hh.getFth_tutari());
                mmOutputStream.write(satir.getBytes());
                mmOutputStream.write(newLine);
                mmOutputStream.flush();
            }


            mmOutputStream.write(son_satir.getBytes());
            mmOutputStream.write(newLine);

            mmOutputStream.flush();*/
            // tell the user data were sent
            //myLabel.setText("Data sent.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    void sendDataV2(String print) throws IOException {
        try {
//            File ss = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
//            String download = "/storage/emulated/0/Download/print.pdf";
//            mmOutputStream.write(GetPdfBytes(download));
//            mmOutputStream.flush();

            mmOutputStream.write(print.getBytes());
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

    public static void SendDataFaturaForm(Fatura _fatura) {
        txtAraToplam.setText(String.valueOf(_fatura.getFat_ara_toplam()));
        txtIskontoTutar.setText(String.valueOf(_fatura.getFat_iskonto_tutari()));
        txtKdvTutar.setText(String.valueOf(_fatura.getFat_kdv_toplami()));
        txtYekun.setText(String.valueOf(_fatura.getFat_genel_yekun()));
        txtGenelToplam.setText(String.valueOf(_fatura.getFat_genel_toplam()));

    }


}