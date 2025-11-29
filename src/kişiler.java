public class kişiler {
    String isim;
    int yas;
    kişiler(String isim, int yas) {
        this.isim=isim;
        this.yas=yas;
    }
    public void bilgiyaz() {
        System.out.println("Bilgilerinizi: "+isim+" "+yas);
    }

}
