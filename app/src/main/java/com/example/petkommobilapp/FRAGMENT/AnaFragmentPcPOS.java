package com.example.petkommobilapp.FRAGMENT;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.example.petkommobilapp.ADAPTER.MyPagerAdapterPCPOS;
import com.example.petkommobilapp.R;


public class AnaFragmentPcPOS extends Fragment {



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_ana2, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ViewPager viewPager = view.findViewById(R.id.viewPager);


        MyPagerAdapterPCPOS productPropertiesViewPagerAdapter = new MyPagerAdapterPCPOS(getChildFragmentManager());
        viewPager.setAdapter(productPropertiesViewPagerAdapter);
    }
}