import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
       Scanner s=new Scanner(System.in);
       int n=4,r=-1,num,amnt;
       int i=1;
       database d=new userint();
       userint u=new userint();
       profile pr=new profile();
       while(n>0){
           //for account number verification
           if(i==1){
              System.out.println("welcome , please enter your 5digit Account number");
               num=s.nextInt();
               r=d.returnpin(num);
              if(r==-1) {
                  System.out.println("please enter valid account no");
                  --n;
              }
              else
                  i++;
           }
           //for account pin verification
            if(i==2){
               System.out.println("please enter your Account pin");
                num=s.nextInt();
               if(num==d.password[r])
                   i=3;
               else{
                   //if given pin is wrong it helps to change
                   --n;
                   System.out.println("please enter no->0 for changing pin or no-> 1 for retrying");
                   num=s.nextInt();
                   //its verification process for cchanging pin with help of date of birth of a person
                   if(num==0){
                       System.out.println("please enter your date of birth in form DDMMYYYY");
                       System.out.println("example 14.05.2003 -> 14052003 ");
                       num=s.nextInt();
                       if(num==pr.Dateofbirth[r]){
                           System.out.println("enter your new pin");
                           num=s.nextInt();
                           d.changepin(num,r);
                       }
                       else{
                           System.out.println("you dont have valid information to reset pin");
                           i=1;}
                   }
                   else
                       i=1;

               }
           }
           if(n==0){
               System.out.println("sorry,you cant retry anymore");
           }
           if(n==1)
               System.out.println("its last change to retry");

           //now you can get required service

            if(i==3){
                System.out.println("welcome "+pr.Name[r]);
               menu();
               int k=s.nextInt();
               if(k==0)
                   break;
               else if(k==1){
                   u.display_balance(r);
               } else if(k==2) {
                   amnt=s.nextInt();
                   u.withdraw(amnt,r);
               } else if(k==3) {
                   amnt=s.nextInt();
                   u.depositamount(amnt,r);
               } else if (k==4) {
                   i=4;
               }
               else if(k==9)
                   i=1;
               else
                   System.out.println("please enter valid number");
           }
            //for profile setting
            if(i==4){
                profilee();
                int k=s.nextInt();
                if(k==0)
                    break;
                else if(k==1){
                    System.out.println("enter your new name");
                    String c=s.next();
                    pr.setname(c,r);
                } else if(k==2) {
                    System.out.println("please enter your date of birth in form DDMMYYYY");
                    System.out.println("example 14.05.2003 -> 14052003 ");
                    num=s.nextInt();
                    pr.setdate(num,r);
                } else if(k==3) {
                    System.out.println("enter your new pin");
                    num=s.nextInt();
                    d.changepin(num,r);
                } else if (k==4) {
                    i=3;
                }
                else if(k==9)
                    i=1;
                else
                    System.out.println("please enter valid number");
            }


       }

    }

    //it shows mainscreen menu for customers
    public static void menu(){
        System.out.println("Menu: please select given number for the service required");
        System.out.println("1)->view balance");
        System.out.println("2)->withdraw amount");
        System.out.println("3)-> Deposit amount");
        System.out.println("4)-> change profile ");
        System.out.println("0)-> to exit");
        System.out.println("9)-> to logout account ");
    }


    //it shows mainscreen  menu for changing profile setting
    public static void profilee(){
        System.out.println("Menu: please select given number for the service required");
        System.out.println("1)->change account name");
        System.out.println("2)->change date of birth");
        System.out.println("3)-> change account pin");
        System.out.println("4)-> for transaction of money ");//->4)will get u back to menu()
        System.out.println("0)-> to exit");
        System.out.println("9)-> to logout account ");
    }
}