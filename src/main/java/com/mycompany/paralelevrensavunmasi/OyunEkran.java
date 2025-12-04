
package com.mycompany.paralelevrensavunmasi;
import javafx.scene.layout.BorderPane;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label; 
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import Oyun.EvrenDongusu;
import javafx.scene.Scene;
import YardimciFonksiyonlar.KoordinatNoktalari;
import javafx.geometry.Pos;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import Dusmanlar.Yol;
import javafx.scene.layout.StackPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.layout.Region;
import javafx.geometry.Insets;
import javafx.scene.shape.StrokeLineJoin;
import Kuleler.*;
import java.util.ArrayList;
import Kuleler.MermileriYonet;
import Kuleler.Mermi;
import java.util.List;
import Dusmanlar.Anomali;
import com.mycompany.paralelevrensavunmasi.LogKismi;
import javafx.scene.control.TextArea;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Priority;
import javafx.scene.text.Font;
import Dusmanlar.AnomaliYardimciFonksiyonlar;
import Dusmanlar.Havaakimi;
import Dusmanlar.Quantum;
import Dusmanlar.Titresim;
public class OyunEkran extends BorderPane{
    private AnomaliYardimciFonksiyonlar anomaliyardimci;
    private TextArea logYazilacakAlan;
    private ScrollPane logscrollpane;
    private LogKismi log;
    private MermileriYonet mermiyonet;
    private ArrayList <KuleNoktasi> kuleNokta=new ArrayList<>();
    private final Image usresmi;
    private final Image polariskulesiresmi;
    private final Image fotonkulesiresmi;
    private final Image kozmiktopcukulesiresmi;
    private final Image havaakimiresmi;
    private final Image quantumresmi;
    private final Image titresimresmi;
    private class KuleNoktasi{
        private double x,y,r;
        private boolean dolu;
        public KuleNoktasi(double x,double y,double r){
           this.x=x;
           this.y=y;
           this.r=r;
           this.dolu=false;
       }
        public boolean icindemi(double x2,double y2){
            double mesafe=Math.sqrt(Math.pow(x2-x,2)+Math.pow(y2-y, 2));
            return mesafe<=r;
        }
        public double getx(){
            return x;
        }
        public double gety(){
            return y;
        }
        public double getr(){
            return r;
        }
        public boolean dolu(){
            return dolu;
        }
        public void setdolu(boolean dolu){
            this.dolu=dolu;
        }
        
    }
    private boolean noktaYakinMi(double x,double y,double minMesafe){
        for (KuleNoktasi kule:kuleNokta){
            double mesafe=Math.sqrt(Math.pow(x-kule.getx(),2)+Math.pow(y-kule.gety(),2));
            if(mesafe<minMesafe){
                return true;
            }
        }
        return false;
    }
    private void kuleNoktalariniolustur(Yol yol, double uzaklik, double aralik, double yaricap){
    kuleNokta.clear();
    double[] x_koordinat = yol.getYolX();
    double[] y_koordinat = yol.getYolY();
    int yolUzunlugu = yol.getYolUzunlugu();
    double toplamMesafe = 0;
    double sonrakinoktamesafe = 0;
    double minnoktamesafe = yaricap * 2.2;
    
    double yolGenisligi = 30.0; 
    double guvenliMesafe = yolGenisligi + yaricap + 10;
    
    for(int i = 0; i < yolUzunlugu - 1; i++){
        double x1 = x_koordinat[i];
        double y1 = y_koordinat[i];
        double x2 = x_koordinat[i + 1];
        double y2 = y_koordinat[i + 1];
        double uzunlukhesabi = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        
        if(uzunlukhesabi == 0){
            continue;
        }
        
        while(toplamMesafe + uzunlukhesabi >= sonrakinoktamesafe){
            double a = (sonrakinoktamesafe - toplamMesafe) / uzunlukhesabi;
            double noktaX = x1 + a * (x2 - x1);
            double noktaY = y1 + a * (y2 - y1);
            double dx = x2 - x1;
            double dy = y2 - y1;
            double uzunluk = Math.sqrt(dx * dx + dy * dy);
            double normalx = -dy / uzunluk;
            double normaly = dx / uzunluk;

            double solX = noktaX + normalx * uzaklik;
            double solY = noktaY + normaly * uzaklik;
            if (solX >= 0 && solX <= 1200 && solY >= 0 && solY < 800){

                if(!noktaYakinMi(solX, solY, minnoktamesafe) && 
                   !yolUzerindeMi(solX, solY, x_koordinat, y_koordinat, yolUzunlugu, guvenliMesafe)){
                    kuleNokta.add(new KuleNoktasi(solX, solY, yaricap));
                }
            }
            
            double sagX = noktaX - normalx * uzaklik;
            double sagY = noktaY - normaly * uzaklik;
            if(sagX >= 0 && sagX <= 1200 && sagY >= 0 && sagY <= 800){

                if(!noktaYakinMi(sagX, sagY, minnoktamesafe) && 
                   !yolUzerindeMi(sagX, sagY, x_koordinat, y_koordinat, yolUzunlugu, guvenliMesafe)){
                    kuleNokta.add(new KuleNoktasi(sagX, sagY, yaricap));
                }
            }
            
            sonrakinoktamesafe += aralik;
        }
        toplamMesafe += uzunlukhesabi;
    }
}

private boolean yolUzerindeMi(double px, double py, double[] yolX, double[] yolY, int uzunluk, double guvenliMesafe){
    for(int i = 0; i < uzunluk - 1; i++){
        double x1 = yolX[i];
        double y1 = yolY[i];
        double x2 = yolX[i + 1];
        double y2 = yolY[i + 1];

        double mesafe = noktaCizgiyeMesafe(px, py, x1, y1, x2, y2);
        
        if(mesafe < guvenliMesafe){
            return true; 
        }
    }
    return false;
}

private double noktaCizgiyeMesafe(double px, double py, double x1, double y1, double x2, double y2){
    double dx = x2 - x1;
    double dy = y2 - y1;
    double uzunlukKare = dx * dx + dy * dy;
    
    if(uzunlukKare == 0){
        return Math.sqrt(Math.pow(px - x1, 2) + Math.pow(py - y1, 2));
    }
    
    double t = Math.max(0, Math.min(1, ((px - x1) * dx + (py - y1) * dy) / uzunlukKare));
    
    double yakinX = x1 + t * dx;
    double yakinY = y1 + t * dy;
    
    return Math.sqrt(Math.pow(px - yakinX, 2) + Math.pow(py - yakinY, 2));
}
    private void kuleNoktalariniciz(){
        for(KuleNoktasi nokta: kuleNokta){
            if(nokta.dolu()){
                cizim.setFill(Color.web("rgba(120, 0, 0, 0.4)"));
                cizim.setStroke(Color.web("rgba(200, 0, 0, 0.8)"));
            }else{
                cizim.setFill(Color.web("rgba(0, 255, 100, 0.2)"));
                cizim.setStroke(Color.web("rgba(0, 255, 150, 0.6)"));
            }
            cizim.setLineWidth(2.0);
            cizim.fillOval(nokta.getx()-nokta.getr(), nokta.gety()-nokta.getr(), nokta.getr()*2, nokta.getr()*2);
            cizim.strokeOval(nokta.getx()-nokta.getr(), nokta.gety()-nokta.getr(), nokta.getr()*2, nokta.getr()*2);
            if(!nokta.dolu()){
                cizim.setFill(Color.web("rgba(0, 255, 150, 0.8)"));
                cizim.fillOval(nokta.getx() - 3, nokta.gety() - 3, 6, 6);
            }
        }
    }
    private KuleNoktasi enYakinKuleNoktasi(double x,double y){
        KuleNoktasi enYakin=null;
        double enkisamesafe=Double.MAX_VALUE;
        for(KuleNoktasi kule:kuleNokta){
            if(!kule.dolu() && kule.icindemi(x, y)){
                double mesafe=Math.sqrt(Math.pow(kule.getx()-x,2)+Math.pow(kule.gety()-y, 2));
                if(mesafe<enkisamesafe){
                    enkisamesafe=mesafe;
                    enYakin=kule;
                }
            }
        }
        return enYakin;
    }
    private void noktayiDoluYap(double x,double y){
        for(KuleNoktasi kule:kuleNokta){
            if(kule.icindemi(x, y)){
                kule.setdolu(true);
                return;
            }
        }
        
    }
    private String secilenKule=null;
    private KuleFonksiyonlari kulemotoru;
    Canvas merkez=new Canvas(1200,800);
    GraphicsContext cizim=merkez.getGraphicsContext2D();
    //oyuncunun canini gosterecek -metin olarak
    private Label yasamOzu;
    //oyuncunun cnini gosterecek-gorsel olarak
    private ProgressBar yasamOzuGosterge;
    //oycunun para degerini gosterecek-metin olarak
    private Label QE;
    //hangi dalgada olundugunu gosterir-metin olarak
    private Label dalga;
    //kulenin sahip oldugu butonlar
    private Button[] kuleButon;
    private HBox ustgosterge;
    private Button fotonKulesibuton;
    private Button polarisKulesibuton;
    private Button kozmikTopcuKulesibuton;
    EvrenDongusu evrenDongusu;
    private void DalgaCizimi(GraphicsContext cizim, double deger){
        cizim.clearRect(0, 0, 250, 35);
        cizim.setStroke(Color.web("#00FFFF"));
        cizim.setLineWidth(2);
        cizim.beginPath();
        for(int i=0;i<320;i++){
            double y = 17 + 10 * Math.sin((i + deger) * 0.1);
            if(i==0){
                cizim.moveTo(i, y);
            }
            else{
                cizim.lineTo(i, y);
            }
        }
        cizim.stroke();
    }
    private void isiltiCizimi(GraphicsContext cizim){
        cizim.clearRect(0, 0, 300, 60);
        cizim.setFill(Color.web("#00E0FF", 0.7));
        for (int i = 0; i < 30; i++) {  
        double x = Math.random() * 340;
        double y = Math.random() * 45;
        double size = 1 + Math.random() * 3;  
        cizim.fillOval(x, y, size, size);
    }
    }
    private void QEisiltisiCiz(GraphicsContext cizim){
        cizim.clearRect(0, 0, 140, 80);
        cizim.setFill(Color.web("#66FF33", 0.6));
        for (int i = 0; i <15; i++) {  
        double x = Math.random() * 340;
        double y = Math.random() * 45;
        double size = 1 + Math.random() * 3;  
        cizim.fillOval(x, y, size, size);
        }
    }
    public LogKismi getlog(){
        return log;
    }
    public OyunEkran(EvrenDongusu motor){
        usresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_xx8ofjxx8ofjxx8o.png")); 
        polariskulesiresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_50uxwf50uxwf50ux.png"));
        fotonkulesiresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_va3gzava3gzava3g.png"));
        kozmiktopcukulesiresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_w09il4w09il4w09i.png"));
        havaakimiresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_kgumm6kgumm6kgum.png"));
        quantumresmi=new Image(getClass().getResourceAsStream("/quantum.png"));
        titresimresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_wqxfk7wqxfk7wqxf.png"));
        this.evrenDongusu=motor;
        log=new LogKismi("paralelevrensavunmasi.txt",this);
        anomaliyardimci=motor.getYardimciFonksiyon();
        if(anomaliyardimci!=null){
            anomaliyardimci.setoyunekran(this);
        }
        
        mermiyonet=new MermileriYonet();
        Timeline mermidongusu=new Timeline(new KeyFrame(Duration.millis(33), e ->{
            mermiyonet.guncelle();
            List <Anomali> quantities=motor.getQuantians();
            if(quantities!=null &&!quantities.isEmpty()){
                for(SanalSabit kule:kulemotoru.getKuleler()){
                    Anomali hedefdusman=kule.hedefSecimi(quantities);
                    if(hedefdusman!=null){
                        double anlikzamandilimi=System.currentTimeMillis() / 1000.0;
                        Mermi mermi=kule.parcacikSicramasi(hedefdusman, quantities);
                        if(mermi!=null){
                            mermiyonet.mermiEkle(mermi);
                        }
                    }
                }
            }
        }));
        mermidongusu.setCycleCount(Timeline.INDEFINITE);
        mermidongusu.play();
        kulemotoru=new KuleFonksiyonlari(new ArrayList<>(), motor);
        kulemotoru.setoyunekran(this);
        motor.setoyunekran(this);
        this.setLeft(merkez);
        this.setPadding(new Insets(0));
        yasamOzu=new Label("Yasam Ozu:"+motor.getYasamOzu()+"/"+motor.getYasamOzu());
        yasamOzu.setStyle("-fx-font-weight: bold; -fx-text-fill: #00E5FF; -fx-font-family:'Monaco';");
        
        QE=new Label("QE : "+motor.getQE());
        QE.setStyle("-fx-background-color: rgba(19, 25, 36, 0.6); " +
            "-fx-border-radius: 8px; " +
            "-fx-background-radius: 8px; " +
            "-fx-padding: 5px 10px; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 13px; " +
            "-fx-text-fill: #66FF33;");
        StackPane QEgostergesi=new StackPane();
        QEgostergesi.setPrefSize(120, 60);
        Canvas QEisiltisi=new Canvas(100,60);
        GraphicsContext QEisiltiCizim=QEisiltisi.getGraphicsContext2D();
        QEisiltisiCiz(QEisiltiCizim);
        Canvas Cerceve =new Canvas(100,60);
        GraphicsContext cercevecizim=Cerceve.getGraphicsContext2D();
        cercevecizim.setStroke(Color.web("#66FF33"));
        cercevecizim.setLineWidth(2);
        int kose_uzunluk=20;
        int kenara_uzaklik=5;
        cercevecizim.setLineWidth(3);
        cercevecizim.strokeLine(kenara_uzaklik, kenara_uzaklik, kenara_uzaklik + kose_uzunluk, kenara_uzaklik);
        cercevecizim.strokeLine(kenara_uzaklik, kenara_uzaklik, kenara_uzaklik, kenara_uzaklik + kose_uzunluk);
        cercevecizim.setLineWidth(1);
        cercevecizim.strokeLine(kenara_uzaklik + 3, kenara_uzaklik + 3, kenara_uzaklik + kose_uzunluk - 5, kenara_uzaklik + 3);
        cercevecizim.strokeLine(kenara_uzaklik + 3, kenara_uzaklik + 3, kenara_uzaklik + 3, kenara_uzaklik + kose_uzunluk - 5);
        cercevecizim.setLineWidth(3);
        cercevecizim.strokeLine(100 - kenara_uzaklik - kose_uzunluk, 60 - kenara_uzaklik, 100 - kenara_uzaklik, 60 - kenara_uzaklik);
        cercevecizim.strokeLine(100 - kenara_uzaklik, 60 - kenara_uzaklik - kose_uzunluk, 100 - kenara_uzaklik, 60 - kenara_uzaklik);
        cercevecizim.setLineWidth(1);
        cercevecizim.strokeLine(100 - kenara_uzaklik - kose_uzunluk + 5, 60 - kenara_uzaklik - 3, 100 - kenara_uzaklik - 3, 60 - kenara_uzaklik - 3);
        cercevecizim.strokeLine(100 - kenara_uzaklik - 3, 60 - kenara_uzaklik - kose_uzunluk + 5, 100 - kenara_uzaklik - 3, 60 - kenara_uzaklik - 3);
        
        QEgostergesi.getChildren().addAll(QE,QEisiltisi,Cerceve);
        dalga=new Label("Dalga: "+motor.getDalgaSayisi()+"/2");
        dalga.setStyle("-fx-background-color: rgba(19, 25, 36, 0.1); " +
                       "-fx-border-color: #E800FF; " +
                       "-fx-border-width: 2px; " +
                       "-fx-border-radius: 50%; " +
                "-fx-effect: dropshadow(gaussian, #E800FF, 5, 0.2, 0, 0); " +
                       "-fx-background-radius: 50%; " +
                       "-fx-min-width: 80px; " +
                       "-fx-min-height: 80px; " +
                       "-fx-max-width: 80px; " +
                       "-fx-max-height: 80px; " +
                
                       "-fx-font-weight: bold; " +
                       "-fx-text-fill: #55D5FF; " +
                       "-fx-alignment: center; " +
                       "-fx-font-size: 12px;");
        yasamOzuGosterge=new ProgressBar(1.0);
        yasamOzuGosterge.setPrefWidth(300);
        yasamOzuGosterge.setPrefHeight(25);
        StackPane yasamOzuProgressBar=new StackPane();
        yasamOzuProgressBar.getChildren().add(yasamOzuGosterge);
        Canvas dalgaEfekti=new Canvas(250,35);
        GraphicsContext dalgaCizim=dalgaEfekti.getGraphicsContext2D();
        yasamOzuProgressBar.getChildren().add(dalgaEfekti);
        Canvas isilti=new Canvas(330,60);
        GraphicsContext isilticizim=isilti.getGraphicsContext2D();
        yasamOzuProgressBar.getChildren().add(isilti);
        DalgaCizimi(dalgaCizim,0);
        isiltiCizimi(isilticizim);
        
        
        VBox yasamozugostergekisim=new VBox(5);
        yasamozugostergekisim.getChildren().addAll(yasamOzu,yasamOzuProgressBar);
        yasamozugostergekisim.setAlignment(Pos.CENTER);
        Timeline timeline = new Timeline(
            new KeyFrame(Duration.ZERO, e -> yasamOzuGosterge.setStyle("-fx-accent: #00E0FF;")),
            new KeyFrame(Duration.seconds(0.5), e -> yasamOzuGosterge.setStyle("-fx-accent: #00FFFF;")),
            new KeyFrame(Duration.seconds(1), e -> yasamOzuGosterge.setStyle("-fx-accent: #00E0FF;"))
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
        fotonKulesibuton=new Button("Foton Kulesi:50 QE");
        ImageView fotonkulesiresim = new ImageView(new Image(getClass().getResourceAsStream("/Ekran görüntüsü 2025-11-23 163402.png")));
        fotonkulesiresim.setFitWidth(45);
        fotonkulesiresim.setFitHeight(45);
        fotonKulesibuton.setGraphic(fotonkulesiresim);
        fotonKulesibuton.setStyle("-fx-background-color: rgba(19, 25, 36, 0.1); " +
                                  "-fx-border-color: #00E0FF; " +
                                  "-fx-border-width: 1px; " +
                                  "-fx-border-radius: 10px; " +
                 "-fx-effect: dropshadow(gaussian, #00E0FF, 5, 0.2, 0, 0); " +
                                  "-fx-background-radius: 10px; " +
                                  "-fx-text-fill: #00E0FF; " +
                                  "-fx-font-weight: bold; " +
                                  "-fx-min-width: 70px; " +
                                  "-fx-min-height: 30px; " +
                                  "-fx-font-size: 12px; " +
                                  "-fx-content-display: bottom; " +
                                  "-fx-graphic-text-gap: 10px;");
        fotonKulesibuton.setOnAction(e->{
            secilenKule="foton kulesi";
            logekle("foton kulesi seçildi.");
        });
        
        polarisKulesibuton=new Button("Polaris Kulesi:70 QE");
        ImageView polarisKulesiresim = new ImageView(new Image(getClass().getResourceAsStream("/Ekran görüntüsü 2025-11-23 164602.png")));
        polarisKulesiresim.setFitWidth(45);
        polarisKulesiresim.setFitHeight(45);
        polarisKulesibuton.setGraphic(polarisKulesiresim);
        polarisKulesibuton.setStyle("-fx-background-color: rgba(19, 25, 36, 0.1); " +
                                  "-fx-border-color: #E800FF; " +
                                  "-fx-border-width: 1px; " +
                                  "-fx-border-radius: 10px; " +
                 "-fx-effect: dropshadow(gaussian, #E800FF, 5, 0.2, 0, 0); " +
                                  "-fx-background-radius: 10px; " +
                                  "-fx-text-fill: #E800FF; " +
                                  "-fx-font-weight: bold; " +
                                  "-fx-min-width: 70px; " +
                                  "-fx-min-height: 30px; " +
                                  "-fx-font-size: 12px; " +
                                  "-fx-content-display: bottom; " +
                                  "-fx-graphic-text-gap: 10px;");
        polarisKulesibuton.setOnAction(e->{
            secilenKule="polaris kulesi";
            logekle("polaris kulesi seçildi.");
        });
        
        kozmikTopcuKulesibuton=new Button("Kozmik Topcu Kulesi:75 QE");
        ImageView kozmikTopcuKulesiresim = new ImageView(new Image(getClass().getResourceAsStream("/Ekran görüntüsü 2025-11-23 164707.png")));
        kozmikTopcuKulesiresim.setFitWidth(45);
        kozmikTopcuKulesiresim.setFitHeight(45);
        kozmikTopcuKulesibuton.setGraphic(kozmikTopcuKulesiresim);
        kozmikTopcuKulesibuton.setStyle("-fx-background-color: rgba(19, 25, 36, 0.1); " +
                                  "-fx-border-color: #00FF00; " +
                                  "-fx-border-width: 1px; " +
                                  "-fx-border-radius: 10px; " +
                 "-fx-effect: dropshadow(gaussian, #00FF00, 5, 0.2, 0, 0); " +
                                  "-fx-background-radius: 10px; " +
                                  "-fx-text-fill: #00FF00; " +
                                  "-fx-font-weight: bold; " +
                                  "-fx-min-width: 70px; " +
                                  "-fx-min-height: 30px; " +
                                  "-fx-font-size: 12px; " +
                                  "-fx-content-display: bottom; " +
                                  "-fx-graphic-text-gap: 10px;");
        kozmikTopcuKulesibuton.setOnAction(e->{
            secilenKule="kozmik topcu kulesi";
            logekle("kozmik topçu kulesi seçildi.");
        });
        ustgosterge = new HBox(10);
        ustgosterge.getStyleClass().add("ust_gosterge");
        ustgosterge.getChildren().addAll(yasamozugostergekisim,dalga,fotonKulesibuton,polarisKulesibuton,kozmikTopcuKulesibuton,QEgostergesi);
        this.setTop(ustgosterge);
        logYazilacakAlan=new TextArea();
        logYazilacakAlan.setEditable(false);
        logYazilacakAlan.setWrapText(true);
        logYazilacakAlan.setStyle(
                "-fx-control-inner-background: #1a1a2e; " +
                "-fx-text-fill: #00FF00; " +
                "-fx-font-family: 'Courier New'; " +
                "-fx-font-size: 11px; " +
                "-fx-background-color: #0f0f1e; " +
                "-fx-border-color: #00FF00; " +
                "-fx-border-width: 2px;"
        );
        logYazilacakAlan.setFont(Font.font("Courier New", 11));
        logscrollpane=new ScrollPane(logYazilacakAlan);
        logscrollpane.setFitToWidth(true);
        logscrollpane.setFitToHeight(true);
        logscrollpane.setStyle("-fx-background: #0f0f1e; -fx-background-color: #0f0f1e;");
        VBox sagpanel=new VBox(5);
        sagpanel.getChildren().add(logscrollpane);
        sagpanel.setStyle("-fx-background-color: #0f0f1e;");
        VBox.setVgrow(logscrollpane, Priority.ALWAYS);
        this.setRight(sagpanel);
        sagpanel.setPrefWidth(350); 
        sagpanel.setMinWidth(300);
        sagpanel.setMaxWidth(400);
        log.baslikYazici("Paralel Evren Savunması");
        log.baslikYazici("simülasyon başladı");
        log.baslikYazici("Başlangıçta Yaşam Özü:"+motor.getYasamOzu()+" başlangıçtaki QE:"+motor.getQE());
        log.cizgi();
        kuleNoktalariniolustur(motor.getPatika(),100.0, 130.0, 35.0);
        merkez.setOnMouseClicked(e->{
            if(secilenKule==null){
                return;
            }
            int x=(int)e.getX();
            int y=(int)e.getY();
            KuleNoktasi uygunnokta=enYakinKuleNoktasi(x, y);
            if(uygunnokta!=null){
                logekle("Kullanıcı "+" ("+x+","+y+") konumuna seçili kuleyi ekledi.");
                KoordinatNoktalari nokta = new KoordinatNoktalari((int)uygunnokta.getx(), (int)uygunnokta.gety());
                kulemotoru.KuantumYapilandirma(secilenKule, nokta);
                noktayiDoluYap(uygunnokta.getx(), uygunnokta.gety());
                QEduzenle(motor.getQE());
                secilenKule=null;
            } else{
                logekle("bu kule buraya yerlestirilemez. yesil alanlardan birine tikla");
            }   
        });
        Timeline evrendongusuguncelleme=new Timeline(new KeyFrame(Duration.millis(200), e -> {
               
                dalga.setText("Evren \n Akımı: " + motor.getDalgaSayisi() + "/2");
                
                
                yasamozuprogressbarduzenle(motor.getYasamOzu(), 100.0);
                
                
                QEduzenle(motor.getQE());
                
                cizimYap();
            }));
        evrendongusuguncelleme.setCycleCount(Timeline.INDEFINITE);
        evrendongusuguncelleme.play();
    }
    
    private void YolKenarlariniCiz(Yol yol,double aralik){
        double[] x_koordinat=yol.getYolX();
        double[] y_koordinat=yol.getYolY();
        if(aralik<2){
            return;
        }
        double[] sagx=new double[yol.getYolUzunlugu()];
        double[] solx=new double[yol.getYolUzunlugu()];
        double[] sagy=new double[yol.getYolUzunlugu()];
        double[] soly=new double[yol.getYolUzunlugu()];
        for(int i=0;i<yol.getYolUzunlugu();i++){
            double normalx,normaly;
            if(i==0){
                double mesafex=x_koordinat[1]-x_koordinat[0];
                double mesafey=y_koordinat[i]-y_koordinat[0];
                double uzunluk=Math.sqrt(mesafex*mesafex+mesafey*mesafey);
                normalx=-mesafey/uzunluk;
                normaly=mesafex/uzunluk;
            }
            else if(i==yol.getYolUzunlugu()-1){
                double mesafex = x_koordinat[i] - x_koordinat[i - 1];
            double mesafey = y_koordinat[i] - y_koordinat[i - 1];
            double uzaklik = Math.sqrt(mesafex * mesafex + mesafey * mesafey);
            
            if(uzaklik == 0) continue;
            
            normalx = -mesafey / uzaklik;
            normaly = mesafex / uzaklik;
            }
            else{
                double mesafex1=x_koordinat[i]-x_koordinat[i-1];
                double mesafey1=y_koordinat[i]-y_koordinat[i-1];
                double uzaklik1=Math.sqrt(mesafex1*mesafex1+mesafey1*mesafey1);
                double normalx1=-mesafey1/uzaklik1;
                double normaly1=mesafex1/uzaklik1;
                double mesafex2=x_koordinat[i+1]-x_koordinat[i];
                double mesafey2=y_koordinat[i+1]-y_koordinat[i];
                double uzaklik2=Math.sqrt(mesafex2*mesafex2+mesafey2*mesafey2);
                double normalx2=-mesafey2/uzaklik2;
                double normaly2=mesafex2/uzaklik2;
                normalx=(normalx1+normalx2)/2;
                normaly=(normaly1+normaly2)/2;
                double normaluzunluk=Math.sqrt(normalx*normalx+normaly*normaly);
                normalx/=normaluzunluk;
                normaly/=normaluzunluk;
            }
            solx[i]=x_koordinat[i]+normalx*aralik;
            soly[i]=y_koordinat[i]+normaly*aralik;
            sagx[i]=x_koordinat[i]-normalx*aralik;
            sagy[i]=y_koordinat[i]-normaly*aralik;
        }
        cizim.setStroke(Color.web("rgba(255, 255, 255, 0.8)"));
        cizim.setLineWidth(2.0);
        cizim.setLineJoin(StrokeLineJoin.ROUND);
        cizim.strokePolyline(solx,soly,yol.getYolUzunlugu());
        cizim.strokePolyline(sagx,sagy,yol.getYolUzunlugu());
    }
    private void YolKenarlariniCizBeyaz(Yol yol,double aralik){
        double[] x_koordinat=yol.getYolX();
        double[] y_koordinat=yol.getYolY();
        if(aralik<2){
            return;
        }
        double[] sagx=new double[yol.getYolUzunlugu()];
        double[] solx=new double[yol.getYolUzunlugu()];
        double[] sagy=new double[yol.getYolUzunlugu()];
        double[] soly=new double[yol.getYolUzunlugu()];
        for(int i=0;i<yol.getYolUzunlugu();i++){
            double normalx,normaly;
            if(i==0){
                double mesafex=x_koordinat[1]-x_koordinat[0];
                double mesafey=y_koordinat[i]-y_koordinat[0];
                double uzunluk=Math.sqrt(mesafex*mesafex+mesafey*mesafey);
                normalx=-mesafey/uzunluk;
                normaly=mesafex/uzunluk;
            }
            else if(i==yol.getYolUzunlugu()-1){
                double mesafex = x_koordinat[i] - x_koordinat[i - 1];
            double mesafey = y_koordinat[i] - y_koordinat[i - 1];
            double uzaklik = Math.sqrt(mesafex * mesafex + mesafey * mesafey);
            
            if(uzaklik == 0) continue;
            
            normalx = -mesafey / uzaklik;
            normaly = mesafex / uzaklik;
            }
            else{
                double mesafex1=x_koordinat[i]-x_koordinat[i-1];
                double mesafey1=y_koordinat[i]-y_koordinat[i-1];
                double uzaklik1=Math.sqrt(mesafex1*mesafex1+mesafey1*mesafey1);
                double normalx1=-mesafey1/uzaklik1;
                double normaly1=mesafex1/uzaklik1;
                double mesafex2=x_koordinat[i+1]-x_koordinat[i];
                double mesafey2=y_koordinat[i+1]-y_koordinat[i];
                double uzaklik2=Math.sqrt(mesafex2*mesafex2+mesafey2*mesafey2);
                double normalx2=-mesafey2/uzaklik2;
                double normaly2=mesafex2/uzaklik2;
                normalx=(normalx1+normalx2)/2;
                normaly=(normaly1+normaly2)/2;
                double normaluzunluk=Math.sqrt(normalx*normalx+normaly*normaly);
                normalx/=normaluzunluk;
                normaly/=normaluzunluk;
            }
            solx[i]=x_koordinat[i]+normalx*aralik;
            soly[i]=y_koordinat[i]+normaly*aralik;
            sagx[i]=x_koordinat[i]-normalx*aralik;
            sagy[i]=y_koordinat[i]-normaly*aralik;
        }
        cizim.setStroke(Color.web("rgba(0, 255, 200, 1.0)"));
        cizim.setLineWidth(2.0);
        cizim.setLineJoin(StrokeLineJoin.ROUND);
        cizim.strokePolyline(solx,soly,yol.getYolUzunlugu());
        cizim.strokePolyline(sagx,sagy,yol.getYolUzunlugu());
    }
    
    public void cizimYap(){
        cizim.clearRect(0.0,0.0,merkez.getWidth(),merkez.getHeight());
        cizim.setFill(Color.web("rgba(19, 25, 36,1.0)"));
        cizim.fillRect(0.0,0.0,merkez.getWidth(),merkez.getHeight());
        Yol yol=evrenDongusu.getPatika();
        YolKenarlariniCizBeyaz(yol,30);
        YolKenarlariniCiz(yol,22);
        kuleNoktalariniciz();
        cizim.setStroke(Color.web("rgba(0, 224, 255,0.5)")); 
        cizim.setLineWidth(5.0);
        cizim.setLineJoin(StrokeLineJoin.ROUND);
        cizim.strokePolyline(yol.getYolX(),yol.getYolY(),yol.getYolUzunlugu());
        try {
        Image usResmi = usresmi; 
        int sonindex=yol.getYolUzunlugu()-1;
        double hedefx=yol.getYolX()[sonindex];
        double hedefy=yol.getYolY()[sonindex];
        double usx=hedefx-170;
        double usy=hedefy-300/2.0;
        cizim.drawImage(usResmi,usx , usy, 300, 300); 
    } catch (Exception e) {
        System.out.println("Üs resmi yüklenemedi: " + e.getMessage()); 
        
    }
        for(SanalSabit kule:kulemotoru.getKuleler()){
            double x=kule.getBoyutsalKonum().getX();
            double y=kule.getBoyutsalKonum().getY();
            Image resim;
            if(kule.getSavunmaModeli().equalsIgnoreCase("foton kulesi")){
                resim=fotonkulesiresmi;
            }
            else if(kule.getSavunmaModeli().equalsIgnoreCase("polaris")){
                resim=polariskulesiresmi;
            }
            else{
                resim=kozmiktopcukulesiresmi;
            }
            cizim.drawImage(resim, x-60 , y-60 , 120, 120);
            cizim.setStroke(Color.YELLOW);
            cizim.strokeOval(x - kule.getMenzilYaricapi(),
                     y - kule.getMenzilYaricapi(),
                     kule.getMenzilYaricapi()*2,
                     kule.getMenzilYaricapi()*2);
            
        }
        mermiyonet.ciz(cizim);
        for(Anomali a:evrenDongusu.getQuantians()){
            Image dusmanresmi;
            if(a instanceof Havaakimi){
                dusmanresmi=havaakimiresmi;
            }
            else if(a instanceof Quantum){
                dusmanresmi=quantumresmi;
            }
            else{
                dusmanresmi=titresimresmi;
            }
            double genislik=100;
            double yukseklik=100;
            double x=a.getKonumX()-genislik/2;
            double y= a.getKonumY()-yukseklik/2;
            cizim.drawImage(dusmanresmi,x,y,genislik,yukseklik);
            if(a.yavaslatildiMi()){
                cizim.setFill(Color.web("rgba(0, 150, 255, 0.5)"));
                cizim.fillOval(x, y, genislik, yukseklik);
                cizim.setStroke(Color.web("#00AAFF"));
                cizim.setLineWidth(2);
                cizim.strokeOval(x-3,y-3,genislik+6,yukseklik + 6);
            }
            if(a.hasarGorduMu()){
                cizim.setFill(Color.web("rgba(255, 0, 0, 0.6)"));
                cizim.fillOval(x - 5, y - 5, genislik + 10, yukseklik + 10);
                cizim.setStroke(Color.web("rgba(255, 100, 0, 0.8)"));
                cizim.setLineWidth(3);
                cizim.strokeOval(x - 8, y - 8, genislik + 16, yukseklik + 16);
            }
            double canBariGenislik = 45;
            double canBariYukseklik = 10;
            double canBariX = x + (genislik - canBariGenislik) / 2;
            double canBariY =  y - 8; 
            double canOrani = (double)a.GetKalanEnerji()/ (double)a.GetMaksimumEnerji();
            cizim.setFill(Color.web("rgba(50, 50, 50, 0.8)"));
            cizim.fillRect(canBariX, canBariY, canBariGenislik, canBariYukseklik);
            Color canRengi;
            if(canOrani > 0.6){
                canRengi = Color.web("#00FF00"); 
            } else if(canOrani > 0.3){
                canRengi = Color.web("#FFFF00"); 
            } else {
                canRengi = Color.web("#FF0000"); 
            }
            cizim.setFill(canRengi);
            cizim.fillRect(canBariX, canBariY, canBariGenislik * canOrani, canBariYukseklik);
            cizim.setStroke(Color.web("rgba(255, 255, 255, 0.9)"));
            cizim.setLineWidth(1);
            cizim.strokeRect(canBariX, canBariY, canBariGenislik, canBariYukseklik);
            cizim.setFill(Color.WHITE);
            cizim.setFont(Font.font("Arial", 15));
            String canMetni = a.GetKalanEnerji() + "/" + a.GetMaksimumEnerji();
            cizim.fillText(canMetni, canBariX, canBariY - 10);
        }
    }
    public void QEduzenle(double yeniQE){
        QE.setText("QE: "+yeniQE);
    }
    //dusman usse vurdugunda bunu ekle
    public void yasamozuprogressbarduzenle(double yasamozu,double maxyasamozu){
      double ilerleme=yasamozu/maxyasamozu;
      yasamOzuGosterge.setProgress(ilerleme);
      yasamOzu.setText("Yasam ozu: "+(int)yasamozu+"/"+(int)maxyasamozu);
      
    }
    public void logekle(String s){
        logYazilacakAlan.appendText(s+"\n");
        logscrollpane.setVvalue(1.0);
    }
    
}
