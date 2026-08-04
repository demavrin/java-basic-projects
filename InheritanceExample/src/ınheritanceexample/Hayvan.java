package ınheritanceexample;

/**
 *
 * @author demavrın
 */
public class Hayvan {
     public int id;
     public String isim;
     public int yas;
     
     public void suVer(){
         System.out.println("su veridli");
}
     public void asiYap(){
         System.out.println("Aşi yapıldı.");
     }
     public void temizle(){
         System.out.println("hayvan temizlendi");
     }
     public void yemekVer(String yemek){
         System.out.println("Yemek verildi"+yemek);
     }
}
