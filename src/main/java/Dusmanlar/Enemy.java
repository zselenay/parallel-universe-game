/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dusmanlar;

import YardimciFonksiyonlar.KoordinatNoktalari;

public interface Enemy {
    /**
     * her dusmanin kendine ozgu idleri var onlari belirler.
     * @return-dusman Id
     */
   
    String ID="";
    public String Id_al();
    /**
     * dusmanin hasar sonrasi ne kadar cani kaldıgini gosterir
     * @return-kalan can
     */
    public double kalan_can();
    /**
     * dusmanin ilk basta ne kadar cana sahip oldugunu gosterir.
     * @return - basta sahip oldugu can
     */
    public double max_can();
    /**
     * dusmanin kalkan miktarini gosterir
     * @return -kalkan miktari
     */
    public double zirh();
    /**
     * dusmanin ucup ucmadigini gosterir.
     * @return - 1 ucan 0 ucmayan
     */
    public boolean tip();
    /**
     * dusmanin konumunu dondurur.
     * @return -konum
     */
    public KoordinatNoktalari konum();
    /**
     * dusmanin usse ne kadar uzaklikta oldugunu dondurur.
     * @return -mesafe
     */
    public double usseYakinlik();
    /**
     * kule dusmana hasar verdiginde bu metot calisacak.
     * @param hasar 
     */
    public void hasar(double hasar);
    /**
     * kule yavaslatma uyguladiginda bu metot calisacak.
     * @param oran
     * @param sure 
     */
    public void yavaslatma(double oran,double sure);
    /**
     * dusmanin olup olmedigini kontrol eder. 1 yasiyor 0 olu
     * @return 
     */
    public boolean yasiyor_mu();
    
    
}
