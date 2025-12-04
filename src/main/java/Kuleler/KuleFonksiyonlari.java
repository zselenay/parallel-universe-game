
package Kuleler;

import Dusmanlar.Enemy;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.*;
import Oyun.EvrenDongusu;
import Kuleler.SanalSabit;
import Dusmanlar.Yol;
import com.mycompany.paralelevrensavunmasi.OyunEkran;
public class KuleFonksiyonlari {
    MermileriYonet mermi=new MermileriYonet();
    private List<SanalSabit> kuleler;
    private int id_ver;
    private EvrenDongusu motor;
    OyunEkran oyunekran;
    public KuleFonksiyonlari(List<SanalSabit> kuleListesi,EvrenDongusu motor){
        this.kuleler=kuleListesi != null ? kuleListesi : new ArrayList<>();
        this.id_ver=this.kuleler.size();
        this.motor = motor;
        
    }
    public void setoyunekran(OyunEkran ekran){
        this.oyunekran=ekran;
    }
    private String IdOlustur(String kuleTuru){
        id_ver++;
        return kuleTuru + "-"+String.format("%03d",id_ver);
    }
    private boolean kuleKonumuGecerliMi(KoordinatNoktalari konum){
        double minMesafe=90.0;
        
        for(SanalSabit kule:kuleler){
            KoordinatNoktalari kuleKonum=kule.getBoyutsalKonum();
            double kuleArasiMesafe=kuleKonum.ikiNoktaArasiMesafeHesapla(konum);
            if(kuleArasiMesafe<minMesafe){
                return false;
            }
        }
        
        return true;
    }
   
    //kule olusturmak icin fonksiyon
    public void KuantumYapilandirma(String savunmaModeli,KoordinatNoktalari konum){
        
        String temizSavunmaModeli=savunmaModeli.toLowerCase().trim();
        double enerjiBedeli=this.motor.getQE();
        switch(temizSavunmaModeli){
            case "foton kulesi":
                if(enerjiBedeli>=50.0 && kuleKonumuGecerliMi(konum)){
                    String kuleKodu=IdOlustur(savunmaModeli);
                    FotonKulesi fotonKulesi=new FotonKulesi(kuleKodu,konum);
                    kuleler.add(fotonKulesi);
                    this.motor.setQE(enerjiBedeli-50.0);
                    oyunekran.logekle("kule basariyla eklendi.kalan QE:"+this.motor.getQE());
                    oyunekran.logekle("eklenen kulenin kodu: "+kuleKodu);
                }
                else if(!kuleKonumuGecerliMi(konum)){
                    oyunekran.logekle("seçtiğiniz konum geçerli değil.");
                    
                }
                else{
                    oyunekran.logekle("QE yetersiz.");
                }
                
                break;
            case "polaris kulesi":
                if(enerjiBedeli>=70.0 && kuleKonumuGecerliMi(konum)){
                    String kuleKodu=IdOlustur(savunmaModeli);
                    PolarisKulesi polarisKulesi=new PolarisKulesi(kuleKodu,konum);
                    kuleler.add(polarisKulesi);
                    this.motor.setQE(enerjiBedeli-70.0);
                    oyunekran.logekle("kule basariyla eklendi.kalan QE:"+this.motor.getQE());
                    oyunekran.logekle("eklenen kulenin kodu: "+kuleKodu);
                }
                else if(!kuleKonumuGecerliMi(konum)){
                     oyunekran.logekle("seçtiğiniz konum geçerli değil.");                    
                }
                else{
                    oyunekran.logekle("QE yetersiz.");
                 }
                break;
            case "kozmik topcu kulesi":
                if(enerjiBedeli>=75.0 && kuleKonumuGecerliMi(konum)){
                    String kuleKodu=IdOlustur(savunmaModeli);
                    KozmikTopcuKulesi kozmiktopcuKulesi=new KozmikTopcuKulesi(kuleKodu,konum);
                    kuleler.add(kozmiktopcuKulesi);
                    this.motor.setQE(enerjiBedeli-75.0);
                    oyunekran.logekle("kule basariyla eklendi.kalan QE:"+this.motor.getQE());
                    oyunekran.logekle("eklenen kulenin kodu: "+kuleKodu);
                }
                else if(!kuleKonumuGecerliMi(konum)){
                    oyunekran.logekle("seçtiğiniz konum geçerli değil.");                    
                }
                else{
                    oyunekran.logekle("QE yetersiz.");
                }
                
                break;
                
                
        }
        
    }
    //kule kaldirma fonksiyonu
    public void fizikselYansimaKaldirma(String kulekodu,KoordinatNoktalari konum){
        //kule bilgisi fonksiyonu yazdiktan sonra buraya ekle.
        System.out.println(kulekodu+" kule koduna sahip kuleyi yikmak istediginize emin misiniz?");
        System.out.println("evet/hayir");
        Scanner keyboard=new Scanner(System.in);
        String cevap=keyboard.nextLine().trim().toLowerCase();
        if(cevap.equals("hayir")){
            System.out.println("kule kaldirma islemi durduruldu.");
            return;
        }
        SanalSabit kule =null;
        for(SanalSabit kulebul:kuleler){
            if(kulebul.getKuleKodu().equals(kulekodu)){
                kule=kulebul;
                break;
            }
        }
        if(kule==null){
            System.out.println("savunma modeli bulunmadi.");
            return;
        }
        double enerjiBedeli=kule.enerjiBedeli;
        double QE=this.motor.getQE();
        this.motor.setQE(QE+enerjiBedeli*0.20);
        System.out.println(kule.kuleKodu+"kulesi kaldirildi.Oyuncuya "+enerjiBedeli*0.20+" QE iade edildi.");
        
        
    }
    //kule bilgilerini gosterme fonksiyonu
    public void SavunmaSpektrumuGoster(String kulekodu){
        SanalSabit kule=null;
        for(SanalSabit savunma:kuleler){
            String savunmaID =savunma.getKuleKodu();
            if(kulekodu.equals(savunmaID)){
                kule=savunma;
            }   
        }
        if(kule==null){
            System.out.println("verilen kule kodundaki kule bulunamadi.");
            return;
        }
    String savunmaModeli=kule.getSavunmaModeli();
    double boyutsalKonumX=kule.getBoyutsalKonum().getX();
    double boyutsalKonumY=kule.getBoyutsalKonum().getY();
    double menzilYaricapi=kule.getMenzilYaricapi();
    double kuantumHasar=kule.getKuantumHasar();
    double enerjiYenilemeSuresi=kule.getEnerjiYenilemeSuresi();
    double sonAtis=kule.getSonAtis();
    double enerjiBedeli=kule.getEnerjiBedeli();
   
    System.out.println("Savunma Modeli:"+savunmaModeli);
    System.out.println("Kulenin konumu:("+boyutsalKonumX+","+boyutsalKonumY+") ");
    System.out.println("Kulenin hasar verebilecegi maksimum alan:"+menzilYaricapi);
    System.out.println("kulenin verdigi hasar miktari:"+kuantumHasar);
    System.out.println("Kulenin enerji yenilemesi icin gereken sure:"+enerjiYenilemeSuresi);
    System.out.println("kulenin en son yaptigi atis:"+sonAtis);
    System.out.println("kuleyi olusturmak icin gereken enerji bedeli:"+enerjiBedeli);
    }
    public List<SanalSabit> getKuleler() {
    return kuleler;
}
    
}
