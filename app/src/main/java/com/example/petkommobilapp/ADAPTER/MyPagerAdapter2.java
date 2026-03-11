package com.example.petkommobilapp.ADAPTER;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.FRAGMENT.FragmentStokResim;


public class MyPagerAdapter2 extends FragmentStatePagerAdapter {
    public MyPagerAdapter2(FragmentManager fm) {
        super(fm);
    }

    @Override
    public Fragment getItem(int position) {
        if (position == 0) {
            return new FragmentStok();
        } else if (position == 1) {
            return new FragmentStokResim();
        } else {
            return null;
        }
    }

    @Override
    public int getCount() {
        return 2;
    }
}
