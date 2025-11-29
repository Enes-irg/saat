//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    zaman Zaman=new zaman(25,62,70);
    System.out.println(Zaman.saat+" "+Zaman.dakika+" "+Zaman.saniye);
       /* int satirsayisi=7;
        for(int i=satirsayisi;i>=1;i--){
            for(int j=1; j<=i;j++){
                System.out.print("*");

            }
          System.out.println();

        }*/
        kişiler[] kişiler = new kişiler[3];
        kişiler[0]=new kişiler("enes",21);
        kişiler[1]=new kişiler("ahmet",20);
        kişiler[2]=new kişiler("can",18);


        for(int i=0;i<= kişiler.length;i++){
            kişiler[i].bilgiyaz();

        }







    }

}