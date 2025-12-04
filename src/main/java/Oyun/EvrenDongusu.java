
package Oyun;

import Kuleler.SanalSabit;
import Dusmanlar.Anomali;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.*;
import java.time.Instant;
import Dusmanlar.Yol;
import Dusmanlar.AnomaliYardimciFonksiyonlar;
import Kuleler.KuleFonksiyonlari;
import Dusmanlar.DusmanSayisi;
import com.mycompany.paralelevrensavunmasi.OyunEkran;

public class EvrenDongusu {
    private OyunEkran oyunekran;
    private double yasamOzu = 100.0;
    private double QE = 200.0;
    private int dalgaSayisi = 1;
    private List<SanalSabit> kuleler = new ArrayList<>();
    private List<Anomali> anomaliler = new ArrayList<>();
    private Yol patika;
    private AnomaliYardimciFonksiyonlar yardimcifonksiyon;
    private DusmanSayisi anomaliSayisi;
    private KuleFonksiyonlari kulefonksiyonu;
    private boolean devam = true;
    private boolean dalgaCalisiyorMu = false;
    
    public EvrenDongusu() {
        this.kuleler = new ArrayList<>();
        this.patika = new Yol();
        this.yardimcifonksiyon = new AnomaliYardimciFonksiyonlar(this);
        this.kulefonksiyonu = new KuleFonksiyonlari(this.kuleler, this);
    }
    
    public void setoyunekran(OyunEkran ekran) {
        this.oyunekran = ekran;
        this.anomaliSayisi = new DusmanSayisi(this, ekran);
    }
    
    public List<Anomali> AnomaliEkle() {
        anomaliler = anomaliSayisi.DalgaDusmanlariniHesapla(this.dalgaSayisi, this);
        dalgaCalisiyorMu = true;
        oyunekran.logekle("Evren akımı " + dalgaSayisi + " başladı. " + 
                         anomaliler.size() + " düşman doğdu.");
        return anomaliler;
    }
    
    public void guncelle() {
        if (!devam) {
            return;
        }
        
        if (yasamOzu <= 0) {
            devam = false;
            oyunekran.logekle("================================================");
            oyunekran.logekle("Yaşam özü sıfırın altına düştü. Oyuncu KAYBETTİ.");
            oyunekran.logekle("Ulaşılan evren akımı: " + (dalgaSayisi - 1));
            oyunekran.logekle("================================================");
            return;
        }
        
        if (dalgaSayisi > 2) {
            devam = false;
            oyunekran.logekle("================================================");
            oyunekran.logekle("TEBRİKLER!! Bütün evren akımlarını geçmeyi başardınız.");
            oyunekran.logekle("Son QE: " + QE);
            oyunekran.logekle("Kalan Yaşam Özü: " + yasamOzu);
            oyunekran.logekle("================================================");
            return;
        }
        
        if (dalgaCalisiyorMu) {
            yardimcifonksiyon.Baslat();
            for (Anomali anomali : anomaliler) {
            anomali.yavaslatmaKontrolu();
            }
            for (SanalSabit kule : kuleler) {
                kule.dalgaSalinimi(anomaliler);
            }
            Iterator<Anomali> iterator = anomaliler.iterator();
            while (iterator.hasNext()) {
                Anomali anomali = iterator.next();
                if (anomali.olduMu()) {
                    anomali.VerilecekOdulKazan(this,oyunekran);
                    iterator.remove();
                }
            }
            if (anomaliler.isEmpty()) {
                dalgaCalisiyorMu = false;
                oyunekran.logekle("================================================");
                oyunekran.logekle("Evren akımı " + dalgaSayisi + " tamamlandı.");
                oyunekran.logekle("Toplam QE: " + QE);
                oyunekran.logekle("Kalan yaşam özü: " + yasamOzu);
                oyunekran.logekle("================================================");
                dalgaSayisi++;
                if (!dalgaCalisiyorMu && dalgaSayisi <= 2) {
                    oyunekran.logekle(dalgaSayisi + ". dalga başlayacak");
                    AnomaliEkle();
                }
            }
        }
    }
    
    // Getter metodları
    public double getYasamOzu() { return yasamOzu; }
    public double getQE() { return QE; }
    public Yol getPatika() { return patika; }
    public int getDalgaSayisi() { return dalgaSayisi; }
    public List<SanalSabit> getKuleler() { return kuleler; }
    public List<Anomali> getQuantians() { return anomaliler; }
    public boolean oyunDevamMi() { return devam; }
    public boolean dalgaAktifMi() { return dalgaCalisiyorMu; }
    
    // Setter metodları
    public void setYasamOzu(double yasamozu) { yasamOzu = yasamozu; }
    public void setQE(double QE) { this.QE = QE; }
    public void setDalgaSayisi(int dalga) { dalgaSayisi = dalga; }
    public void setKuleler(List<SanalSabit> kule) { kuleler = kule; }
    public void setQuantians(List<Anomali> quantian) { anomaliler = quantian; }
    public AnomaliYardimciFonksiyonlar getYardimciFonksiyon(){
        return yardimcifonksiyon;
    }
}