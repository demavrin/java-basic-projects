package ınheritanceexample;

/**
 *
 * @author github: demavrın
 */
public class InheritanceExample {

    public static void main(String[] args) {
       Kopek kopek = new Kopek();
               kopek.egitimVer();
               kopek.temizle();
       Koyun koyun = new Koyun();
       koyun.asiYap();
       koyun.kırp();
       koyun.asiYap();
       koyun.yemekVer("ot");
       At at = new At();
       at.egitimVer();
       at.yemekVer("yulaf");
    }
    
}
