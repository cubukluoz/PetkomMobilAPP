package com.example.petkommobilapp.VIEW;

import java.util.List;

public class Dashboard {
    public double ciro;
    public List<DashboardUrunRaporu> urunRaporu;

    public double getCiro() {
        return ciro;
    }

    public void setCiro(double ciro) {
        this.ciro = ciro;
    }

    public List<DashboardUrunRaporu> getUrunRaporu() {
        return urunRaporu;
    }

    public void setUrunRaporu(List<DashboardUrunRaporu> urunRaporu) {
        this.urunRaporu = urunRaporu;
    }
}
