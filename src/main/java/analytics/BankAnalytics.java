package analytics;

import models.Hesap;
import models.Islem;
import models.IslemTipi;
import service.DataGeneratorService;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BankAnalytics {

    // Belirlenen limitten büyük bakiyeye sahip hesapları getirir
    public List<Hesap> buyukOlanHesaplariGetir(double altLimit) {

        return DataGeneratorService.hesaplar
                .stream()
                .filter(hesap -> hesap.getBakiye() > altLimit)
                .toList();
    }

    // Bankadaki toplam bakiyeyi hesaplar
    public double toplamBankaBakiyesiHesapla() {

        return DataGeneratorService.hesaplar
                .stream()
                .mapToDouble(Hesap::getBakiye)
                .sum();
    }

    // En yüksek bakiyeye sahip hesabı getirir
    public Hesap enZenginHesabiGetir() {

        return DataGeneratorService.hesaplar
                .stream()
                .max(Comparator.comparing(Hesap::getBakiye))
                .orElse(null);
    }

    // Son günlerdeki büyük yatırımları listeler
    public List<Islem> sonGunlerdekiBuyukYatirimlar(int gunSayisi, double minMiktar) {

        return DataGeneratorService.islemler
                .stream()

                // sadece yatırma işlemleri
                .filter(islem -> islem.getIslemTipi() == IslemTipi.YATIRMA)

                // minimum tutardan büyük işlemler
                .filter(islem -> islem.getMiktar() > minMiktar)

                // belirlenen gün aralığındaki işlemler
                .filter(islem ->
                        islem.getIslemTarihi()
                                .isAfter(LocalDate.now().minusDays(gunSayisi))
                )

                // büyükten küçüğe sıralama
                .sorted(Comparator.comparing(Islem::getMiktar).reversed())

                .toList();
    }

    // Hesap bazlı toplam işlem sayısını veren metot
    public Map<String, Long> hesapBazliIslemSayisi() {
        return DataGeneratorService.islemler.stream()
                .collect(Collectors.groupingBy(Islem::getHesapNo, Collectors.counting()));
    }


}