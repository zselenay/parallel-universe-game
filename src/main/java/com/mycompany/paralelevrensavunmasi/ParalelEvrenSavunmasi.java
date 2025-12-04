package com.mycompany.paralelevrensavunmasi;
import Kuleler.SanalSabit;
import Dusmanlar.Anomali;
import YardimciFonksiyonlar.KoordinatNoktalari;
import java.util.*;
import java.time.Instant;
import Dusmanlar.Yol;
import Dusmanlar.AnomaliYardimciFonksiyonlar;
import Kuleler.KuleFonksiyonlari;
import Dusmanlar.DusmanSayisi;
import java.util.*;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import Oyun.EvrenDongusu;
import javafx.animation.AnimationTimer;
import javafx.application.Platform;

public class ParalelEvrenSavunmasi extends Application {
    private Stage stage;
    private Scene AnaBaglanti;
    private Scene oyun;
    public static void main(String[] args){
      launch(args);
        
   }
    @Override
    public void start(Stage primaryStage){
        this.stage=primaryStage;
        AnaBaglantiNoktasi anabaglantinoktasi=new AnaBaglantiNoktasi();
        AnaBaglanti=new Scene(anabaglantinoktasi,1200,800);
        anabaglantinoktasi.getKuantumYuklemesi().setOnAction(e->{
            oyunBaslat();
        });
        anabaglantinoktasi.getGercekligeDonus().setOnAction(e->{
            Platform.exit();
            System.exit(0);
        });
        stage.setTitle("Paralel Evren Savunmasi");
        stage.setScene(AnaBaglanti);
        stage.show();
    }
    private void oyunBaslat(){
        EvrenDongusu evrendongusu=new EvrenDongusu();
        OyunEkran oyunekran=new OyunEkran(evrendongusu);
        evrendongusu.setoyunekran(oyunekran);
        evrendongusu.AnomaliEkle();
        
        oyunekran.cizimYap();
        oyun=new Scene(oyunekran,1200,800);
        oyun.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setScene(oyun);
         AnimationTimer oyundongu =new AnimationTimer() {
            private long sonZaman=0;
            private final long guncelleme_zaman = 16_666_667;
            @Override
            public void handle(long simdi) {
                if(simdi-sonZaman>=guncelleme_zaman){
                    evrendongusu.guncelle();
                    oyunekran.cizimYap();
                    sonZaman=simdi;
                    if(!evrendongusu.oyunDevamMi()){
                        this.stop();
                        System.out.println("oyun sona erdi");
                    }
                }
                
            }
        };
        oyundongu.start();
    }
    
}
    

