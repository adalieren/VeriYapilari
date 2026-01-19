package org.example;

public class Kitap {
    private String ad;
    private String ISBN;
    private String tur ;
    private int oduncSayisi;

    public Kitap(String ad, String ISBN, String tur, int oduncSayisi) {
        this.ad = ad;
        this.ISBN = ISBN;
        this.tur = tur;
        this.oduncSayisi = oduncSayisi;
    }
    public Kitap() {

    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getTur() {
        return tur;
    }

    public void setTur(String tur) {
        this.tur = tur;
    }
    public int getOduncSayisi() {
        return oduncSayisi;
    }
    public void setOduncSayisi(int oduncSayisi) {
        this.oduncSayisi = oduncSayisi;
    }
}
