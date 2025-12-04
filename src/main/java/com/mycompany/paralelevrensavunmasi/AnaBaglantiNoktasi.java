package com.mycompany.paralelevrensavunmasi;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.geometry.Insets;
import javafx.scene.effect.DropShadow;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
public class AnaBaglantiNoktasi extends StackPane {
    private Button KuantumYuklemesi;
    private Button GerceklikCozunurlugu;
    private Button GercekligeDonus;
    public AnaBaglantiNoktasi(){
        Image arkaplanresmi=new Image(getClass().getResourceAsStream("/Gemini_Generated_Image_agwkq8agwkq8agwk.png"));
        ImageView arkaplanview=new ImageView(arkaplanresmi);
        arkaplanview.setFitWidth(1200);
        arkaplanview.setFitHeight(800);
        this.getChildren().add(arkaplanview);
        Canvas Arkaplan=new Canvas(1200,800);
        GraphicsContext arkaplangrafik=Arkaplan.getGraphicsContext2D();
        VBox menu=new VBox(30);
        menu.setAlignment(Pos.CENTER);
        Label baslik=new Label("BOYUTLAR ARASI");
        Label baslik2=new Label(" SAVAS");
        baslik.setStyle(
            "-fx-font-size: 52px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: #3DC6E5; " +
            "-fx-font-family: 'Monaco';"+
            "-fx-effect: dropshadow(" +
            "three-pass-box, " +      
            "black, " +              
            "10, " +                   
            "0.0, " +                 
            "0, " +                   
            "0" +                     
        ");"
        );
        baslik2.setStyle(
            "-fx-font-size: 52px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: #F5C5D7; " +
            "-fx-font-family: 'Monaco';"+
            "-fx-effect: dropshadow(" +
            "three-pass-box, " +      
            "black, " +              
            "10, " +                   
            "0.0, " +                 
            "0, " +                   
            "0" +                     
        ");"        
        );
        HBox basliklar=new HBox(5);
        basliklar.setAlignment(Pos.CENTER);
        basliklar.getChildren().addAll(baslik,baslik2);
        KuantumYuklemesi=ButonOlustur("KUANTUM YUKLE","#00FFFF");
        
        GercekligeDonus=ButonOlustur("GERCEKLIGE DONUS","#00FFFF");
        VBox butonlar=new VBox(10);
        butonlar.setAlignment(Pos.CENTER);
        butonlar.getChildren().addAll(KuantumYuklemesi,GercekligeDonus);
        menu.getChildren().addAll(basliklar,butonlar);
        this.getChildren().addAll(Arkaplan,menu);
    }
    private Button ButonOlustur(String s,String hex){
        Button buton=new Button(s);
        buton.setPrefWidth(350);
        buton.setPrefHeight(70);
        buton.setStyle(
            "-fx-background-color: rgba(19, 25, 36, 0.8); " +
            "-fx-border-color: " + hex + "; " +
            "-fx-border-width: 3px; " +
            "-fx-border-radius: 15px; " +
            "-fx-background-radius: 15px; " +
            "-fx-text-fill: " + hex + "; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 20px; " +
            "-fx-font-family: 'Monaco'; " +
            "-fx-cursor: hand;"
        );
        return buton;
    }
    public Button getGercekligeDonus(){
        return GercekligeDonus;
    }
    public Button getGerceklikCozunurlugu(){
        return GerceklikCozunurlugu;
    }
    public Button getKuantumYuklemesi(){
        return KuantumYuklemesi;
    }
}
