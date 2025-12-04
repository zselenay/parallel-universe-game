
package Dusmanlar;
import Oyun.EvrenDongusu;
import com.mycompany.paralelevrensavunmasi.OyunEkran;
public class Titresim extends Anomali {
 private static final int ekogucu = 50;
 private static final double momentumesigi = 4.0;
 private static final int gecisdirenci = 0;
 private static final boolean yercekimibagi = false;
 
public Titresim(String id) {
super(id, ekogucu, momentumesigi, gecisdirenci, yercekimibagi);
}
 
 @Override
public void VerilecekOdulKazan(EvrenDongusu evren,OyunEkran ekran) {
    if(evren!=null){
        double odul=evren.getQE()+10.0;
        evren.setQE(odul);
        ekran.QEduzenle(odul);
        ekran.logekle(GetAnomaliKodu()+" öldürüldü. +10 QE kazanıldı. Toplam QE: "+odul);
    }
    
}

 @Override
 public int UlastigindaCanAzalt() {
 return 5;
 }
} 
