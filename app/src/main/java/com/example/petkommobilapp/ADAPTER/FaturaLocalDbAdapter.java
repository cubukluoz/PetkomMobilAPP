package com.example.petkommobilapp.ADAPTER;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.ActivityBekleyenIslemlerim;
import com.example.petkommobilapp.ActivityFatura;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.Fatura;
import com.example.petkommobilapp.FRAGMENT.SiparisCariFragment;
import com.example.petkommobilapp.FRAGMENT.SiparisUrunFragment;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.MainActivity;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class FaturaLocalDbAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<FaturaHareketView> list;
    Activity activity;
    Context context;

    static BluetoothAdapter mBluetoothAdapter;
    static BluetoothSocket mmSocket;
    static BluetoothDevice mmDevice;
    OutputStream mmOutputStream;
    InputStream mmInputStream;
    Thread workerThread;

    byte[] readBuffer;
    int readBufferPosition;
    volatile boolean stopWorker;
    DatabaseSqlite db;

    public FaturaLocalDbAdapter(Activity activity, List<FaturaHareketView> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        db = new DatabaseSqlite();
        context = mContext;

    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int i) {
        return list.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        final View satirView;
        satirView = layoutInflater.inflate(R.layout.custom_fatura_localdb_list_adapter, null);

        TextView txtTip = (TextView) satirView.findViewById(R.id.txtTip);
        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtCariKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtCariUnvan = (TextView) satirView.findViewById(R.id.txtCariUnvan);
        TextView txtTutar = (TextView) satirView.findViewById(R.id.txtTutar);
        TextView txtAktarildi = (TextView) satirView.findViewById(R.id.txtAktarildi);

        Button btnGonder = (Button) satirView.findViewById(R.id.btnGonder);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);

        FaturaHareketView cari = list.get(i);

        txtCariKod.setText(cari.getFth_cari_kod());
        txtCariUnvan.setText(cari.getFth_cari_unvan1());
        txtTarih.setText(cari.getFth_tarih());
        txtTutar.setText(String.valueOf(cari.getFth_tutari()));
        if (cari.isAktarildi()) {
            txtAktarildi.setText("Aktarıldı");
            txtAktarildi.setTextColor(Color.GREEN);
        } else {
            txtAktarildi.setText("Bekleniyor");
            txtAktarildi.setTextColor(Color.RED);
        }

        txtTip.setText(cari.getFth_tip());

        btnGonder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FaturaRepository fatRepo = new FaturaRepository();
                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                DatabaseSqlite db = new DatabaseSqlite();
                List<FaturaHareketView> _harekets = db.getFaturaViewBelgeNo(activity, cari.getFth_belgeno().toString());
                for (FaturaHareketView ff :
                        _harekets) {
                    Fatura _faturaModel = new Fatura();
                    List<FaturaHareketView> _hareket = db.getFaturaViewBelgeNo(activity, ff.getFth_belgeno());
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
                    if (result != null) {
                        //Toast.makeText(activity, result.getMessage(), Toast.LENGTH_SHORT).show();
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
                        db.FaturaAktarim(activity, 1, cari.getFth_belgeno());
                        cari.setAktarildi(true);
                        notifyDataSetChanged();
                        return;
                    }
                }


            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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
                                DatabaseSqlite db = new DatabaseSqlite();
                                db.FaturaAktarimDelete(context, cari.getFth_belgeno());

                                new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                        .setTitleText("İşlem")
                                        .setContentText("Kayıt tamamlandı")
                                        .setConfirmText("Tamam")
                                        .showCancelButton(false)
                                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                sweetAlertDialog.cancel();
                                                list.remove(cari);
                                                notifyDataSetChanged();

                                            }
                                        })
                                        .show();


                            }
                        })
                        .show();
            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (cari.isAktarildi()) {
                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Hata!")
                            .setContentText("Aktarılan faturada düzenleme yapılamaz!")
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

                    try {
                        SiparisUrunFragment._hareket = db.getFaturaViewBelgeNo(context, cari.getFth_belgeno());
                        if (SiparisUrunFragment._hareket != null) {
                            SiparisCariFragment.cariHesap = new CARI_HESAPLAR();
                            for (FaturaHareketView hh :
                                    SiparisUrunFragment._hareket) {

                                SiparisCariFragment.cariHesap.setCari_kod(hh.getFth_cari_kod());
                                SiparisCariFragment.cariHesap.setCari_recno(hh.getFth_cari_recno());
                                SiparisCariFragment.cariHesap.setCari_unvan1(hh.getFth_cari_unvan1());

                                switch (hh.getFth_tip()) {
                                    case "SIS":
                                        SiparisCariFragment.tip = "SATIŞ IRSALIYE-SIS";
                                        break;
                                    case "ALS":
                                        SiparisCariFragment.tip = "MAL ALIM FATURASI-ALS";
                                        break;
                                    case "PSA":
                                        SiparisCariFragment.tip = "PERAKENDE SATIŞ FATURASI-PSA";
                                        break;
                                    case "TSA":
                                        SiparisCariFragment.tip = "TOPTAN SATIŞ FATURASI-TSA";
                                        break;
                                    case "IMA":
                                        SiparisCariFragment.tip = "ALIŞ İADE FATURASI-IMA";
                                        break;
                                    case "DGF":
                                        SiparisCariFragment.tip = "DEPO GİRİŞ FİŞİ-DGF";
                                        break;
                                    case "DCF":
                                        SiparisCariFragment.tip = "DEPO ÇIKIŞ FİŞİ-DCF";
                                        break;
                                    case "DTR":
                                        SiparisCariFragment.tip = "DEPOLAR ARASI TRANSFER-DTR";
                                        break;
                                }


                                SiparisCariFragment.belgeNo = hh.getFth_belgeno();
                                break;
                            }
                        }
                        Intent intent = new Intent(activity, ActivityFatura.class);
                        activity.startActivity(intent);
                    } catch (Exception ex) {
                        Toast.makeText(activity, ex.getMessage(), Toast.LENGTH_SHORT).show();

                    }

                }


            }
        });


        return satirView;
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
                activity.startActivityForResult(enableBluetooth, 0);
            }

            Set<BluetoothDevice> pairedDevices = mBluetoothAdapter.getBondedDevices();

            if (pairedDevices.size() > 0) {
                for (BluetoothDevice device : pairedDevices) {

                    // RPP300 is the name of the bluetooth printer device
                    // we got this name from the list of paired devices
                    if (device.getName().equals("Zebra")) {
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

    @SuppressLint("MissingPermission")
    void openBT(String baslik, String satir, String son_satir) throws IOException {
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


            // Standard SerialPortService ID
//            UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");
//            mmSocket = mmDevice.createRfcommSocketToServiceRecord(uuid);
//            mmSocket.connect();
//            mmOutputStream = mmSocket.getOutputStream();
//            mmInputStream = mmSocket.getInputStream();

            beginListenForData();
            sendData(baslik, satir, son_satir);


            //myLabel.setText("Bluetooth Opened");
            Toast.makeText(activity, "Bluetooth Açıldı", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(activity, e.getMessage(), Toast.LENGTH_SHORT).show();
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
}
