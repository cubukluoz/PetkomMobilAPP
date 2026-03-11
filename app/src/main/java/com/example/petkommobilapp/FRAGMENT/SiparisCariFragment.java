package com.example.petkommobilapp.FRAGMENT;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;


import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.ActivityLogin;
import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.MainActivity;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.DepoRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.FaturaTip;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

public class SiparisCariFragment extends Fragment {

    DatePickerDialog datePickerDialog;
    View myView;
    Calendar myCalendar;
    CariRepository cariRepo;
    DepoRepository depoRepo;
    Activity activity;
    Context context;
    public static CARI_HESAPLAR cariHesap;
    public static String tip;
    public static String tarih = "";
    public static String tarihStr = "";
    private static EditText txtBelgeNo;
    DatabaseSqlite db;
    List<CARI_HESAPLAR> _cariList;
    public static String belgeNo;
    public static String fat_recno;
    public static String depo_kod;
    public static String giren_depo_kod;


    public SiparisCariFragment() {
        // Required empty public constructor
    }

    public static SiparisCariFragment newInstance(String param1, String param2) {
        SiparisCariFragment fragment = new SiparisCariFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        Random rand = new Random();

        int n = rand.nextInt(1000000);
        belgeNo = String.valueOf(n);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_siparis_cari, container, false);

        activity = getActivity();
        context = activity.getApplicationContext();

        cariRepo = new CariRepository();
        depoRepo = new DepoRepository();
        db = new DatabaseSqlite();
        EditText txtTarih = (EditText) myView.findViewById(R.id.txtTarih);
        EditText txtCariUnvan = (EditText) myView.findViewById(R.id.txtCariUnvan);
        EditText txtCariKod = (EditText) myView.findViewById(R.id.txtCariKod);
        TextView txtCariRecno = (TextView) myView.findViewById(R.id.txtCariId);
        EditText txtTip = (EditText) myView.findViewById(R.id.txtTip);
        EditText txtCikanDepo = (EditText) myView.findViewById(R.id.txtCikanDepo);
        EditText txtGirenDepo = (EditText) myView.findViewById(R.id.txtGirenDepo);
        txtBelgeNo = (EditText) myView.findViewById(R.id.txtBelgeNo);
        LinearLayout lnGirenDepo = myView.findViewById(R.id.lnGirenDepo);

        Button btnCariSec = (Button) myView.findViewById(R.id.btnCariSec);
        Button btnTarihSec = (Button) myView.findViewById(R.id.btnTarihSec);
        Button btnTipSec = (Button) myView.findViewById(R.id.btnTipSec);
        Button btnCikanDepoSec = (Button) myView.findViewById(R.id.btnCikanDepoSec);
        Button btnGirenDepoSec = (Button) myView.findViewById(R.id.btnGirenDepoSec);

        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        //if (!HelpersRepository.isEmptyString(tip)) {
//
        //    List<String> _tipler = FaturaTip.getList();
        //    for (String ss :
        //            _tipler) {
        //        if (ss.endsWith("-" + tip.trim())) {
        //            tip = ss;
        //            txtTip.setText(tip);
        //        }
        //    }
//
        //}


        myCalendar = Calendar.getInstance();
        String myFormat = "dd.MM.yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        txtTarih.setText(sdf.format(myCalendar.getTime()));

        if (cariHesap != null) {
            txtCariUnvan.setText(cariHesap.getCari_unvan1());
            txtCariRecno.setText(String.valueOf(cariHesap.getCari_recno()));
            txtCariKod.setText(cariHesap.getCari_kod());
            txtCariUnvan.setTextColor(Color.BLACK);
        }

        String myFormat2 = "yyyy-MM-dd";
        SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

