package app;

import analytics.BankAnalytics;
import models.Hesap;
import models.Islem;
import service.DataGeneratorService;
import datamanager.DataManager;
import util.InputUtil;

public class BankApp {

    public static void main(String[] args) {

        //Program açılırken kayıtlı verileri yükle
        DataManager.verileriYukle(
                DataGeneratorService.musteriler,
                DataGeneratorService.hesaplar,
                DataGeneratorService.islemler
        );

        //Dosya boşsa (ilk açılış) ilk verileri oluştur
        if (DataGeneratorService.musteriler.isEmpty()) {
            DataGeneratorService.verileriUret();
        }

        BankAnalytics analytics = new BankAnalytics();

        while (true) {

            System.out.println("\n--- KZLTP Bankamatik Sistemi ---");
            System.out.println("1- Para Yatır");
            System.out.println("2- Para Çek");
            System.out.println("3- Hesapları Listele");
            System.out.println("4- Raporları Göster");
            System.out.println("0- Çıkış");

            int secim = InputUtil.getInt("Seçiminiz: ");

            switch (secim) {

                case 1 -> paraYatirMenu();
                case 2 -> paraCekMenu();
                case 3 -> hesaplariListele();
                case 4 -> raporlariGoster(analytics);
                case 0 -> {
                    // çıkış yapmadan önce kaydetme
                    System.out.println("Sistemden çıkılıyor. Veriler kaydediliyor...");
                    DataManager.verileriKaydet(DataGeneratorService.musteriler, DataGeneratorService.hesaplar, DataGeneratorService.islemler);
                    return;
                }
                default -> System.out.println("Geçersiz seçim (1-4 arası)");
            }

            // işlem sonrası kontrol
            String devam = InputUtil.getString("\nDevam etmek istiyor musunuz? (e/0): ");

            // null-safe kontrol
            if ("0".equals(devam)) {
                // çıkış yapmadan önce kaydetme
                System.out.println("Sistem kapatılıyor. Veriler kaydediliyor...");
                DataManager.verileriKaydet(DataGeneratorService.musteriler, DataGeneratorService.hesaplar, DataGeneratorService.islemler);
                return;
            }
        }
    }

    // para yatırma işlemi
    private static void paraYatirMenu() {

        String girilenHesapNo =
                InputUtil.getString("İşlem yapmak istediğiniz hesap numarasını giriniz: ");

        Hesap bulunanHesap = DataGeneratorService.hesaplar.stream()
                .filter(hesap -> hesap.getHesapNo().equals(girilenHesapNo))
                .findFirst()
                .orElse(null);

        if (bulunanHesap == null) {
            System.out.println("Hatalı veya bulunamayan Hesap Numarası!");
            return;
        }

        double miktar = InputUtil.getDouble("Yatırılacak miktarı giriniz: ");

        bulunanHesap.paraYatir(miktar);

        System.out.println("İşlem başarılı! Yeni Bakiye: " + bulunanHesap.getBakiye() + " TL");

        int yeniIslemId = DataGeneratorService.islemler.size() + 1;
        Islem yeniIslem = new Islem(yeniIslemId, bulunanHesap.getHesapNo(), miktar, models.IslemTipi.YATIRMA, java.time.LocalDate.now());
        DataGeneratorService.islemler.add(yeniIslem);
    }

    // para çekme işlemi
    private static void paraCekMenu() {

        String girilenHesapNo =
                InputUtil.getString("İşlem yapmak istediğiniz hesap numarasını giriniz: ");

        Hesap bulunanHesap = DataGeneratorService.hesaplar.stream()
                .filter(hesap -> hesap.getHesapNo().equals(girilenHesapNo))
                .findFirst()
                .orElse(null);

        if (bulunanHesap == null) {
            System.out.println("Hatalı veya bulunamayan Hesap Numarası!");
            return;
        }

        double miktar = InputUtil.getDouble("Çekilecek miktarı giriniz: ");

        try {
            bulunanHesap.paraCek(miktar);
            System.out.println("İşlem başarılı! Yeni Bakiye: " + bulunanHesap.getBakiye() + " TL");

            int yeniIslemId = DataGeneratorService.islemler.size() + 1;
            Islem yeniIslem = new Islem(yeniIslemId, bulunanHesap.getHesapNo(), miktar, models.IslemTipi.CEKME, java.time.LocalDate.now());
            DataGeneratorService.islemler.add(yeniIslem);
        } catch (Exception e) {
            System.out.println("İşlem Başarısız: " + e.getMessage());
        }
    }

    // hesap listeleme
    private static void hesaplariListele() {

        System.out.println("\nTüm Hesaplar");

        DataGeneratorService.hesaplar
                .forEach(System.out::println);
    }

    // stream raporları
    private static void raporlariGoster(BankAnalytics analytics) {

        System.out.println("\nBanka Analiz Raporu\n");

        System.out.println(
                "Toplam Bakiye: " +
                        analytics.toplamBankaBakiyesiHesapla() +
                        " TL\n"
        );

        System.out.println(
                "En Zengin Hesap: " +
                        analytics.enZenginHesabiGetir()
        );

        System.out.println("\nSon 5 Günün 500 TL Üzeri Yatırımları:");

        analytics
                .sonGunlerdekiBuyukYatirimlar(5, 500.0)
                .forEach(System.out::println);

        System.out.println("\nHer Hesabın Toplam İşlem Sayısı:");

        analytics.hesapBazliIslemSayisi()
                .forEach((hesapNo, islemSayisi) ->
                        System.out.println("Hesap: " + hesapNo + " -> " + islemSayisi + " işlem"));
    }
}
