package org.example;


public class Main {
    public static void main(String[] args) {
    Sistem s = new Sistem();
    Kitap kitap1 = new Kitap("1984","ABCD","Bilim Kurgu", 1);
    Kitap kitap2 = new Kitap("Kuyucaklı Yusuf","DEF ","Roman", 0);

    s.kitapListesi.add(kitap1);
    s.kitapListesi.add(kitap2);
    s.uyeler.put(101,"Eren");
    s.uyeler.put(102,"Mehmet");
    s.uyeler.put(103,"Can");

    s.tumKitaplar.forEach(System.out::println);

        s.rapor();

    }
}