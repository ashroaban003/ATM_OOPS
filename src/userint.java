public class userint extends database {
    //shows bank balance
    public void display_balance(int i){
        System.out.println("your bank balance->"+money[i]);
    }
    void depositamount(int a,int i){
        money[i]=money[i]+a;
    }
    //to deposit amount to bank account

   //to withdrw amount from bank account
    void withdraw(int a,int i){
        if(money[i]-a>0)
            money[i]= money[i]-a;
        else
            System.out.println("amount exceeds bank balance");
    }
}