        String myFormat3 = "HH:mm:ss";
        SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());

        tarih = String.valueOf(sdf2.format(myCalendar.getTime()) + "T" + sdf3.format(myCalendar.getTime()));


        String myFormat55 = "dd.MM.yyyy";
        SimpleDateFormat sdf55 = new SimpleDateFormat(myFormat55, Locale.US);
        tarihStr = String.valueOf(sdf55.format(myCalendar.getTime()) + " " + sdf3.format(myCalendar.getTime()));


        if (_plasiyer != null) {
            DEPO_KART depoModel = depoRepo.getDepo(_plasiyer.getDepoKodu());
            txtCikanDepo.setText(_plasiyer.getDepoKodu());
            if (depoModel != null) {

                if (!HelpersRepository.isEmptyString(depoModel.getDepo_kocan_sabit())) {
                    Calendar cal = Calendar.getInstance();
                    int currentYear = cal.get(Calendar.YEAR);
                    String years = "";
                    txtBelgeNo.setText(depoModel.getDepo_kocan_sabit().trim() + String.valueOf(currentYear) + depoModel.getDepo_kocan_no().trim());
                } else {
                    Calendar myCalendar = Calendar.getInstance();
                    String myFormat4 = "HHmmss";
                    SimpleDateFormat sdf4 = new SimpleDateFormat(myFormat4, Locale.getDefault());

                    String belgeNo = String.valueOf("T" + sdf4.format(myCalendar.getTime()));
                    txtBelgeNo.setText(belgeNo);
                }

            } else {
                Calendar myCalendar = Calendar.getInstance();
                String myFormat4 = "HHmmss";
                SimpleDateFormat sdf4 = new SimpleDateFormat(myFormat4, Locale.getDefault());

                String belgeNo = String.valueOf("T" + sdf4.format(myCalendar.getTime()));
                txtBelgeNo.setText(belgeNo);
            }

        }


        txtTarih.setTextColor(Color.BLACK);

        btnTarihSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(getActivity(),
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
                                if (String.valueOf(month).length() < 2) {
                                    months = "0" + String.valueOf(month + 1);
                                } else {
                                    months = String.valueOf(month);
                                }
                                tarih = year + "-" + months + "-" + days;
                                txtTarih.setText(days + "." + months + "." + year);
                                txtTarih.setTextColor(Color.BLACK);
                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });

        btnCariSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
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
                        txtCariUnvan.setText(_views.getCari_unvan1());
                        txtCariRecno.setText(String.valueOf(_views.getCari_recno()));
                        txtCariKod.setText(_views.getCari_kod());
                        dialog.dismiss();
                        txtCariUnvan.setTextColor(Color.BLACK);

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

        btnTipSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                //builderSingle.setIcon(R.drawable.ic_launcher);
                builderSingle.setTitle("Fatura Tipleri");

                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_singlechoice);
                arrayAdapter.addAll(FaturaTip.getList());

                builderSingle.setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String strName = arrayAdapter.getItem(which);
                        AlertDialog.Builder builderInner = new AlertDialog.Builder(activity);
                        txtTip.setText(strName);
                        tip = strName;
                        txtTip.setTextColor(Color.BLACK);
                    }
                });
                builderSingle.show();
            }
        });

        btnCikanDepoSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                //builderSingle.setIcon(R.drawable.ic_launcher);
                builderSingle.setTitle("DEPOLAR");

                List<DEPO_KART> _depoList = db.getDepoKartList(context);
                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_singlechoice);
                for (DEPO_KART dd :
                        _depoList) {
                    arrayAdapter.add(dd.getDepo_kod().trim() + " - " + dd.getDepo_adi().trim());
                }


                builderSingle.setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String strName = arrayAdapter.getItem(which);
                        String[] vs = strName.split("-");
                        AlertDialog.Builder builderInner = new AlertDialog.Builder(activity);
                        txtCikanDepo.setText(strName);
                        depo_kod = vs[0].trim();

                    }
                });
                builderSingle.show();
            }
        });

        btnGirenDepoSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                //builderSingle.setIcon(R.drawable.ic_launcher);
                builderSingle.setTitle("DEPOLAR");

                List<DEPO_KART> _depoList = db.getDepoKartList(context);
                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_singlechoice);
                for (DEPO_KART dd :
                        _depoList) {
                    arrayAdapter.add(dd.getDepo_kod().trim() + " - " + dd.getDepo_adi().trim());
                }


                builderSingle.setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String strName = arrayAdapter.getItem(which);
                        String[] vs = strName.split("-");
                        AlertDialog.Builder builderInner = new AlertDialog.Builder(activity);
                        txtGirenDepo.setText(strName);
                        giren_depo_kod = vs[0].trim();
                    }
                });
                builderSingle.show();
            }
        });

        txtTip.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (txtTip.getText().toString().equals("DEPOLAR ARASI TRANSFER-DTR")) {
                    lnGirenDepo.setVisibility(View.VISIBLE);
                } else {
                    lnGirenDepo.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        //txtTip.setText("PERAKENDE SATIŞ FATURASI-PSA");
        //tip = "PERAKENDE SATIŞ FATURASI-PSA";

        if (_plasiyer != null) {
            txtTip.setText(_plasiyer.getFatura_ekrani());

            if (HelpersRepository.isEmptyString(tip)) {
                tip = _plasiyer.getFatura_ekrani();
                txtTip.setText(tip);
            } else {
                txtTip.setText(tip);
            }


            depo_kod = _plasiyer.getDepoKodu();

            if (_plasiyer.getFatura_ekrani().equals("DEPOLAR ARASI TRANSFER-DTR")) {
                lnGirenDepo.setVisibility(View.VISIBLE);

            }

        }

        if (HelpersRepository.internetCheck(activity)) {
            if (!HelpersRepository.isEmptyString(belgeNo))
                txtBelgeNo.setText(belgeNo);
            else {
                DEPO_KART depoKart = depoRepo.getDepo(depo_kod);
                if (depoKart != null) {
                    txtBelgeNo.setText(depoKart.getDepo_kocan_sabit() + depoKart.getDepo_kocan_no());
                    belgeNo = txtBelgeNo.getText().toString();
                    if (HelpersRepository.isEmptyString(depoKart.getDepo_kocan_sabit().trim())) {
                        Random rand = new Random();

                        int n = rand.nextInt(1000000);
                        txtBelgeNo.setText(String.valueOf(n));
                        belgeNo = String.valueOf(n);
                    }
                } else {
                    Random rand = new Random();

                    int n = rand.nextInt(1000000);
                    txtBelgeNo.setText(String.valueOf(n));
                    belgeNo = String.valueOf(n);
                }
            }

        } else {
            Random rand = new Random();

            int n = rand.nextInt(1000000);
            txtBelgeNo.setText(String.valueOf(n));
            belgeNo = String.valueOf(n);
        }

        if (belgeNo == "") {
            txtBelgeNo.setText(belgeNo);
        }

        return myView;
    }

    public static String getBelgeNo() {
        return txtBelgeNo.getText().toString();
    }

    public static void setBelgeNo(String belgeNo) {
        txtBelgeNo.setText(belgeNo);
    }
}