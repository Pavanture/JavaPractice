package OOPs;

import java.sql.SQLOutput;
import java.util.Scanner;

// ask for pin
//if pin correct --> menu()
//else --> sout("Invalid")
//Menu()---> account balance , widraw money , deposite money , exit
class ATM{
    float Balence;
    int PIN = 4528;
    public void checkpin(){
        System.out.println("Enter your pin:");
        Scanner sc = new Scanner(System.in);
        int enterpin = sc.nextInt();
        if (enterpin==PIN){
            menu();
        }
        else{

        }
    }
    public void menu(){
        System.out.println("Enter Your Choice:");
        System.out.println("1.Check A/c Balance");
        System.out.println("2.Withdraw Money");
        System.out.println("3.Deposit Money");
        System.out.println(("4.Exit"));

        Scanner sc= new Scanner(System.in);
        int opt = sc.nextInt();

        if(opt==1){
            checkBalance();
        } else if (opt==2) {
            withdrawmoney();
        } else if (opt==3) {
            depositemoney();
        } else if (opt==4) {
            return;
        }else{
            System.out.println("Enter valid choice");
        }
    }
    public void checkBalance(){
        System.out.println("Balance:"+ Balence);
        menu();
    }
    public void withdrawmoney(){
        System.out.println("Enter amount:");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        if(amount>Balence){
            System.out.println("Insufficient Balance");
        }
        else{
            Balence = Balence-amount;
            System.out.println("money widraw successfully");
        }
        menu();
    }
    public void depositemoney(){
        System.out.println("Enter the amount:");
        Scanner sc = new Scanner(System.in);
        float amount = sc.nextFloat();
        Balence = Balence+amount;
        System.out.println("money deposite suceessfully ");
        menu();
    }
}
public class AtmMachine {
    public static void main (String [] args ){
        ATM obj = new ATM();

        obj.checkpin();
    }
}
