package com.example.evarkadas;

import java.io.Serializable;

public class ilanlar implements Serializable {
    public int id;
    public uyeler uye;
    public String il, ilce, kira, kat, esya, ozel_oda,aranan_cinsiyet, kalan_cinsiyet, depozito, kalan_kisi, sigara, detay;

    public ilanlar() {
    }

    public ilanlar(int id, uyeler uye, String il, String ilce, String kira, String kat, String esya, String ozel_oda, String aranan_cinsiyet, String kalan_cinsiyet, String depozito, String kalan_kisi, String sigara, String detay) {
        this.id = id;
        this.uye = uye;
        this.il = il;
        this.ilce = ilce;
        this.kira = kira;
        this.kat = kat;
        this.esya = esya;
        this.ozel_oda = ozel_oda;
        this.aranan_cinsiyet = aranan_cinsiyet;
        this.kalan_cinsiyet = kalan_cinsiyet;
        this.depozito = depozito;
        this.kalan_kisi = kalan_kisi;
        this.sigara = sigara;
        this.detay = detay;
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

    public String getIl() {
        return il;
    }

    public void setIl(String il) {
        this.il = il;
    }

    public String getIlce() {
        return ilce;
    }

    public void setIlce(String ilce) {
        this.ilce = ilce;
    }

    public String getKira() {
        return kira;
    }

    public void setKira(String kira) {
        this.kira = kira;
    }

    public String getKat() {
        return kat;
    }

    public void setKat(String kat) {
        this.kat = kat;
    }

    public String getEsya() {
        return esya;
    }

    public void setEsya(String esya) {
        this.esya = esya;
    }

    public String getOzel_oda() {
        return ozel_oda;
    }

    public void setOzel_oda(String ozel_oda) {
        this.ozel_oda = ozel_oda;
    }

    public String getAranan_cinsiyet() {
        return aranan_cinsiyet;
    }

    public void setAranan_cinsiyet(String aranan_cinsiyet) {
        this.aranan_cinsiyet = aranan_cinsiyet;
    }

    public String getKalan_cinsiyet() {
        return kalan_cinsiyet;
    }

    public void setKalan_cinsiyet(String kalan_cinsiyet) {
        this.kalan_cinsiyet = kalan_cinsiyet;
    }

    public String getDepozito() {
        return depozito;
    }

    public void setDepozito(String depozito) {
        this.depozito = depozito;
    }

    public String getKalan_kisi() {
        return kalan_kisi;
    }

    public void setKalan_kisi(String kalan_kisi) {
        this.kalan_kisi = kalan_kisi;
    }

    public String getSigara() {
        return sigara;
    }

    public void setSigara(String sigara) {
        this.sigara = sigara;
    }

    public String getDetay() {
        return detay;
    }

    public void setDetay(String detay) {
        this.detay = detay;
    }
}
