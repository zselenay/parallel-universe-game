
package Dusmanlar;
import Dusmanlar.Anomali;
import java.util.*;
import Oyun.EvrenDongusu;
import Dusmanlar.Yol;
import com.mycompany.paralelevrensavunmasi.OyunEkran;

public class AnomaliYardimciFonksiyonlar {
    private OyunEkran oyunekran;
    private EvrenDongusu evrendongusu; 
    public void setoyunekran(OyunEkran ekran){
        this.oyunekran=ekran;
    }
    public AnomaliYardimciFonksiyonlar(EvrenDongusu evrendongusu) {
        this.evrendongusu=evrendongusu;
        
       
    }
    public void setEvrenDongusu(EvrenDongusu evrendongusu) {
        this.evrendongusu = evrendongusu;
    }
   
    public void Baslat() {
        
        
        Yol patika=evrendongusu.getPatika();
        int[][] noktalar = patika.getNoktalar();

        List<Anomali> anomaliler=evrendongusu.getQuantians();
        
        double yasam_ozu=evrendongusu.getYasamOzu();
        
        if(anomaliler.isEmpty() && yasam_ozu <= 0){
            return;
        }
        

            for (int i = anomaliler.size()-1; i >= 0; i--) {
                Anomali a = anomaliler.get(i);
                a.yavaslatmaKontrolu();
                a.hareketEt(noktalar);
                if(a.getHedefIndex()>=noktalar.length){
                    yasam_ozu-=a.UlastigindaCanAzalt();
                    evrendongusu.setYasamOzu(yasam_ozu);
                    oyunekran.logekle(a.GetAnomaliKodu() + " usse ulasti enerji:" + evrendongusu.getYasamOzu());
                    anomaliler.remove(a);
                }
    }
    }
}
