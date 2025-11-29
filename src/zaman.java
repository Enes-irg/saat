public class zaman {
    int saat; int dakika;  int saniye;
    zaman( int st,  int dk,  int sn) {
        this.saat=st;
        this.dakika=dk;
        this.saniye=sn;
        if(sn>=60 ){
            dakika +=saniye/60;
            saniye %=60;
        }
        if(dk>=60){
            saat +=dakika/60;
            dakika %=60;
        }
        if(st>=24){
            saat %=24;
    }

}
}
