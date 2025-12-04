
package Kuleler;

public enum KuleTuru {
    FOTON("foton kulesi",50.0),
    POLARIS("polaris kulesi",70.0),
    KOZMIK("kozmik topcu kulesi",75.0);
    
    private final String kuleTuru;
    private final double maliyet;
    
    KuleTuru(String kuleTuru,double maliyet){
        this.kuleTuru=kuleTuru;
        this.maliyet=maliyet;
    }
    
    public String getTurAdi(){
        return kuleTuru;
    }
    public double getMaliyet(){
        return maliyet;
    }
}
