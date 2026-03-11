package com.example.petkommobilapp.FRAGMENT;

import android.Manifest;
import android.app.Dialog;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import com.example.petkommobilapp.ActivityA4Etiket;
import com.example.petkommobilapp.ActivityEksikListesi;
import com.example.petkommobilapp.ActivityEtiketBas;
import com.example.petkommobilapp.ActivityFiyatGor;
import com.example.petkommobilapp.ActivitySayim;
import com.example.petkommobilapp.ActivityStokDegisim;
import com.example.petkommobilapp.ActivityStokGiris;
import com.example.petkommobilapp.ActivityStokReyonTanimla;
import com.example.petkommobilapp.ActivityTopluEtiketBas;
import com.example.petkommobilapp.ActivityTopluFiyatDegistirme;
import com.example.petkommobilapp.ActivityUrunIade;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CaptureActivity;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.DecoderFactory;

import java.util.List;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link Fragment_Dialog_Barcode#newInstance} factory method to
 * create an instance of this fragment.
 */
public class Fragment_Dialog_Barcode extends DialogFragment {
    private static final String KEY_MOVIE_TITLE = "key_title";
    View view;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    public static String ARG_PARAM3;


    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public Fragment_Dialog_Barcode() {
        // Required empty public constructor
    }

    private BarcodeView barcodeView;

    public static Fragment_Dialog_Barcode newInstance(String param1, String param2) {
        Fragment_Dialog_Barcode fragment = new Fragment_Dialog_Barcode();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            int width = ViewGroup.LayoutParams.MATCH_PARENT;
            int height = ViewGroup.LayoutParams.MATCH_PARENT;
            dialog.getWindow().setLayout(width, height);
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        HelpersRepository.hideKeyboard(getActivity());
        view = inflater.inflate(R.layout.fragment__dialog__barcode, container, false);

        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            // İzin verilmemişse, kullanıcıdan izin isteyin
            ActivityCompat.requestPermissions(getActivity(),
                    new String[]{Manifest.permission.CAMERA}, 100);
        }
        barcodeView = view.findViewById(R.id.barcode_view);
        barcodeView.decodeContinuous(callback); // Continuous scanning

        //barcodeView.initializeFromIntent(getActivity().getIntent());
        return view;
    }

    // Define the BarcodeCallback
    private BarcodeCallback callback = new BarcodeCallback() {
        @Override
        public void barcodeResult(BarcodeResult result) {
            if (result != null) {
                String barcodeText = result.getText();
                // Handle the barcode result
                Toast.makeText(getActivity(), "Scanned: " + barcodeText, Toast.LENGTH_SHORT).show();
                // Optionally stop the scan or handle the result

                switch (ARG_PARAM3) {
                    case "ActivityEksikListesi":
                        ActivityEksikListesi.sendData(barcodeText);
                        dismiss();
                        break;

                    case "ActivityEtiketBas":
                        ActivityEtiketBas.sendData2(barcodeText);
                        dismiss();
                        break;

                    case "FragmentStok":
                    case "barkod2":
                    case "barkod3":
                    case "barkod4":
                    case "barkod5":
                    case "barkod6":
                    case "barkod7":
                    case "barkod8":
                    case "barkod9":
                    case "barkod10":
                        FragmentStok.sendDataBarkod(barcodeText, ARG_PARAM3);
                        dismiss();
                       break;


                    case "ActivityFiyatGor":
                        ActivityFiyatGor.sendData2(barcodeText);
                        dismiss();
                        break;

                    case "SiparisUrunFragment":
                        SiparisUrunFragment.sendData(barcodeText);

                        dismiss();
                        break;

                    case "ActivitySayim":
                        ActivitySayim.sendData(barcodeText);
                        dismiss();
                        break;

                    case "ActivityStokGiris":
                        ActivityStokGiris.sendData(barcodeText);
                        dismiss();
                        break;

                    case "ActivityTopluEtiketBas":
                        ActivityTopluEtiketBas.sendData(barcodeText);
                        dismiss();
                        break;
                    case "ActivityTopluFiyatDegistirme":
                        ActivityTopluFiyatDegistirme.sendData(barcodeText);
                        dismiss();
                        break;

                    case "FragmentTrendyolSiparisItemSendPetkom":
                        dismiss();
                        break;

                    case "ActivityA4Etiket":
                        ActivityA4Etiket.sendDataBarkodV2(barcodeText);
                        dismiss();
                        break;

                    case "PCPOS":
                        FragmentPcPos.sendDataBarkod(barcodeText);
                        dismiss();
                        break;

                    case "ActivityStokReyonTanimla":
                        ActivityStokReyonTanimla.sendData(barcodeText);
                        dismiss();
                        break;

                    case "ActivityUrunIade":
                        ActivityUrunIade.sendData(barcodeText);
                        dismiss();
                        break;

                    case "ActivityStokDegisim":
                        ActivityStokDegisim.sendDataBarkod(barcodeText);
                        dismiss();
                        break;
                }

                barcodeView.pause();
                dismiss();
            }
        }

        @Override
        public void possibleResultPoints(List<ResultPoint> resultPoints) {
            // This can be used to show more feedback if needed
        }
    };

    @Override
    public void onResume() {
        super.onResume();
        barcodeView.resume();
    }

    @Override
    public void onPause() {
        super.onPause();
        barcodeView.pause();
    }

}