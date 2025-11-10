import java.util.Date;
import java.util.List;
abstract class database {
    //database contains  informaton of person including account,password and amount
    protected int no;
    protected int pin;
    public int Account[] = { 54321 ,12345,12490,32320,23455,61298 ,98984 ,97703 ,16715 ,62974 ,35647, 35251};
    public int password[] = { 12345,15421,15677, 23444,49303,33094 ,63938 ,59327 ,32001, 93193 ,59904 ,15423 };
    public int money[]={ 25000 , 250000,35000,3014,69900,11231 ,48499, 76202 ,87656, 39290 ,99504 ,14845};
    public void setno(int no){
       this.no=no;
   }
   int r=-1;
   public int returnpin(int no){
        for(int i=0;i<12;i++){
            if(no==Account[i]){
                r=i;
                break;
            }
        }
        return r;
   }
   public void changepin(int n,int i){
       password[i]=n;
   }
}

