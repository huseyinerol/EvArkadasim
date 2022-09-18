package com.example.evarkadas;

import java.io.Serializable;

public class istekler implements Serializable {
    public int id;
    public uyeler uye;
    public ilanlar ilan;
    public String onay;

    public istekler() {
    }

    public istekler(int id, uyeler uye, ilanlar ilan, String onay) {
        this.id = id;
        this.uye = uye;
        this.ilan = ilan;
        this.onay = onay;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public uyeler getUye() {
        return uye;
    }

    public void setUye(uyeler uye) {
        this.uye = uye;
    }

    public ilanlar getIlan() {
        return ilan;
    }

    public void setIlan(ilanlar ilan) {
        this.ilan = ilan;
    }

    public String getOnay() {
        return onay;
    }

    public void setOnay(String onay) {
        this.onay = onay;
    }
}
