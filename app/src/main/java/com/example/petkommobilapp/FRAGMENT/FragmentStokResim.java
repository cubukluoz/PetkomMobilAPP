package com.example.petkommobilapp.FRAGMENT;

import static android.app.Activity.RESULT_OK;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;


import com.example.petkommobilapp.ADAPTER.PcTusReyonListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokFiyatHareketAdapter;
import com.example.petkommobilapp.DATA.FIY_DEGISIMLERI;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.LoginRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.YetkiView;

import java.io.ByteArrayOutputStream;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;


public class FragmentStokResim extends Fragment {

    static ImageView imageView;
    Button btnKamera, btnGaleri, btnSil, btnKaydet, btnPluEkle, btnPluSil, btnSagaCevir, btnSolaCevir, btnFiyatDegisimHareketleri;
    static TextView txtPcTusReyonRecno, txtPctusReyonAdi;
    static CheckBox chkPLUSadeceResim;
    static String stok_kod;
    static int stok_recno;
    static View myView;
    public static int TAKE_PICTURE = 1;
    private static final int IMAGE_PICK = 2;
    public static String imagesArray;
    static StokRepository stokRepo;
    Activity activity;
    Context context;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_stok_resim, container, false);


        stokRepo = new StokRepository();
        activity = getActivity();
        context = getContext();


        imageView = (ImageView) myView.findViewById(R.id.imageView);
        btnKamera = (Button) myView.findViewById(R.id.btnKamera);
        btnGaleri = (Button) myView.findViewById(R.id.btnGaleri);
        btnSil = (Button) myView.findViewById(R.id.btnSil);
        btnKaydet = (Button) myView.findViewById(R.id.btnKaydet);
        btnPluEkle = (Button) myView.findViewById(R.id.btnPluEkle);
        txtPcTusReyonRecno = (TextView) myView.findViewById(R.id.txtPcTusReyonRecno);
        txtPctusReyonAdi = (TextView) myView.findViewById(R.id.txtPluAdi);
        btnPluSil = (Button) myView.findViewById(R.id.btnPluSil);
        btnSagaCevir = (Button) myView.findViewById(R.id.btnSagaCevir);
        btnSolaCevir = (Button) myView.findViewById(R.id.btnSolaCevir);
        btnFiyatDegisimHareketleri = (Button) myView.findViewById(R.id.btnFiyatDegisimHareketleri);
        chkPLUSadeceResim = (CheckBox) myView.findViewById(R.id.chkPLUSadeceResim);

        txtPctusReyonAdi.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (HelpersRepository.isEmptyString(txtPctusReyonAdi.getText().toString())) {
                    chkPLUSadeceResim.setVisibility(View.GONE);
                } else {
                    chkPLUSadeceResim.setVisibility(View.VISIBLE);
                }


            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FragmentStok.Kaydet();
            }
        });

        btnKamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent picture_intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(picture_intent, TAKE_PICTURE);
            }
        });

        btnGaleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                intent.setType("image/*");
                startActivityForResult(Intent.createChooser(intent, "Bir Fotoğraf Seçin"), IMAGE_PICK);
            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(getActivity(), SweetAlertDialog.WARNING_TYPE)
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


                                stokRepo.deleteImage(stok_recno);
                                imageView.setImageBitmap(null);
                                imageView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.ordercolor));
                                sweetAlertDialog.cancel();


                            }
                        })
                        .show();
            }
        });

        btnPluEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<PCTUS_REYON> _cariList = stokRepo.getPluTusList();

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_pctus_reyon_list);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtarama = (EditText) dialog.findViewById(R.id.txtArama);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                PcTusReyonListesiAdapter adaptor = new PcTusReyonListesiAdapter(activity, _cariList, context);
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
                        PCTUS_REYON _views = _cariList.get(i);
                        txtPctusReyonAdi.setText(_views.getPctusr_reyon_Adi());
                        txtPcTusReyonRecno.setText(String.valueOf(_views.getPctusr_recno()));
                        FragmentStok.sendPcTusRecno(_views.getPctusr_recno());
                        dialog.dismiss();


                    }
                });


                dialog.show();
            }
        });

        btnPluSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                new SweetAlertDialog(getActivity(), SweetAlertDialog.WARNING_TYPE)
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

                                stokRepo.deletePlu(stok_kod);
                                Toast.makeText(activity, "İşlem Tamamlandı.!", Toast.LENGTH_SHORT).show();
                                txtPctusReyonAdi.setText("");
                                txtPcTusReyonRecno.setText("");
                                sweetAlertDialog.dismiss();

                            }
                        })
                        .show();

            }
        });

        btnSolaCevir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BitmapDrawable drawable = (BitmapDrawable) imageView.getDrawable();
                Bitmap bitmap = drawable.getBitmap();
                Matrix mat = new Matrix();
                mat.postRotate(90);
                Bitmap bmpRotate = Bitmap.createBitmap(bitmap, 0, 0,
                        bitmap.getWidth(), bitmap.getHeight(),
                        mat, true);


                imagesArray = bitmapToBase64(bmpRotate);
                imageView.setBackground(null);
                //imageView.setRotation(90);
                imageView.setImageBitmap(bmpRotate);
            }
        });

        btnSagaCevir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                BitmapDrawable drawable = (BitmapDrawable) imageView.getDrawable();
                Bitmap bitmap = drawable.getBitmap();
                Matrix mat = new Matrix();
                mat.postRotate(-90);
                Bitmap bmpRotate = Bitmap.createBitmap(bitmap, 0, 0,
                        bitmap.getWidth(), bitmap.getHeight(),
                        mat, true);


                imagesArray = bitmapToBase64(bmpRotate);
                imageView.setBackground(null);
                //imageView.setRotation(90);
                imageView.setImageBitmap(bmpRotate);
            }
        });

        btnFiyatDegisimHareketleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                List<FIY_DEGISIMLERI> _stokHareket = null;

                if (stok_recno != 0) {
                    _stokHareket = stokRepo.getFiyatDegisimHareket(String.valueOf(stok_recno));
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
                        myView.setVisibility(View.GONE);

                        break;
                }
            }
        }

        return myView;
    }

    public static void sendImageData(STOK_KARTLARI stokModel) {
        if (!HelpersRepository.isEmptyString(stokModel.getStok_image_data())) {
            if (stokModel.getStok_image_data().length() > 10) {
                byte[] decodedString = Base64.decode(stokModel.getStok_image_data(), Base64.DEFAULT);
                Bitmap bmp = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
                imageView.setImageBitmap(Bitmap.createScaledBitmap(bmp, imageView.getWidth(), imageView.getHeight(), false));


                //int imageviw = imageView.getVisibility();
                //if (imageviw == 1)
                    //imageView.setImageBitmap(Bitmap.createScaledBitmap(bmp, imageView.getWidth(), imageView.getHeight(), false));
            }
        } else {
            imageView.setImageBitmap(null);
            imagesArray = null;
        }
    }


    public static void sendPluReyon(String plu, int recno) {
        txtPcTusReyonRecno.setText(String.valueOf(recno));
        txtPctusReyonAdi.setText(plu);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK)
            return;
        if (requestCode == 1) {

            Bundle extras = data.getExtras();
            Bitmap bitmap_image = (Bitmap) data.getExtras().get("data");
            imagesArray = bitmapToBase64(bitmap_image);
            Bitmap m_bitmap = Bitmap.createScaledBitmap(bitmap_image, bitmap_image.getWidth(), bitmap_image.getHeight(), true);
            imageView.setBackground(null);
            imageView.setRotation(-360);
            imageView.setImageBitmap(bitmap_image);
            imageView.requestLayout();
            super.onActivityResult(requestCode, resultCode, data);
        } else if (requestCode == 2) {
            Uri selectedImage = data.getData();
            String[] filePathColumn = {MediaStore.Images.Media.DATA};

            Cursor cursor = getContext().getContentResolver().query(selectedImage, filePathColumn, null, null, null);
            cursor.moveToFirst();

            int columnIndex = cursor.getColumnIndex(filePathColumn[0]);
            String filePath = cursor.getString(columnIndex);
            Bitmap bitmap = BitmapFactory.decodeFile(filePath);
            //Bitmap m_bitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), true);
            Matrix mat = new Matrix();
            mat.postRotate(90);
            Bitmap bmpRotate = Bitmap.createBitmap(bitmap, 0, 0,
                    bitmap.getWidth(), bitmap.getHeight(),
                    mat, true);


            imagesArray = bitmapToBase64(bmpRotate);
            imageView.setBackground(null);
            //imageView.setRotation(90);
            imageView.setImageBitmap(bmpRotate);
            cursor.close();
        }


    }

    private String bitmapToBase64(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return Base64.encodeToString(byteArray, Base64.DEFAULT);
    }

    private String encodeImage(Bitmap bm) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bm.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] b = baos.toByteArray();
        String encImage = Base64.encodeToString(b, Base64.DEFAULT);

        return encImage;
    }
}