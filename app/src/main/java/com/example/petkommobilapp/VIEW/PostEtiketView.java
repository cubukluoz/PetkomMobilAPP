package com.example.petkommobilapp.VIEW;

import java.util.List;

public class PostEtiketView {
    public List<PostEtiket> etiketList;
    public String dizaynAdi;

    public List<PostEtiket> getEtiketList() {
        return etiketList;
    }

    public void setEtiketList(List<PostEtiket> etiketList) {
        this.etiketList = etiketList;
    }

    public String getDizaynAdi() {
        return dizaynAdi;
    }

    public void setDizaynAdi(String dizaynAdi) {
        this.dizaynAdi = dizaynAdi;
    }
}
