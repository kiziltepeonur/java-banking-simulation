package datamanager;

import models.Hesap;
import models.Islem;
import models.IslemTipi;
import models.Musteri;

import java.io.*;
import java.time.LocalDate;
import java.util.List;

public class DataManager {

    // Dosya isimleri
    private static final String MUSTERILER_FILE = "musteriler.txt";
    private static final String HESAPLAR_FILE = "hesaplar.txt";
    private static final String ISLEMLER_FILE = "islemler.txt";

    // Verileri ayırmak için
    private static final String AYIRICI = ";";

    // Verileri dosyaya kaydet
    public static void verileriKaydet(
            List<Musteri> musteriler,
            List<Hesap> hesaplar,
            List<Islem> islemler
    ) {

        kaydetMusteriler(musteriler);
        kaydetHesaplar(hesaplar);
        kaydetIslemler(islemler);

        System.out.println("[INFO] Veriler kaydedildi.");
    }

    // Verileri dosyadan yükle
    public static void verileriYukle(
            List<Musteri> musteriler,
            List<Hesap> hesaplar,
            List<Islem> islemler
    ) {

        yukleMusteriler(musteriler);
        yukleHesaplar(hesaplar);
        yukleIslemler(islemler);

        System.out.println("[INFO] Veriler yüklendi.");
    }

    // Müşterileri kaydet
    private static void kaydetMusteriler(List<Musteri> musteriler) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(MUSTERILER_FILE))) {

            for (Musteri musteri : musteriler) {

                String satir =
                        musteri.getId() +
                                AYIRICI +
                                musteri.getAdSoyad() +
                                AYIRICI +
                                musteri.getTcNo();

                writer.write(satir);
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("[ERROR] Müşteriler kaydedilemedi.");
        }
    }

    // Hesapları kaydet
    private static void kaydetHesaplar(List<Hesap> hesaplar) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(HESAPLAR_FILE))) {

            for (Hesap hesap : hesaplar) {

                String satir =
                        hesap.getHesapNo() +
                                AYIRICI +
                                hesap.getMusteriId() +
                                AYIRICI +
                                hesap.getBakiye();

                writer.write(satir);
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("[ERROR] Hesaplar kaydedilemedi.");
        }
    }

    // İşlemleri kaydet
    private static void kaydetIslemler(List<Islem> islemler) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(ISLEMLER_FILE))) {

            for (Islem islem : islemler) {

                String satir =
                        islem.getIslemId() +
                                AYIRICI +
                                islem.getHesapNo() +
                                AYIRICI +
                                islem.getMiktar() +
                                AYIRICI +
                                islem.getIslemTipi() +
                                AYIRICI +
                                islem.getIslemTarihi();

                writer.write(satir);
                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("[ERROR] İşlemler kaydedilemedi.");
        }
    }

    // Müşterileri yükle
    private static void yukleMusteriler(List<Musteri> musteriler) {

        File file = new File(MUSTERILER_FILE);

        // İlk açılışta dosya olmayabilir
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // Satırı parçala
                String[] parts = line.split(AYIRICI);

                if (parts.length == 3) {

                    Musteri musteri = new Musteri(
                            Integer.parseInt(parts[0]),
                            parts[1],
                            parts[2]
                    );

                    musteriler.add(musteri);
                }
            }

        } catch (Exception e) {

            System.out.println("[ERROR] Müşteriler yüklenemedi.");
        }
    }

    // Hesapları yükle
    private static void yukleHesaplar(List<Hesap> hesaplar) {

        File file = new File(HESAPLAR_FILE);

        // İlk açılışta dosya olmayabilir
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // Satırı parçala
                String[] parts = line.split(AYIRICI);

                if (parts.length == 3) {

                    Hesap hesap = new Hesap(
                            parts[0],
                            Integer.parseInt(parts[1])
                    );

                    hesap.paraYatir(Double.parseDouble(parts[2]));

                    hesaplar.add(hesap);
                }
            }

        } catch (Exception e) {

            System.out.println("[ERROR] Hesaplar yüklenemedi.");
        }
    }

    // İşlemleri yükle
    private static void yukleIslemler(List<Islem> islemler) {

        File file = new File(ISLEMLER_FILE);

        // İlk açılışta dosya olmayabilir
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                // Satırı parçala
                String[] parts = line.split(AYIRICI);

                if (parts.length == 5) {

                    Islem islem = new Islem(
                            Integer.parseInt(parts[0]),
                            parts[1],
                            Double.parseDouble(parts[2]),
                            IslemTipi.valueOf(parts[3]),
                            LocalDate.parse(parts[4])
                    );

                    islemler.add(islem);
                }
            }

        } catch (Exception e) {

            System.out.println("[ERROR] İşlemler yüklenemedi.");
        }
    }
}