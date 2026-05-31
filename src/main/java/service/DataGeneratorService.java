package service;

import models.Hesap;
import models.Islem;
import models.IslemTipi;
import models.Musteri;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGeneratorService {

    // Ortak veri listeleri
    public static List<Musteri> musteriler = new ArrayList<>();
    public static List<Hesap> hesaplar = new ArrayList<>();
    public static List<Islem> islemler = new ArrayList<>();

    // Rastgele veri üretimi
    private static final Random random = new Random();

    // Sahte verileri üret
    public static void verileriUret() {

        // Müşteri verileri
        musteriler.clear();

        Musteri m1 = new Musteri(1, "Ahmet Yılmaz", "11111111111");
        Musteri m2 = new Musteri(2, "Mehmet Demir", "22222222222");
        Musteri m3 = new Musteri(3, "Ayşe Kaya", "33333333333");

        musteriler.add(m1);
        musteriler.add(m2);
        musteriler.add(m3);

        // Hesap verileri
        hesaplar.clear();

        for (int i = 1; i <= 5; i++) {

            // Rastgele müşteri seç
            Musteri randomMusteri =
                    musteriler.get(random.nextInt(musteriler.size()));

            Hesap hesap = new Hesap(
                    "TR100" + i,
                    randomMusteri.getId()
            );

            // Rastgele başlangıç bakiyesi
            double bakiye = 1000 + random.nextInt(4000);

            hesap.paraYatir(bakiye);

            hesaplar.add(hesap);
        }

        // İşlem verileri
        islemler.clear();

        for (int i = 1; i <= 10; i++) {

            // Rastgele hesap seç
            Hesap hesap =
                    hesaplar.get(random.nextInt(hesaplar.size()));

            // Rastgele işlem tipi
            boolean yatirmaMi = random.nextBoolean();

            // Rastgele işlem miktarı
            double miktar = 100 + random.nextInt(900);

            // Son 7 gün içinde rastgele tarih
            LocalDate tarih =
                    LocalDate.now().minusDays(random.nextInt(7));

            Islem islem = new Islem(
                    i,
                    hesap.getHesapNo(),
                    miktar,
                    yatirmaMi ? IslemTipi.YATIRMA : IslemTipi.CEKME,
                    tarih
            );

            islemler.add(islem);
        }
    }
}