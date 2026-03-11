package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokCariEksikListesiHareketAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokEksikListesiView> list;
    Activity activity;
    Context context;
    List<RENKLER> _renkListesi = null;

    StokEksikRepository eksikRepo;

    public StokCariEksikListesiHareketAdapter(Activity activity, List<StokEksikListesiView> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        eksikRepo = new StokEksikRepository();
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
        satirView = layoutInflater.inflate(R.layout.custom_eksik_list_adapter, null);

        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtMiktar = (TextView) satirView.findViewById(R.id.txtMiktar);
        TextView txtAciklama = (TextView) satirView.findViewById(R.id.txtAciklama);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);
        Button btnRenkler = (Button) satirView.findViewById(R.id.btnRenkler);
        RadioButton rdAdet = (RadioButton) satirView.findViewById(R.id.radioButtonAdet);
        RadioButton rdKoli = (RadioButton) satirView.findViewById(R.id.radioButtonKoli);
        RadioButton rdPaket = (RadioButton) satirView.findViewById(R.id.radioButtonPaket);
        RadioButton rdDuzine = (RadioButton) satirView.findViewById(R.id.radioButtonDuzine);
        RadioGroup rd = (RadioGroup) satirView.findViewById(R.id.radioGroup);
        Button btnArti = (Button) satirView.findViewById(R.id.btnArti);
        Button btnEksi = (Button) satirView.findViewById(R.id.btnEksi);
        Button btnAciklamaDuzenle = (Button) satirView.findViewById(R.id.btnAciklamaDuzenle);

        StokEksikListesiView cari = list.get(i);


        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokKod.setText(cari.getStok_kod());
        txtMiktar.setText(String.valueOf(cari.getMiktar()));
        txtAciklama.setText(cari.getAciklama());

        if (cari.getRenkList().size() > 0) {
            for (RENKLER ss :
                    cari.getRenkList()) {
                if (ss.getMiktar() > 0)
                    rd.setVisibility(View.GONE);
            }

        }

        if (cari.getBirim() != null)
            if (cari.getBirim().equals("Koli")) {
                rdKoli.setChecked(true);
            } else if (cari.getBirim().equals("Adet")) {
                rdAdet.setChecked(true);
            } else if (cari.getBirim().equals("Paket")) {
                rdPaket.setChecked(true);
            } else if (cari.getBirim().equals("Düzine")) {
                rdDuzine.setChecked(true);
            }

        rdKoli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cari.setBirim("Koli");
            }
        });

        rdAdet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cari.setBirim("Adet");
            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("silmek istediğinizden emin misiniz?")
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
                                eksikRepo.bekleyen_stok_delete(cari.getStok_kod());
                                list.remove(i);
                                notifyDataSetChanged();
                            }
                        })
                        .show();

            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                StokEksikListesiView _view = list.get(i);
                final Dialog dialog = new Dialog(activity);
                dialog.setContentView(R.layout.custom_dailog_miktar);

                // custom dialog elemanlarını tanımla - text, image ve button
                Button btnKaydet = (Button) dialog.findViewById(R.id.btnKaydet);
                Button btnIptal = (Button) dialog.findViewById(R.id.btnVazgec);
                EditText txtMiktar = (EditText) dialog.findViewById(R.id.txtMiktar);
                EditText txtAciklama = (EditText) dialog.findViewById(R.id.txtAciklama);


                txtMiktar.setText(String.valueOf(_view.getMiktar()));
                txtAciklama.setText(_view.getAciklama());


                btnKaydet.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {


                        String _stokMiktar = txtMiktar.getText().toString();

                        if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                            txtMiktar.setError("Miktar giriniz");
                            return;
                        }

                        int Miktar = 0;
                        if (txtMiktar.getText() != null)
                            Miktar = Integer.parseInt(_stokMiktar);

                        _view.setAciklama(txtAciklama.getText().toString());
                        _view.setMiktar(Miktar);

                        notifyDataSetChanged();

                        dialog.dismiss();


                    }
                });
                // iptal butonunun tıklanma olayları
                btnIptal.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();

                    }
                });

                dialog.show();

            }
        });

        btnRenkler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean varmi = false;
                StokEksikRepository eksikRepo = new StokEksikRepository();
                _renkListesi = cari.getRenkList();
                List<RENKLER> _renkListesi2 = eksikRepo.getRenkListesi(cari.getCari_recno());
                if (_renkListesi != null)
                    for (RENKLER ss :
                            _renkListesi2) {
                        for (RENKLER rr :
                                _renkListesi) {
                            if (rr.getRenk().equals(ss.getRenk())) {
                                varmi = true;
                            }

                        }
                        if (!varmi) {
                            _renkListesi.add(ss);
                        }

                        varmi = false;
                    }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_eksik_renk_listesi);
                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                EksikListesiRenkAdapter adaptor = new EksikListesiRenkAdapter(activity, _renkListesi, context);
                exampleRecyclerView2.setAdapter(adaptor);

                // custom dialog elemanlarını tanımla - text, image ve button
                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);


                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        cari.renkList = _renkListesi;
                        int miktarToplam = 0;
                        for (RENKLER renkler :
                                _renkListesi) {
                            if (renkler.getMiktar() > 0) {
                                miktarToplam += renkler.getMiktar();
                                cari.setMiktar(miktarToplam);
                            }
                        }

                        notifyDataSetChanged();
                        dialog.dismiss();
                    }
                });
                dialog.show();

            }
        });

        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = cari.getMiktar() + 1;
                for (RENKLER rr :
                        cari.getRenkList()) {
                    if (rr.getMiktar() > 0) {
                        Toast.makeText(activity, "Renk mevcut lütfen renklerden düzenleyiniz", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }
                cari.setMiktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));
            }
        });

        btnEksi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (cari.getMiktar() < 1)
                    return;
                int miktar = cari.getMiktar() - 1;
                for (RENKLER rr :
                        cari.getRenkList()) {
                    if (rr.getMiktar() > 0) {
                        Toast.makeText(activity, "Renk mevcut lütfen renklerden düzenleyiniz", Toast.LENGTH_SHORT).show();
                        return;
                    }
                }
                cari.setMiktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));
            }
        });

        btnAciklamaDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final EditText input = new EditText(activity);
                input.setInputType(InputType.TYPE_CLASS_TEXT);
                input.setText(cari.getAciklama());
                // Create the AlertDialog
                new AlertDialog.Builder(activity)
                        .setTitle("Eksik Listesi")
                        .setMessage(cari.getStok_cinsi1())
                        .setView(input)
                        .setPositiveButton("Evet", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                // Handle the input text here
                                String userInput = input.getText().toString();
                                cari.setAciklama(input.getText().toString());
                                notifyDataSetChanged();
                            }
                        })
                        .setNegativeButton("Hayır", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.cancel();
                            }
                        })
                        .show();
            }
        });

        return satirView;
    }
}
