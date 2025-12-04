
package Kuleler;

import Dusmanlar.Anomali;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.*;

public abstract class SanalSabit {

    // kuleye ozel id gosterir.
    protected String kuleKodu;
    //kulenin turunu gosterir
    protected String savunmaModeli;
    //kulenin konumunu gosterir
    protected KoordinatNoktalari boyutsalKonum;
    //ne kadar yakindan ates etmeye baslayacagini gosterir
    protected double menzilYaricapi;
    //kulenin ne kadar hasar verdigini gosterir.
    protected double kuantumHasar;
    //ne kadar surede atis yapabilecegini gosterir
    protected double enerjiYenilemeSuresi;
    //en son atisi ne zaman yaptigini gosterir.
    protected double sonAtis;
    //kuleyi yapmanin maliyeti
    protected double enerjiBedeli;

    //baslangicta tum parametreleri al.
    public SanalSabit(String kuleKodu, String savunmaModeli, KoordinatNoktalari boyutsalKonum, double menzilYaricapi, double kuantumHasar, double enerjiYenilemeSuresi, double sonAtis, double enerjiBedeli) {
        this.kuleKodu = kuleKodu;
        this.savunmaModeli = savunmaModeli;
        this.boyutsalKonum = boyutsalKonum;
        this.menzilYaricapi = menzilYaricapi;
        this.kuantumHasar = kuantumHasar;
        this.enerjiYenilemeSuresi = enerjiYenilemeSuresi;
        this.sonAtis = sonAtis;
        this.enerjiBedeli = enerjiBedeli;
    }

    //get fonksiyonlari
    public String getKuleKodu() {
        return this.kuleKodu;
    }

    public String getSavunmaModeli() {
        return this.savunmaModeli;
    }

    public KoordinatNoktalari getBoyutsalKonum() {
        return this.boyutsalKonum;
    }

    public double getMenzilYaricapi() {
        return this.menzilYaricapi;
    }

    public double getKuantumHasar() {
        return this.kuantumHasar;
    }

    public double getEnerjiYenilemeSuresi() {
        return this.enerjiYenilemeSuresi;
    }

    public double getSonAtis() {
        return this.sonAtis;
    }

    public double getEnerjiBedeli() {
        return this.enerjiBedeli;
    }

    //kulenin hangi hedefe ates edecegini belirler
    public abstract Anomali hedefSecimi(List<Anomali> quantians);

    //ne kadar hasar verdigini hesaplar
    public abstract double quantumStrike(Anomali quantians);

    //ates etmesini saglar
    public abstract void dalgaSalinimi(List<Anomali> butunquantians);

    // ates edilmedi icin gerekli surenin gecip gecmedigine bakar.
    public boolean dalgaSalinimiYapabilirMi(double suanki_zaman) {
        double gecenSure = suanki_zaman - this.sonAtis;
        if (gecenSure >= this.enerjiYenilemeSuresi) {
            return true;
        }
        return false;
    }

    //ates ettikten sonra enerjinin tekrardan doldurulmasini saglar.
    protected void enerjiYenilemeSuresiniYenile(double suanki_zaman) {
        sonAtis = suanki_zaman;
    }

    // dusman yeterince yaklasmis mi diye bakar
    public boolean dusmanSavunmaMenzilindeMi(Anomali quantians) {
        if (quantians == null) {
            return false;
        }
        KoordinatNoktalari quantianKonum = quantians.getkonum();
        double mesafe = boyutsalKonum.ikiNoktaArasiMesafeHesapla(quantianKonum);
        if (mesafe > menzilYaricapi) {
            return false;
        } else {
            return true;
        }

    }

    //hangi kalkanin ne kadar hasar verecegini hesaplar
    protected double kalkanFormulu(double zirhTuru, double kuantumHasar) {
        double hasar = kuantumHasar * (1 - (zirhTuru / (zirhTuru + 100.0)));
        return hasar;
    }

    //debug icin
    public void ekranaYazdir() {
        System.out.println("kule kodu:" + kuleKodu);
        System.out.println(" savunma modeli: " + savunmaModeli);
        System.out.println("boyutsal konum x koordinati" + boyutsalKonum.getX());
        System.out.println("boyutsal konum y koordinati" + boyutsalKonum.getY());
        System.out.println("enerji bedeli:" + this.enerjiBedeli);
        System.out.println("enerji yenileme suresi:" + this.enerjiYenilemeSuresi);
        System.out.println("kuantum hasari:" + this.kuantumHasar);
        System.out.println("menzil yaricapi:" + this.menzilYaricapi);
        System.out.println("son atis:" + this.sonAtis);
    }
    public void setSavunmaModeli(String s){
        this.savunmaModeli=s;
    }
    //mermi ates etmesi icin metot
   public Mermi parcacikSicramasi(Anomali quantities, List<Anomali> tumDusmanlar){
    if(quantities == null || quantities.olduMu()){
        return null;
    }
    if(!dusmanSavunmaMenzilindeMi(quantities)){
        return null;
    }
    
    // Şu anki zaman
    double anlikZamanNoktasi = System.currentTimeMillis() / 1000.0;
    if(!dalgaSalinimiYapabilirMi(anlikZamanNoktasi)){
        return null;
    }
    
    enerjiYenilemeSuresiniYenile(anlikZamanNoktasi);
    double parcacikhizi = 8.0;
    
    return new Mermi(this, boyutsalKonum, quantities, kuantumHasar, savunmaModeli, parcacikhizi, tumDusmanlar);
}
   public Mermi parcacikSicramasi(Anomali quantities){
    return parcacikSicramasi(quantities, null);
}
}
