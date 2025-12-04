
package Dusmanlar;

public class Yol {

    private final int[][] koordinatlar = {
        {0, 100},       
        {200, 100},
        {200, 700},     
        {500, 700},
        {500, 200},     
        {800, 200},
        {800, 600},     
        {1050, 600},
        {1050, 400},    
        {900, 400},     
        {900, 100},     
        {1200, 100}
    };
    private boolean noktaYakinMi(double x,double y,int i,double tolerans){
        int x1=koordinatlar[i][0];
        int y1=koordinatlar[i][1];
        int x2=koordinatlar[i+1][0];
        int y2=koordinatlar[i+1][1];
        double xUzaklik=x2-x1;
        double yUzaklik=y2-y1;
        double Uzaklik=xUzaklik*xUzaklik+yUzaklik*yUzaklik;
        if(Uzaklik==0){
            double mesafe=Math.sqrt((x-x1)*(x-x1)+(y-y1)*(y-y1));
            return mesafe<=tolerans;
        }
        double mesafe=Math.max(0,Math.min(1,((x-x1)*xUzaklik+(y-y1)*yUzaklik)/Uzaklik));
        double px=x1+mesafe*xUzaklik;
        double py=y1+mesafe*yUzaklik;
        double mesafe2=Math.sqrt((x-px)*(x-px)+(y-py)*(y-py));
        return mesafe2<=tolerans;
    }
    public boolean YolileKesisiyorMu(double x,double y,double tolerans){
        for(int i=0;i<koordinatlar.length-1;i++){
            if(noktaYakinMi(x,y,i,tolerans)){
                return true;
            }
        }
        return false;
    }
    public int[][] getNoktalar() {
        return koordinatlar;
    }

    public int getYolUzunlugu() {
        return koordinatlar.length;
    }
    public double[] getYolX(){
        double [] x_koordinatlari=new double[koordinatlar.length];
        for(int i=0;i<koordinatlar.length;i++){
            x_koordinatlari[i]=koordinatlar[i][0];
        }
        return x_koordinatlari;
        
    }
    public double [] getYolY(){
        double [] y_koordinatlari=new double[koordinatlar.length];
        for(int i=0;i<koordinatlar.length;i++){
            y_koordinatlari[i]=koordinatlar[i][1];
        }
        return y_koordinatlari;
    }
    private double noktaninyoladikuzakligi(double x,double y,int index){
        double x1=koordinatlar[index][0];
        double x2=koordinatlar[index+1][0];
        double y1=koordinatlar[index][1];
        double y2=koordinatlar[index+1][1];
        double xler=x2-x1;
        double yler=y2-y1;
        double uzunluk=(x2-x1)*(x2-x1)+(y2-y1)*(y2-y1);
        if(uzunluk==0){
            return Math.sqrt((x - x1) * (x - x1) + (y - y1) * (y - y1));
        }
        double a=Math.max(0, Math.min(1, ((x-x1)*xler+(y-y1)*yler)/uzunluk));
        double px=x1+a*xler;
        double py=y1+a*yler;
        return Math.sqrt((x-px)*(x-px)+(y-py)*(y-py));
    }
    public boolean kulealanindami(double x,double y,double min,double max){
        for(int i=0;i<koordinatlar.length-1;i++){
            double dikuzaklik=noktaninyoladikuzakligi(x, y, i);
            if(dikuzaklik>=min && dikuzaklik<=max){
                return true;
            }
        }
        return false;
    }
}
