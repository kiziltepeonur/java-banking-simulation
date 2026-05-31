package models;

public class Musteri {

    //Değişkenler
    private final int id;
    private String adSoyad;
    private final String tcNo;

    //constructor
    public Musteri(int id, String adSoyad, String tcNo) {
        this.id = id;
        this.adSoyad = adSoyad;
        this.tcNo = tcNo;
    }

    //Getter ve Setter
    public int getId() {
        return id;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getTcNo() {
        return tcNo;
    }


    //toString
    @Override
    public String toString() {
        return "Musteri{" +
                "id=" + id +
                ", adSoyad='" + adSoyad + '\'' +
                ", tcNo='" + tcNo + '\'' +
                '}';
    }
}
