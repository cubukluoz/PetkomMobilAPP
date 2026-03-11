package com.example.petkommobilapp.DATA;

public class AYARLAR {
    public String EtiketUrl;
    public String ApiUrl;
    public boolean FatOffline;
    public boolean chkAnons;

    public String IcIp;
    public String DisIp;

    public String SeciliIP;

    public String getSeciliIP() {
        return SeciliIP;
    }

    public void setSeciliIP(String seciliIP) {
        SeciliIP = seciliIP;
    }

    public String getIcIp() {
        return IcIp;
    }

    public void setIcIp(String icIp) {
        IcIp = icIp;
    }

    public String getDisIp() {
        return DisIp;
    }

    public void setDisIp(String disIp) {
        DisIp = disIp;
    }

    public boolean isChkAnons() {
        return chkAnons;
    }

    public void setChkAnons(boolean chkAnons) {
        this.chkAnons = chkAnons;
    }

    public String getEtiketUrl() {
        return EtiketUrl;
    }

    public void setEtiketUrl(String etiketUrl) {
        EtiketUrl = etiketUrl;
    }

    public String getApiUrl() {
        return ApiUrl;
    }

    public void setApiUrl(String apiUrl) {
        ApiUrl = apiUrl;
    }

    public boolean isFatOffline() {
        return FatOffline;
    }

    public void setFatOffline(boolean fatOffline) {
        FatOffline = fatOffline;
    }
}
