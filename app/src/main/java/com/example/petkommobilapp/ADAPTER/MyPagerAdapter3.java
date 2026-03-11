package com.example.petkommobilapp.ADAPTER;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

import com.example.petkommobilapp.FRAGMENT.SiparisCariFragment;
import com.example.petkommobilapp.FRAGMENT.SiparisOzetFragment;
import com.example.petkommobilapp.FRAGMENT.SiparisUrunFragment;


public class MyPagerAdapter3 extends FragmentStatePagerAdapter {
    public MyPagerAdapter3(FragmentManager fm) {
        super(fm);
    }

    @Override
    public Fragment getItem(int position) {
        if (position == 0){
            return new SiparisCariFragment();
        }
        else if(position == 1){
            return new SiparisUrunFragment();
        }
        else if(position == 2){
            return new SiparisOzetFragment();
        }
        else{
            return null;
        }
    }

    @Override
    public int getCount() {
        return 3;
    }
}
