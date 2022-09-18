package com.example.evarkadas;

import java.io.Serializable;

public class uyeler implements Serializable {
    public int id;
    public String ad;
    public String soyad;
    public String email;
    public String sifre;
    public String dogum;
    public String cinsiyet;
    public String sigara;
    public String alkol;
    public String meslek;
    public String beslenme;

    public uyeler() {
    }

    public uyeler(int id, String ad, String soyad, String email, String sifre, String dogum, String cinsiyet, String sigara, String alkol, String meslek, String beslenme) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.sifre = sifre;
        this.dogum = dogum;
        this.cinsiyet = cinsiyet;
        this.sigara = sigara;
        this.alkol = alkol;
        this.meslek = meslek;
        this.beslenme = beslenme;
    }

    public int getUye_id() {
        return id;
    }

    public void setUye_id(int uye_id) {
        this.id = id;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getDogum() {
        return dogum;
    }

    public void setDogum(String dogum) {
        this.dogum = dogum;
    }

    public String getCinsiyet() {
        return cinsiyet;
    }

    public void setCinsiyet(String cinsiyet) {
        this.cinsiyet = cinsiyet;
    }

    public String getSigara() {
        return sigara;
    }

    public void setSigara(String sigara) {
        this.sigara = sigara;
    }

    public String getAlkol() {
        return alkol;
    }

    public void setAlkol(String alkol) {
        this.alkol = alkol;
    }

    public String getMeslek() {
        return meslek;
    }

    public void setMeslek(String meslek) {
        this.meslek = meslek;
    }

    public String getBeslenme() {
        return beslenme;
    }

    public void setBeslenme(String beslenme) {
        this.beslenme = beslenme;
    }
}
