package models;

import java.time.LocalDate;

public class Islem {

    //Değişkenler
    private final int islemId;
    private final String hesapNo;
    private final double miktar;
    private final IslemTipi islemTipi;
    private final LocalDate islemTarihi;

    //Constructor
    public Islem(int islemId, String hesapNo, double miktar, IslemTipi islemTipi, LocalDate islemTarihi) {
        this.islemId = islemId;
        this.hesapNo = hesapNo;
        this.miktar = miktar;
        this.islemTipi = islemTipi;
        this.islemTarihi = islemTarihi;
    }

    //Getter Metotları
    public int getIslemId() {
        return islemId;
    }

    public String getHesapNo() {
        return hesapNo;
    }

    public double getMiktar() {
        return miktar;
    }

    public IslemTipi getIslemTipi() {
        return islemTipi;
    }

    public LocalDate getIslemTarihi() {
        return islemTarihi;
    }

    //toString
    @Override
    public String toString() {
        return "Islem{" +
                "islemId=" + islemId +
                ", hesapNo='" + hesapNo + '\'' +
                ", miktar=" + miktar +
                ", islemTipi=" + islemTipi +
                ", islemTarihi=" + islemTarihi +
                '}';
    }
}
