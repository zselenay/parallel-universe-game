
package Kuleler;
import java.util.ArrayList;
import java.util.Iterator;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.Glow;
public class MermileriYonet {
    private ArrayList<Mermi> mermilistesi;
    public MermileriYonet(){
        this.mermilistesi=new ArrayList<>();
    }
    public void mermiEkle(Mermi mermi){
        mermilistesi.add(mermi);
    }
    public void guncelle(){
        Iterator<Mermi> iterator=mermilistesi.iterator();
        while(iterator.hasNext()){
            Mermi mermi=iterator.next();
            mermi.mermi_guncelle();
            if(!mermi.aktifMi()){
                iterator.remove();    
            }
        }
    }
    
    public void ciz(GraphicsContext grafik){
        for(Mermi mermi:mermilistesi){
            if(!mermi.aktifMi()){
                continue;
            }
           double x=mermi.getkonum().getX();
           double y=mermi.getkonum().getY();
           double boyut=mermi.getboyut();
           Color renk=mermi.getrenk();
           switch(mermi.getmermitipi().toLowerCase()){
               case "foton":
                   grafik.setFill(renk.deriveColor(0, 1, 1, 0.3));
                    grafik.fillOval(x - boyut * 1.5, y - boyut * 1.5, boyut * 3, boyut * 3);
                    grafik.setFill(renk);
                    grafik.fillOval(x - boyut/2, y - boyut/2, boyut, boyut);
                    break;
               case "polaris":
                    grafik.setFill(renk.deriveColor(0, 1, 1, 0.3));
                    grafik.fillOval(x - boyut * 1.5, y - boyut * 1.5, boyut * 3, boyut * 3);
                    grafik.setFill(renk);
                    grafik.fillOval(x - boyut/2, y - boyut/2, boyut, boyut);
                    break;
               case "kozmik":
                    grafik.setFill(renk.deriveColor(0, 1, 1, 0.3));
                    grafik.fillOval(x - boyut * 1.5, y - boyut * 1.5, boyut * 3, boyut * 3);
                    grafik.setFill(renk);
                    grafik.fillOval(x - boyut/2, y - boyut/2, boyut, boyut);
                    break;
                default:
                    grafik.setFill(renk);
                    grafik.fillOval(x - boyut/2, y - boyut/2, boyut, boyut);
           }
        }
    }
    public ArrayList<Mermi> getmermilistesi(){
        return mermilistesi;
    }
    public int getmermiSayisi(){
        return mermilistesi.size();
    }
    public void mermileritemizle(){
        mermilistesi.clear();
    }
}
