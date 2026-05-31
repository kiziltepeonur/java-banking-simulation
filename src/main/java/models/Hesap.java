package models;

public class Hesap {

    private final String hesapNo;
    private final int musteriId;
    private double bakiye;

    //constructor
    public Hesap(String hesapNo, int musteriId) {
        this.hesapNo = hesapNo;
        this.musteriId = musteriId;
        this.bakiye = 0.0;
    }

    //Getter Metotları
    public String getHesapNo() {
        return hesapNo;
    }

    public int getMusteriId() {
        return musteriId;
    }

    public  double getBakiye() {
        return bakiye;
    }

    //toString
    @Override
    public String toString() {
        return "Hesap{" +
                "hesapNo='" + hesapNo + '\'' +
                ", musteriId=" + musteriId +
                ", bakiye=" + bakiye +
                '}';
    }

    //Para Çekme Metodu
    public void paraCek(double paraCekme) {
        if (paraCekme <= 0) {
            throw new IllegalArgumentException("Çekilecek tutar sıfırdan büyük olmalıdır.");
        }

        if (bakiye < paraCekme) {
            throw new IllegalArgumentException("Yetersiz bakiye.");
        }

        bakiye -= paraCekme;

      //  System.out.println("[INFO] Para çekme işlemi başarılı. Güncel bakiye: " + bakiye);
    }

    //Para Yatırma Metodu
    public void paraYatir(double paraYatirma) {
        if (paraYatirma <= 0) {
            throw  new IllegalArgumentException("Yatırılan tutar sıfırdan büyük olmalıdır");
        }
        bakiye+=paraYatirma;
      //  System.out.println("[INFO] Para yatırma işlemi başarılı. Güncel bakiye: " + bakiye);

    }


}

