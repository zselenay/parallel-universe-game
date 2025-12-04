package Dusmanlar;

import java.util.*;
import Dusmanlar.Anomali;
import Oyun.EvrenDongusu;
import com.mycompany.paralelevrensavunmasi.OyunEkran;

public class DusmanSayisi {
    private EvrenDongusu motor;
    private OyunEkran oyunekran;
    private final Random random = new Random();
    private int id_ver=0;
    
    private String IdOlustur(String anomaliTuru){
        id_ver++;
        return anomaliTuru + "-"+String.format("%03d",id_ver);
    }
    
    List<Anomali> anomalisayisi=new ArrayList<>();
    
    public DusmanSayisi(EvrenDongusu evrendongusu,OyunEkran oyunekran){
        this.motor=evrendongusu;
        this.oyunekran=oyunekran;
    }
    
    public List<Anomali> DalgaDusmanlariniHesapla(int dalgaNo,EvrenDongusu evrendongusu) {
        anomalisayisi.clear();
        int[] dusmanSayilari = new int[3]; // [Standart, Zırhlı, Uçan]
        int minimumDusman, maksimumDusman;

        if (dalgaNo == 1) {
            dusmanSayilari[0] = 2; 
            dusmanSayilari[1] = 1; 
            dusmanSayilari[2] = 1; 
            minimumDusman = 4; 
            maksimumDusman = 5; 
        } else if (dalgaNo == 2) {
            dusmanSayilari[0] = 1; 
            dusmanSayilari[1] = 1;
            dusmanSayilari[2] = 1;
            minimumDusman = 5; 
            maksimumDusman = 10;
        } else {
            return anomalisayisi;
        }
        
        int mevcutToplami = dusmanSayilari[0] + dusmanSayilari[1] + dusmanSayilari[2];
        
        int toplamDusman = random.nextInt(maksimumDusman - minimumDusman + 1) + minimumDusman;
        int rastgeleEklenecek = toplamDusman - mevcutToplami;

        for (int i = 0; i < rastgeleEklenecek; i++) {
            int rastgeleTip = random.nextInt(3);
            dusmanSayilari[rastgeleTip]++;
        }
        
        double x0 = evrendongusu.getPatika().getYolX()[0];
        double y0 = evrendongusu.getPatika().getYolY()[0];
        double x1 = evrendongusu.getPatika().getYolX()[1];
        double y1 = evrendongusu.getPatika().getYolY()[1];
        double dx = x1 - x0;
        double dy = y1 - y0;
        double uzunluk = Math.sqrt(dx*dx + dy*dy);
        double nx = dx / uzunluk; 
        double ny = dy / uzunluk;
        
        int globalDusmanIndex = 0;
        
        for(int i=0; i<dusmanSayilari.length; i++){
            int olusturulacakAdet = dusmanSayilari[i];
            String turkodu;
            
            if(i==0){
                turkodu = "titresim";
            } else if(i==1){
                turkodu = "quantum";
            } else{
                turkodu = "havaakimi";
            }
            
            for(int j=0; j<olusturulacakAdet; j++){
                String id = IdOlustur(turkodu);
                Anomali yenianomali = null;
                
                if(turkodu.equals("titresim")){
                    yenianomali = new Titresim(id);
                } else if(turkodu.equals("quantum")){
                    yenianomali = new Quantum(id);
                } else{
                    yenianomali = new Havaakimi(id);
                }
                
                if(yenianomali != null){
                   
                    double mesafe = 80 * (globalDusmanIndex + 1);
                    double rastgeleOffset = random.nextDouble() * 80 - 40; 
                    
                    double dogusx = x0 - nx * mesafe + ny * rastgeleOffset;
                    double dogusy = y0 - ny * mesafe - nx * rastgeleOffset;
                    
                    yenianomali.setkonumX(dogusx);
                    yenianomali.setkonumY(dogusy);
                    anomalisayisi.add(yenianomali);
                    
                    globalDusmanIndex++; 
                }
            }
        }
       
        oyunekran.logekle("Evren Akımı "+dalgaNo+" düşmanları oluşturuldu: "+
                         dusmanSayilari[0]+" Titreşim, "+
                         dusmanSayilari[1]+" Quantum, "+
                         dusmanSayilari[2]+" Hava Akımı");
        return anomalisayisi;
    }
}
