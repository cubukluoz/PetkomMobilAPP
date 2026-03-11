package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.DATA.STOK_EKSIK_KART;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;

import java.io.File;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class TamamlananEksikListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STOK_EKSIK_KART> list;
    Activity _activity;
    Context context;
    DownloadManager manager;

    public TamamlananEksikListesiAdapter(Activity activity, List<STOK_EKSIK_KART> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        _activity = activity;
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
        satirView = layoutInflater.inflate(R.layout.custom_tamamlanan_eksik_list_adapter, null);

        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtCariKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtCariUnvan = (TextView) satirView.findViewById(R.id.txtCariUnvan);
        Button btnWhatsap = (Button) satirView.findViewById(R.id.btnWhatsap);
        Button btnRemove = (Button) satirView.findViewById(R.id.btnRemove);
        Button btnPdf = (Button) satirView.findViewById(R.id.btnPdf);
        Button btnYazdir = (Button) satirView.findViewById(R.id.btnYazdir);
        Button btnExcel = (Button) satirView.findViewById(R.id.btnExcel);


        STOK_EKSIK_KART cari = list.get(i);


        txtTarih.setText(cari.getTarih());
        txtCariKod.setText(cari.getCari_kod());
        txtCariUnvan.setText(String.valueOf(cari.getCari_unvan()));


  /*      ActivityCompat.requestPermissions(_activity, new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE}, PackageManager.PERMISSION_GRANTED);
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());*/


        btnWhatsap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                /*String toNumber = "905414548533";
                String url = "https://api.whatsapp.com/send?phone=" + toNumber+"&text=sfsdf";
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setPackage("com.whatsapp"); //com.whatsapp or com.whatsapp.w4b
                i.setData(Uri.parse(url));
                _activity.startActivity(i);*/

                String fileNames = String.valueOf(cari.getId()) + "_eksik.pdf";


//                String fileName = URLUtil.guessFileName(fileNames, null, MimeTypeMap.getFileExtensionFromUrl(cari.getPdf_url()));
               /* DownloadManager.Request dmr = new DownloadManager.Request(Uri.parse(cari.getPdf_url()));
                dmr.setTitle(fileNames);
                dmr.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileNames);
                dmr.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                dmr.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE);
                DownloadManager manager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
                manager.enqueue(dmr);

                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileNames);

                String fileName = URLUtil.guessFileName(fileNames, null, MimeTypeMap.getFileExtensionFromUrl(cari.getPdf_url()));
                Intent shareIntent = new Intent();
                shareIntent.setAction(Intent.ACTION_SEND);
                //Target whatsapp:
                shareIntent.setPackage("com.whatsapp");
                //Add text and then Image URI
                //shareIntent.putExtra(Intent.EXTRA_TEXT, "dfgdfg");
                Toast.makeText(_activity, file.getAbsolutePath(), Toast.LENGTH_SHORT).show();
                Uri uri = Uri.parse("file://" + file.getAbsolutePath());
                shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
                shareIntent.setType("application/pdf");
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                try {
                    _activity.startActivity(shareIntent);
                } catch (android.content.ActivityNotFoundException ex) {
                    Toast.makeText(_activity, "not installed", Toast.LENGTH_SHORT).show();
                }*/

                //DownloadManager.Request dmr = new DownloadManager.Request(Uri.parse(cari.getPdf_url()));

                /*PackageManager pm = _activity.getPackageManager();
                try {

                    Intent waIntent = new Intent(Intent.ACTION_SEND);
                    waIntent.setType("text/plain");
                    String text = "YOUR TEXT HERE";

                    PackageInfo info = pm.getPackageInfo("com.whatsapp", PackageManager.GET_META_DATA);
                    //Check if package exists or not. If not then code
                    //in catch block will be called
                    waIntent.setPackage("com.whatsapp");

                    waIntent.putExtra(Intent.EXTRA_TEXT, text);
                    _activity.startActivity(Intent.createChooser(waIntent, "Share with"));

                } catch (PackageManager.NameNotFoundException e) {
                    Toast.makeText(_activity, "WhatsApp not Installed", Toast.LENGTH_SHORT)
                            .show();
                }
*/

              /*  String fileNames = String.valueOf(cari.getId()) + "_eksik.pdf";


//                String fileName = URLUtil.guessFileName(fileNames, null, MimeTypeMap.getFileExtensionFromUrl(cari.getPdf_url()));

                dmr.setTitle(fileNames);
                dmr.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileNames);
                dmr.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                dmr.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE);
                DownloadManager manager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
                manager.enqueue(dmr);

                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileNames);
                if (!file.exists()) {
                    return;
                }*/


       /*         Intent intentShare = new Intent(Intent.ACTION_SEND);
                intentShare.setType("application/pdf");
                intentShare.putExtra(Intent.EXTRA_STREAM, Uri.parse("file://" + file));
                intentShare.setPackage("com.whatsapp");
                activity.startActivity(Intent.createChooser(intentShare, "Shared"));*/

               /* File outputFile = new File(Environment.getExternalStoragePublicDirectory
                        (Environment.DIRECTORY_DOWNLOADS), "19155_eksik.pdf");
                Uri uri = Uri.fromFile(outputFile);

                Intent share = new Intent();
                share.setAction(Intent.ACTION_SEND);
                share.setType("image");
                share.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                share.putExtra(Intent.EXTRA_STREAM, uri);
                share.setPackage("com.whatsapp");

                _activity.startActivity(share);
*/


                File outputFile = new File(Environment.getExternalStoragePublicDirectory
                        (Environment.DIRECTORY_DOWNLOADS), "images.jpeg");
                Uri uri = Uri.fromFile(outputFile);

                Intent shareIntent = new Intent();
                shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                shareIntent.setAction(Intent.ACTION_SEND);
                shareIntent.putExtra(Intent.EXTRA_TEXT, cari.getPdf_url());

                shareIntent.setType("text/plain");
                _activity.startActivity(Intent.createChooser(shareIntent, null));

            }
        });

        btnRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(_activity, SweetAlertDialog.WARNING_TYPE)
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
                                StokEksikRepository repo = new StokEksikRepository();
                                repo.remove(cari.getId());

                                list.remove(i);
                                notifyDataSetChanged();
                            }
                        })
                        .show();

            }
        });

        btnPdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*Intent intent = new Intent(_activity, ActivityPdf.class);
                intent.putExtra("Url", cari.getPdf_url());
                _activity.startActivity(intent);*/

                String value = cari.getPdf_url();
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));

                // start activity
                _activity.startActivity(intent);
            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*Intent intent = new Intent(_activity, ActivityPdf.class);
                intent.putExtra("Url", cari.getPdf_url());
                _activity.startActivity(intent);*/

                String value = cari.getExcel_url();
                if (HelpersRepository.isEmptyString(value)) {
                    Toast.makeText(_activity, "Excel bulunmamaktadır", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));

                // start activity
                _activity.startActivity(intent);
            }
        });

        btnYazdir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                DownloadManager.Request dmr = new DownloadManager.Request(Uri.parse(cari.getPdf_url()));


                String fileNames = String.valueOf(cari.getId()) + "_eksik.pdf";


//                String fileName = URLUtil.guessFileName(fileNames, null, MimeTypeMap.getFileExtensionFromUrl(cari.getPdf_url()));

                dmr.setTitle(fileNames);
                dmr.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, fileNames);
                dmr.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                dmr.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE);
                DownloadManager manager = (DownloadManager) context.getSystemService(Context.DOWNLOAD_SERVICE);
                manager.enqueue(dmr);

                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), fileNames);
                if (!file.exists()) {

                }
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setDataAndType(Uri.fromFile(file), "application/pdf");
                intent.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                _activity.startActivity(intent);
            }
        });


        return satirView;
    }
}
