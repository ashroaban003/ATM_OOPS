public class profile implements account_info {
    public String[] Name={ "Ashish","mana","gautam","santosh","kalyan","vmis","dihfi","danuss","rutwik","nithin","sanmukh","gokul"};
    //  date of birth in form DDMMYYYY,example 14.05.2003 -> 14052003
    public int[] Dateofbirth={ 14052003,30112003 ,25052003,21052003,12072004,21072004,24072004,13072004,14072004,23072004,30072004,27072004};

    //to reset name of a person if there,s a mistake in name
    @Override
    public void setname(String name,int i) {
        Name[i]=name;
        System.out.println("name has been reseted");
    }

    //to reset dateofbirth of a person if there,s a mistake in dateofbirth
   @Override
    public void setdate(int date,int i){
        Dateofbirth[i]=date;
        System.out.println("date of birth  has been reseted");
    }
}
