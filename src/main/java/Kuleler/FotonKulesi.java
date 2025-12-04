
package Kuleler;

import Dusmanlar.Anomali;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.List;
import java.time.Instant;
//okcu kulesi

public class FotonKulesi extends SanalSabit {

    public FotonKulesi(String kulekodu, KoordinatNoktalari konum) {
        //menzil uzakligi yola gore degistirilebilir.
        super(kulekodu, "Foton Kulesi", konum, 150.0, 10.0, 1.0, 0.0, 50.0);

    }

    @Override

    public Anomali hedefSecimi(List<Anomali> quantians) {
        if (quantians == null || quantians.isEmpty()) {
            return null;
        }

        double karsilastirmaMesafesi = 120.0;
        int en_yakin_dusman = -1, i;
        for (i = 0; i < quantians.size(); i++) {
            if(quantians.get(i).olduMu()){
                continue;
            }
            if (!dusmanSavunmaMenzilindeMi(quantians.get(i))) {
            continue;
        }
            double x=quantians.get(i).getKonumX()-this.boyutsalKonum.getX();
            double y=quantians.get(i).getKonumY()-this.boyutsalKonum.getY();
            double quantians_fotonkulesi_mesafe = Math.sqrt(x*x+y*y);
            if (karsilastirmaMesafesi > quantians_fotonkulesi_mesafe) {
                karsilastirmaMesafesi = quantians_fotonkulesi_mesafe;
                en_yakin_dusman = i;
            }
        }
        if (en_yakin_dusman == -1) {
            return null;
        }
 
        
        return quantians.get(en_yakin_dusman);
    }

    //dusmana verilecek net hasari hesaplar.
    @Override
    public double quantumStrike(Anomali quantians) {
        double hasar = kuantumHasar;
        double zirh = quantians.GetZirhKatmani();
        if (zirh == 0.0) {
            hasar = kalkanFormulu(zirh, kuantumHasar);
            return hasar;
        } else {
            hasar = kalkanFormulu(zirh, kuantumHasar*0.50);
            return hasar;
        }
    }

    @Override
    public void dalgaSalinimi(List<Anomali> butunquantians) {
        Instant zaman=Instant.now();
        double suankiZaman = zaman.getEpochSecond() + (zaman.getNano() / 1_000_000_000.0);
        if(!dalgaSalinimiYapabilirMi(suankiZaman)){
            return;
        }
        Anomali quantians=hedefSecimi(butunquantians);
        if(quantians==null){
            return;
        }
        double hasar = quantumStrike(quantians);
        quantians.UygulaHasar(hasar);
        //oyun dongusu gelince duzenle.
        enerjiYenilemeSuresiniYenile(suankiZaman);
        System.out.println(kuleKodu + " " + quantians.GetAnomaliKodu() + "dusmana" + hasar + "hasar verdi");
    }

    //debug icin
    @Override
    public void ekranaYazdir() {
        super.ekranaYazdir(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }

}
