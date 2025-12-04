
package Kuleler;
import Dusmanlar.Anomali;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.List;
import java.time.Instant;

public class PolarisKulesi extends SanalSabit {
    
    public PolarisKulesi(String kulekodu, KoordinatNoktalari konum) {
        super(kulekodu, "polaris", konum, 150.0, 15.0, 2.0, 0.0, 70.0);
    }
    
    // En yakındaki düşmanı seçer
    @Override
    public Anomali hedefSecimi(List<Anomali> quantians) {
        if (quantians == null || quantians.isEmpty()) {
            return null;
        }
        
        double karsilastirmaMesafesi = 120.0;
        int en_yakin_dusman = -1;
        
        for (int i = 0; i < quantians.size(); i++) {
            if(quantians.get(i).olduMu()){
                continue;
            }
            if (!dusmanSavunmaMenzilindeMi(quantians.get(i))) {
                continue;
            }
            
            double x = quantians.get(i).getKonumX() - this.boyutsalKonum.getX();
            double y = quantians.get(i).getKonumY() - this.boyutsalKonum.getY();
            double quantians_polariskulesi_mesafe = Math.sqrt(x*x + y*y);
            
            if (karsilastirmaMesafesi > quantians_polariskulesi_mesafe) {
                karsilastirmaMesafesi = quantians_polariskulesi_mesafe;
                en_yakin_dusman = i;
            }
        }
        
        if (en_yakin_dusman == -1) {
            return null;
        }
        
        return quantians.get(en_yakin_dusman);
    }
    
    // Düşmana verilecek net hasarı hesaplar (
    @Override
    public double quantumStrike(Anomali quantians) {
        double hasar = kuantumHasar;
        double zirh = quantians.GetZirhKatmani();
        hasar = kalkanFormulu(zirh, kuantumHasar);
        return hasar;
    }
    
    // Düşmana yavaşlatma uygular
    public void kriyozma(Anomali quantians) {
        quantians.yavaslat(0.5, 3);
        System.out.println(quantians.GetAnomaliKodu() + " dusmana 3 saniyelik %50 oraninda yavaslatma uygulandi");
    }
    
    
    @Override
    public void dalgaSalinimi(List<Anomali> butunquantians){
        Instant zaman = Instant.now();
        double suankiZaman = zaman.getEpochSecond() + (zaman.getNano() / 1_000_000_000.0);
        
        if(!dalgaSalinimiYapabilirMi(suankiZaman)){
            return;
        }
        
        Anomali quantians = hedefSecimi(butunquantians);
        if(quantians == null){
            return;
        }
        
        double hasar = quantumStrike(quantians);
        quantians.UygulaHasar(hasar);
        kriyozma(quantians);
        enerjiYenilemeSuresiniYenile(suankiZaman);
        System.out.println(kuleKodu + " " + quantians.GetAnomaliKodu() + " dusmana " + hasar + " hasar verdi");
    }
    
    @Override
    public void ekranaYazdir() {
        super.ekranaYazdir();
    }
}