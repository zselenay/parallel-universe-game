
package YardimciFonksiyonlar;

import java.util.*;
public class KoordinatNoktalari {
    private double x;
    private double y;
    
    //kullanici baslangic degeri girerek baslar.
    public KoordinatNoktalari(int x,int y){
        this.x=x;
        this.y=y;
    }
    // private degerlerin baska siniflar tarafindan gorulmesini saglar.
    public double getX(){
        return this.x;
    }
    public double getY(){
        return this.y;
    }
    //verilerin class disindan degistirilebilmesini saglar.
    //haritayi olusturunca guvenlik kosullari eklenecek.
    public void setX(double yeniX){
        x=yeniX;
    }
    public void setY(double yeniY){
        y=yeniY;
    }
    public double ikiNoktaArasiMesafeHesapla(KoordinatNoktalari nokta1){
        double x1,x2,y1,y2;
        x1=nokta1.x;
        x2=x;
        y1=nokta1.y;
        y2=y;
        double toplam=Math.pow(x2-x1, 2.0)+Math.pow(y2-y1,2.0);
        double uzaklik=Math.sqrt(toplam);
        return uzaklik;
     }
    public void konumuEkranaYazdir(double uzaklik,KoordinatNoktalari nokta1){
        String konumx=Double.toString(nokta1.x);
        String konumy=Double.toString(nokta1.y);
        System.out.println("konum:("+konumx+","+konumy+")");
        
    }
}
