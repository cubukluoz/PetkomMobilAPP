package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ActivityAlacakTakipExcel extends AppCompatActivity {


    public static String tip = "";
    CariRepository cariRepo;
    static Activity activity;
    static Context context;

    public ActivityAlacakTakipExcel() {
        cariRepo = new CariRepository();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_alacak_takip_excel);

        Intent intent = getIntent();

        tip = intent.getStringExtra("tip");

        Button btnYil = (Button) findViewById(R.id.btnExcelYil);
        Button btnYilAy = (Button) findViewById(R.id.btnExcelAy);
        Button btnTar = (Button) findViewById(R.id.btnExcelTarihAraligi);
        Button btnBit = (Button) findViewById(R.id.btnExcelAnlasmasiBitenler);


        btnYil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show(tip);
            }
        });

        btnYilAy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show2(tip);
            }
        });

        btnTar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show3(tip);
            }
        });

        btnBit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                show4(tip);
            }
        });

        activity = this;
        context = getApplicationContext();
    }


    public int show(String type) {
        final String[] result = {"0"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("");

        final EditText input = new EditText(this);

        input.setInputType(InputType.TYPE_CLASS_TEXT);
        builder.setView(input);
        Calendar myCalendar = Calendar.getInstance();
        ;
        String myFormat2 = "yyyy";
        SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

        input.setText(sdf2.format(myCalendar.getTime()));


        builder.setPositiveButton("TAMAM", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                result[0] = input.getText().toString();
                if (HelpersRepository.isEmptyString(result[0])) {
                    Toast.makeText(ActivityAlacakTakipExcel.this, "Yıl giriniz!", Toast.LENGTH_SHORT).show();
                }
                String value = cariRepo.getPetkomCariViewYilaGoreRapor(Integer.valueOf(result[0]), type);
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);

            }
        });
        builder.setNegativeButton("VAZGEÇ", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        builder.show();

        return Integer.valueOf(result[0]);
    }

    public int show2(String type) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Yıl ve Ay Giriniz");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText input = new EditText(this);
        final EditText input2 = new EditText(this);

        input.setHint("Yıl");
        input2.setHint("Ay");

        String myFormat2 = "yyyy";
        SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);
        Calendar myCalendar = Calendar.getInstance();
        input.setText(sdf2.format(myCalendar.getTime()));

        String myFormat3 = "MM";
        SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.US);
        input2.setText(sdf3.format(myCalendar.getTime()));

        input.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        input2.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        layout.addView(input);
        layout.addView(input2);

        builder.setView(layout);

        builder.setPositiveButton("TAMAM", (dialog, which) -> {

            String yil = input.getText().toString();
            String ay = input2.getText().toString();

            if (yil.isEmpty()) {
                Toast.makeText(this, "Yıl giriniz!", Toast.LENGTH_SHORT).show();
                return;
            }

            String value = cariRepo.getCariAyExport(
                    Integer.valueOf(yil),
                    Integer.valueOf(ay),
                    type);

            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
            startActivity(intent);

        });

        builder.setNegativeButton("VAZGEÇ", (dialog, which) -> dialog.cancel());

        builder.show();


        return 1;
    }


    public int show3(String type) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Yıl ve Ay Giriniz");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText input = new EditText(this);
        final EditText input2 = new EditText(this);

        input.setHint("Başlangıç Tarihi");
        input2.setHint("Bitiş Tarihi");

        input.setFocusable(false);
        input2.setFocusable(false);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        input.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        input2.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        layout.addView(input);
        layout.addView(input2);


        input.setOnClickListener(v -> {

            DatePickerDialog dp = new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        Calendar c = Calendar.getInstance();
                        c.set(year, month, dayOfMonth);
                        input.setText(sdf.format(c.getTime()));

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));

            dp.show();
        });

        input2.setOnClickListener(v -> {

            DatePickerDialog dp = new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        Calendar c = Calendar.getInstance();
                        c.set(year, month, dayOfMonth);
                        input2.setText(sdf.format(c.getTime()));

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));

            dp.show();
        });

        builder.setView(layout);

        builder.setPositiveButton("TAMAM", (dialog, which) -> {

            String baslangic = input.getText().toString();
            String bitis = input2.getText().toString();

            String value = cariRepo.getCariTarihAraligiExport(baslangic, bitis, type);



            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
            startActivity(intent);

        });

        builder.setNegativeButton("VAZGEÇ", (dialog, which) -> dialog.cancel());

        builder.show();


        return 1;
    }


    public int show4(String type) {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Yıl ve Ay Giriniz");

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 20);

        final EditText input = new EditText(this);
        final EditText input2 = new EditText(this);

        input.setHint("Başlangıç Tarihi");
        input2.setHint("Bitiş Tarihi");

        input.setFocusable(false);
        input2.setFocusable(false);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        input.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        input2.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));

        layout.addView(input);
        layout.addView(input2);


        input.setOnClickListener(v -> {

            DatePickerDialog dp = new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        Calendar c = Calendar.getInstance();
                        c.set(year, month, dayOfMonth);
                        input.setText(sdf.format(c.getTime()));

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));

            dp.show();
        });

        input2.setOnClickListener(v -> {

            DatePickerDialog dp = new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {

                        Calendar c = Calendar.getInstance();
                        c.set(year, month, dayOfMonth);
                        input2.setText(sdf.format(c.getTime()));

                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));

            dp.show();
        });

        builder.setView(layout);

        builder.setPositiveButton("TAMAM", (dialog, which) -> {

            String baslangic = input.getText().toString();
            String bitis = input2.getText().toString();

            String value = cariRepo.getCariTarihBitisExport(baslangic, bitis, type);



            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
            startActivity(intent);

        });

        builder.setNegativeButton("VAZGEÇ", (dialog, which) -> dialog.cancel());

        builder.show();



        return 1;
    }

}