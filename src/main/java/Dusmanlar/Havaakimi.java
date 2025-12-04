
package Dusmanlar;
import Oyun.EvrenDongusu;
import com.mycompany.paralelevrensavunmasi.OyunEkran;
public class Havaakimi extends Anomali {
    // can değeri
    private static final int eko_gucu = 50; 
    //hız değeri
    private static final double momentum_esigi = 6.0;    
    //zırh var mı yok mu
    private static final int gecis_direnci = 0;  
    //uçar mı uçmaz mı 
    private static final boolean yercekimibagi = true;   
   
    public Havaakimi(String id) {
        super(id, eko_gucu, momentum_esigi, gecis_direnci, yercekimibagi);
    }
    
   // Düşman öldüğünde oyuncuya kazandırılacak para miktarını döndürür.
    @Override
    public void VerilecekOdulKazan(EvrenDongusu evren,OyunEkran ekran) {
        if(evren!=null){
            double odul=evren.getQE()+15.0;
            evren.setQE(odul);
            ekran.QEduzenle(odul);
            ekran.logekle(GetAnomaliKodu()+" öldürüldü +15 QE kazanıldı.Toplam QE: "+odul);
        }
    
    
    
}
    // Düşman üsse ulaştığında oyuncunun canını ne kadar azaltacağını döndürür.
    @Override
    public int UlastigindaCanAzalt() {
        return 5;
    } 
   
}
