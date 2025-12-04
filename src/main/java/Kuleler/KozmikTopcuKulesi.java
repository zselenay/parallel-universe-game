
package Kuleler;

import Dusmanlar.Anomali;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.*;
import java.lang.Math;
import java.time.Instant;
//topcu kulesi

public class KozmikTopcuKulesi extends SanalSabit {

    private static final double hasarAlani = 100.0;

    public KozmikTopcuKulesi(String kulekodu, KoordinatNoktalari konum) {
        //harita ayarlandiktan sonra menzil degisecek
        super(kulekodu, "kozmik", konum, 150.0, 20.0, 3.0, 0.0, 75.0);
    }

    @Override
    public Anomali hedefSecimi(List<Anomali> quantians) {
        if (quantians == null || quantians.isEmpty()) {
            return null;
        }
    
        double karsilastirmaMesafesi = 120.0;
        int en_yakin_dusman = -1, i;

        for (i = 0; i < quantians.size(); i++) {
            if (quantians.get(i).UcarMi() || quantians.get(i).olduMu()) {
                continue;
            }
            if (!dusmanSavunmaMenzilindeMi(quantians.get(i))) {
            continue;
        }
            double x=quantians.get(i).getKonumX()-this.boyutsalKonum.getX();
            double y=quantians.get(i).getKonumY()-this.boyutsalKonum.getY();
            double quantians_kozmikkulesi_mesafe = Math.sqrt(x*x+y*y);
            if (karsilastirmaMesafesi > quantians_kozmikkulesi_mesafe) {
                karsilastirmaMesafesi = quantians_kozmikkulesi_mesafe;
                en_yakin_dusman = i;
            }
        }
        if (en_yakin_dusman == -1) {
            return null;
        }
        return quantians.get(en_yakin_dusman);
    }

    @Override
    public double quantumStrike(Anomali quantians) {
        double hasar = kuantumHasar;
        double zirh = quantians.GetZirhKatmani();

        hasar = kalkanFormulu(zirh, kuantumHasar);
        return hasar;
    }

    private List<Anomali> hasardanEtkilenecekquantians(Anomali quantians, List<Anomali> butun_quantians) {
        List<Anomali> kuledenEtkilenenler = new ArrayList<>();
        KoordinatNoktalari quantiansYer = quantians.getkonum();
        for (Anomali quantian : butun_quantians) {
            KoordinatNoktalari quantianYer = quantian.getkonum();
            double x_fark = quantiansYer.getX() - quantianYer.getX();
            double y_fark = quantiansYer.getY() - quantianYer.getY();
            double iki_dusman_arasi_uzaklik = Math.sqrt(x_fark * x_fark + y_fark * y_fark);
            if (quantian.olduMu() || quantian.UcarMi() || quantian.GetAnomaliKodu().equals(quantians.GetAnomaliKodu()) || iki_dusman_arasi_uzaklik > 50.0) {
                continue;
            }
            kuledenEtkilenenler.add(quantian);
        }
        return kuledenEtkilenenler;
    }

    @Override
    public void dalgaSalinimi(List<Anomali> butun_quantians) {
        Instant zaman=Instant.now();
        double suankiZaman = zaman.getEpochSecond() + (zaman.getNano() / 1_000_000_000.0);
        if(!dalgaSalinimiYapabilirMi(suankiZaman)){
            return;
        }
        Anomali quantians=hedefSecimi(butun_quantians);
        if(quantians==null){
            return;
        }
        double hasar = quantumStrike(quantians);
        quantians.UygulaHasar(hasar);
        //oyun dongusu gelince duzenle.
        enerjiYenilemeSuresiniYenile(suankiZaman);
        System.out.println(kuleKodu + " " + quantians.GetAnomaliKodu() + "dusmana" + hasar + "hasar verdi");
        //oyun dongusu gelince butun_quantians kismini duzenle
        List<Anomali> yakindakiDusmanlar = hasardanEtkilenecekquantians(quantians, butun_quantians);
        for (Anomali quantian : yakindakiDusmanlar) {
            double hasar1 = quantumStrike(quantian);
            quantian.UygulaHasar(hasar1);
            System.out.println(kuleKodu + " " + quantian.GetAnomaliKodu() + "dusmana" + hasar + "hasar verdi");

        }
    }

    //debug icin
    @Override
    public void ekranaYazdir() {
        super.ekranaYazdir(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
}
