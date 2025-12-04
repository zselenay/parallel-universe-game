
package Dusmanlar;
import Oyun.EvrenDongusu;
import com.mycompany.paralelevrensavunmasi.OyunEkran;
public class Quantum extends Anomali {

private static final int ekogucu = 75;
private static final double momentumesigi = 2.0;
private static final int gecisdirenci = 75;
private static final boolean yercekimibagi = false;

public Quantum(String id) {
super(id, ekogucu, momentumesigi, gecisdirenci, yercekimibagi);
}

@Override
public void VerilecekOdulKazan(EvrenDongusu evren,OyunEkran ekran) {
    if(evren!=null){
        double odul=evren.getQE()+20.0;
        evren.setQE(odul);
        ekran.QEduzenle(odul);
        ekran.logekle(GetAnomaliKodu()+" öldürüldü. +20QE kazanıldı. Toplam QE: "+odul);
        }
    
}

@Override
public int UlastigindaCanAzalt() {
return 10;
}
}