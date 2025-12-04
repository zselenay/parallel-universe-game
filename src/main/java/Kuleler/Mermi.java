package Kuleler;
import YardimciFonksiyonlar.KoordinatNoktalari;
import Dusmanlar.Anomali;
import javafx.scene.paint.Color;
import java.util.List;
import java.util.ArrayList;

public class Mermi {
    private SanalSabit atisyapankule;
    private KoordinatNoktalari konum;
    private KoordinatNoktalari hedef_konum;
    private Anomali dusman;
    private double hiz;
    private double hasar;
    private String mermi;
    private boolean ates;
    private Color renk;
    private double boyut;
    private List<Anomali> tumDusmanlar; 
    
   
    public Mermi(KoordinatNoktalari baslangic, Anomali dusman, double hasar, String mermi, double hiz){
        this(null, baslangic, dusman, hasar, mermi, hiz, null);
    }
    
    public Mermi(SanalSabit kule, KoordinatNoktalari baslangic, Anomali dusman, double hasar, String mermi, double hiz, List<Anomali> tumDusmanlar){
        this.atisyapankule = kule;
        this.konum = new KoordinatNoktalari((int)baslangic.getX(), (int)baslangic.getY());
        this.dusman = dusman;
        this.hedef_konum = dusman.getkonum();
        this.hasar = hasar;
        this.mermi = mermi;
        this.hiz = hiz;
        this.ates = true;
        this.tumDusmanlar = tumDusmanlar;
        
        switch(mermi.toLowerCase()){
            case "foton":
                this.renk = Color.web("#00E0FF");
                this.boyut = 6;
                break;
            case "polaris":
                this.renk = Color.web("#E800FF");
                this.boyut = 6;
                break;
            case "kozmik":
                this.renk = Color.web("#FF6B00"); 
                this.boyut = 8; 
                break;
            default:
                this.renk = Color.YELLOW;
                this.boyut = 6;
        }
    }
    
    public void mermi_guncelle(){
        if(!ates){
            return;
        }
        if(dusman == null || dusman.olduMu()){
            ates = false;
            return;
        }
        
        hedef_konum = dusman.getkonum();
        double dx = dusman.getKonumX() - konum.getX();
        double dy = dusman.getKonumY() - konum.getY();
        double mesafe = Math.sqrt(dx*dx + dy*dy);
        
        if(mesafe < hiz){
            ates = false;
            
            if(mermi.equalsIgnoreCase("kozmik")){

                kozmikPatlama();
            }
            else if(mermi.equalsIgnoreCase("polaris")){

                if(atisyapankule != null){
                    double netHasar = atisyapankule.quantumStrike(dusman);
                    dusman.UygulaHasar(netHasar);
                } else {
                    dusman.UygulaHasar(hasar);
                }
                dusman.yavaslat(0.5, 3);
                dusman.setPolarisEtkisi(true);
            }
            else {

                if(atisyapankule != null){
                    double netHasar = atisyapankule.quantumStrike(dusman);
                    dusman.UygulaHasar(netHasar);
                } else {
                    dusman.UygulaHasar(hasar);
                }
            }
            return;
        }

        double normalx = dx / mesafe;
        double normaly = dy / mesafe;
        konum.setX(konum.getX() + normalx * hiz);
        konum.setY(konum.getY() + normaly * hiz);
    }
    
    // Kozmik Topçu için alan hasarı
    private void kozmikPatlama(){
        if(tumDusmanlar == null || atisyapankule == null){
            dusman.UygulaHasar(hasar);
            return;
        }
        
        double anaHedefHasar = atisyapankule.quantumStrike(dusman);
        dusman.UygulaHasar(anaHedefHasar);
        final double alanyaricap = 100.0;
        KoordinatNoktalari patlamaNoktasi = dusman.getkonum();
        
        int kontrol = 0;
        int etkilenen = 0;
        
        for(Anomali diger : tumDusmanlar){
            kontrol++; 
            if(diger.GetAnomaliKodu().equals(dusman.GetAnomaliKodu())){
                continue;
            }
            if(diger.olduMu()){
                continue;
            }
            if(diger.UcarMi()){
                continue;
            }

            KoordinatNoktalari digerKonum = diger.getkonum();
            double xFark = patlamaNoktasi.getX() - digerKonum.getX();
            double yFark = patlamaNoktasi.getY() - digerKonum.getY();
            double mesafe = Math.sqrt(xFark*xFark + yFark*yFark);
            if(mesafe <= alanyaricap){
                etkilenen++;
                double alanHasari = atisyapankule.quantumStrike(diger);
                diger.UygulaHasar(alanHasari);
                
            } 
        }
        
    }
    
    // Getter metodları
    public KoordinatNoktalari getkonum(){
        return konum;
    }
    
    public Anomali getdusman(){
        return dusman;
    }
    
    public double gethasar(){
        return hasar;
    }
    
    public String getmermitipi(){
        return mermi;
    }
    
    public boolean aktifMi(){
        return ates;
    }
    
    public Color getrenk(){
        return renk;
    }
    
    public void setates(boolean a){
        this.ates = a;
    }
    
    public void mermiyiyoket(){
        this.ates = false;
    }
    
    public double getboyut(){
        return boyut;
    }
}