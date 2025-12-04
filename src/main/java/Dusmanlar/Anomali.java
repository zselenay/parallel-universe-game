
package Dusmanlar;
import YardimciFonksiyonlar.KoordinatNoktalari;
import Oyun.EvrenDongusu;
import com.mycompany.paralelevrensavunmasi.OyunEkran;
public abstract class Anomali{

    //dusman id
    private final String anomalikodu;      
    //dusmanin sahip olablecegi maksimum enerji
    private final int kuantumLimiti;  
    //standart hiz
    private final double standartFrekans;
    //su anda sahip oldugu enerji miktari
    private int kalanEnerji;   
    //su anki hiz degeri
    private double hareketFrekansi; 
    // zirh
    private final int enerjiKalkani;   
    //ucan dusman kontrolu
    private final boolean fazUstuMu;    
    private long sonHasarZamani;
    private boolean hasarGordu=false;
    private KoordinatNoktalari konum;
    //yavaslatma bitimi zamani
    private long yavaslatmaBitisZamani;
    //yol üzerindeki hedef noktası
    private int hedef_index=0;
    private boolean yavaslatildiMi=false;
    private boolean polaristenhasargordu=false;
protected Anomali(String id, int maksEnerji, double hiz, int zirh, boolean ucar) {
        this.anomalikodu = id;
        this.kuantumLimiti = maksEnerji;
        this.kalanEnerji = maksEnerji; // Başlangıçta can = maksimum can
        this.hareketFrekansi = hiz;
        this.standartFrekans = hiz;
        this.enerjiKalkani = zirh;
        this.fazUstuMu = ucar;
       
        konum=new KoordinatNoktalari(0, 0);
    }
public String GetAnomaliKodu() {
        return this.anomalikodu;
    }

    public int GetKalanEnerji() {
        return this.kalanEnerji;
    }

    public int GetMaksimumEnerji() {
        return this.kuantumLimiti;
    }

    public double GetHizDegeri() {
        return this.hareketFrekansi;
    }
    
    public int GetZirhKatmani() {
        return this.enerjiKalkani;
    }

    // dusmanin ucup ucmadigina bakar.
    public boolean UcarMi() {
        return this.fazUstuMu;
    }
    public double getKonumX() { return this.konum.getX(); }
    public double getKonumY() { return this.konum.getY(); }
    public void setkonumX(double x){
        konum.setX(x);
    }
    public void setkonumY(double y){
        konum.setY(y);
    }
    public KoordinatNoktalari getkonum(){
        return this.konum;
    }
    public boolean hasarGorduMu(){
        long simdikiZaman = System.currentTimeMillis();
        if (simdikiZaman - sonHasarZamani < 200) { 
            return true;
        }
        return false;
    }
    public boolean polarisKulesindenEtkilendiMi(){
          return polaristenhasargordu;
    }
    //olduyse true yasiyorsa false
    public boolean olduMu() {
    return this.kalanEnerji <=0;
}
    public int getHedefIndex(){
        return hedef_index;
    }
    public void setHedefIndex(int index){
        this.hedef_index=index;
    }
    public void setPolarisEtkisi(boolean etki){
        this.polaristenhasargordu=etki;
    }
    public void UygulaHasar(double netHasar) {
        if (netHasar > 0) {
            this.kalanEnerji -= netHasar;
            if (this.kalanEnerji < 0) {
                this.kalanEnerji = 0;
            }
            this.sonHasarZamani = System.currentTimeMillis();
        }
    } 
  
    public void hareketEt(int[][] noktalar) {
        if (hedef_index >= noktalar.length) return;

        int hedefX = noktalar[hedef_index][0];
        int hedefY = noktalar[hedef_index][1];

        double x = konum.getX();
        double y = konum.getY();

        double dx = hedefX - x;
        double dy = hedefY - y;
        double mesafe = Math.sqrt(dx*dx + dy*dy);
        if (mesafe <=1.0) {
            konum.setX(hedefX);
            konum.setY(hedefY);
            hedef_index++;
            return;
        }

        double oran = Math.min(this.hareketFrekansi, mesafe);
        double yeniX = x + (dx / mesafe) * oran;
        double yeniY = y + (dy / mesafe) * oran;

        konum.setX(yeniX);
        konum.setY(yeniY);

        
    }

    public void yavaslat(double yuzde, int sureSaniye) {
        double yavaslatmaOrani = 1.0 - yuzde; 
        double yeniHiz = this.standartFrekans* yavaslatmaOrani;
        
        long yeniBitisZamani = System.currentTimeMillis() + (sureSaniye * 1000L);
        
        if (this.hareketFrekansi> yeniHiz || yeniBitisZamani > this.yavaslatmaBitisZamani) {
             this.hareketFrekansi = yeniHiz;
             this.yavaslatmaBitisZamani = yeniBitisZamani; 
             this.yavaslatildiMi=true;
        }
    }

    public void yavaslatmaKontrolu() {
        if (System.currentTimeMillis() > this.yavaslatmaBitisZamani && this.hareketFrekansi< this.standartFrekans) {
            this.hareketFrekansi = this.standartFrekans; 
            this.yavaslatmaBitisZamani = 0;
            this.yavaslatildiMi=false;
        }
    }
    public abstract void VerilecekOdulKazan(EvrenDongusu evren,OyunEkran ekran); 
   
    public abstract int UlastigindaCanAzalt(); 

    public void KonumGuncelle(double yeniX, double yeniY) {
        this.konum.setX(yeniX);
        this.konum.setY(yeniY);
    }
    public double getStandartFrekans(){
        return standartFrekans;
    }  
    public boolean yavaslatildiMi() {
    return yavaslatildiMi;
}
}