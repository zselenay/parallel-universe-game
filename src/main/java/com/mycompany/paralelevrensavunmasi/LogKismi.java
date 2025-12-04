package com.mycompany.paralelevrensavunmasi;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class LogKismi {
    private BufferedWriter yazici;
    private DateTimeFormatter timeformatter;
    private String dosya;
    private OyunEkran oyunekran;
    public LogKismi(String dosya_adi,OyunEkran ekran){
        this.dosya=dosya_adi;
        this.oyunekran=ekran;
        this.timeformatter=DateTimeFormatter.ofPattern("HH:mm:ss");
        try{
            yazici=new BufferedWriter(new FileWriter(dosya,false));
        }catch(IOException e){
            System.err.println("log dosyasi olusturulamadi."+e.getMessage());
        }
    }
    public synchronized void logging(String metin){
        try{
            String zaman=LocalDateTime.now().format(timeformatter);
            yazici.write("["+zaman+"]"+metin);
            yazici.newLine();
            yazici.flush();
            if(oyunekran!=null){
                oyunekran.logekle("["+zaman+"]"+metin);
            }
       }catch(IOException e){
           System.err.println("Log yazılamadı: " + e.getMessage());
       }
    }
    public synchronized void baslikYazici(String metin){
        try{
            yazici.write(metin);
            yazici.newLine();
            yazici.flush();
            if(oyunekran!=null){
                oyunekran.logekle(metin);
            }
        }catch(IOException e){
            System.err.println("log dosyasi olusturulamadi."+e.getMessage());
        }
    }
    public synchronized void cizgi(){
        try{
            yazici.write("================================================");
            yazici.newLine();
            yazici.flush();
            if(oyunekran!=null){
                oyunekran.logekle("================================================");
            }
        }catch(IOException e){
            System.err.println("log dosyasi olusturulamadi."+e.getMessage());
        }
    }
    public void kapat(){
        try{
            if(yazici!=null){
                yazici.close();
            }
        }catch (IOException e) {
            System.err.println("Log dosyası kapatılamadı: " + e.getMessage());
        }
    }
    
}