package org.example;

import java.util.*;
import java.util.Stack;
import java.util.stream.Collectors;

public class Sistem {
    LinkedList<Kitap> kitapListesi = new LinkedList<>();
    Stack<String> sonIslemler = new Stack<>();
    Queue<String> oduncSirasi = new LinkedList<>();
    Set<Kitap> tumKitaplar = new HashSet<>();
    HashMap< Integer, String> uyeler = new HashMap<>();

    public void islemKaydet(String islem) {
        if (sonIslemler.size() >= 10) sonIslemler.remove(0);
        sonIslemler.push(islem);
    }

    public void geriAl() {
        if (!sonIslemler.isEmpty()) {
            System.out.println("Geri alınan işlem: " + sonIslemler.pop());
        }
    }
    public void sirayaGir(String uyeAd) {
        oduncSirasi.add(uyeAd);
    }
    public void rapor() {
        System.out.println("Kütüphane");
        System.out.println("Toplam Kitap Sayısı: " + kitapListesi.size());

        System.out.println("Son 10 İşlem: " + sonIslemler);

        System.out.println("Ödünç Sırasındaki Üyeler: " + oduncSirasi);

        System.out.println("En Çok Ödünç Alınan İlk 5 Kitap:");
        kitapListesi.stream()
                .sorted((k1, k2) -> Integer.compare(k2.getOduncSayisi(), k1.getOduncSayisi()))
                .limit(5)
                .forEach(k -> System.out.println(" - " + k.getAd() + " (" + k.getOduncSayisi() + " kez)"));

        System.out.println("Kategori :");
        Map<String, Long> istatistik = kitapListesi.stream()
                .collect(Collectors.groupingBy(k -> k.getTur(), Collectors.counting()));
        istatistik.forEach((kat, adet) -> System.out.println(" - " + kat + ": " + adet + " adet kitap"));
    }
}

