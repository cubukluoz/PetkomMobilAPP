package com.example.petkommobilapp.ADAPTER;

import android.os.Parcelable;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.example.petkommobilapp.FRAGMENT.FragmentPcPos;
import com.example.petkommobilapp.FRAGMENT.FragmentPcPosPlu;


public class MyPagerAdapterPCPOS extends FragmentStatePagerAdapter {
    public MyPagerAdapterPCPOS(FragmentManager fm) {
        super(fm);
    }

    public static FragmentPcPos pcpos;

    @Override
    public Fragment getItem(int position) {
        if (position == 0) {
            pcpos = new FragmentPcPos();
            return pcpos;
        } else if (position == 1) {
            return new FragmentPcPosPlu();
        } else {
            return null;
        }
    }

    @Override
    public int getCount() {
        return 2;
    }

    @Override
    public void restoreState(@Nullable Parcelable state, @Nullable ClassLoader loader) {
        super.restoreState(state, loader);
    }
}
