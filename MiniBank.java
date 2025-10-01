import java.util.*;

class Account {
    int accNo; String name, pin; double balance;
    Account(int accNo, String name, String pin, double bal){
        this.accNo=accNo; this.name=name; this.pin=pin; this.balance=bal;
    }
}
public class MiniBank {
    static HashMap<Integer,Account> bank=new HashMap<>();
    static int accNo=1001; static Scanner sc=new Scanner(System.in);

    public static void main(String[] args){
        while(true){
            System.out.println("\n1.Create  2.Login  3.Exit");
            int c=sc.nextInt();
            if(c==1) create(); 
            else if(c==2) login(); 
            else break;
        }
    }

    static void create(){
        System.out.print("Name: "); sc.nextLine(); String n=sc.nextLine();
        System.out.print("PIN: "); String p=sc.next();
        System.out.print("Deposit: "); double b=sc.nextDouble();
        bank.put(accNo,new Account(accNo,n,p,b));
        System.out.println("A/C Created: "+accNo++); 
    }

    static void login(){
        System.out.print("AccNo: "); int no=sc.nextInt();
        System.out.print("PIN: "); String p=sc.next();
        if(bank.containsKey(no) && bank.get(no).pin.equals(p)) menu(bank.get(no));
        else System.out.println("Invalid!");
    }

    static void menu(Account a){
        while(true){
            System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.Transfer 5.Logout");
            int c=sc.nextInt();
            if(c==1){ System.out.print("Amt: "); a.balance+=sc.nextDouble(); }
            else if(c==2){ System.out.print("Amt: "); double w=sc.nextDouble();
                if(w<=a.balance) a.balance-=w; else System.out.println("No Balance!"); }
            else if(c==3) System.out.println("Balance: "+a.balance);
            else if(c==4){ 
                System.out.print("To Acc: "); int r=sc.nextInt();
                System.out.print("Amt: "); double amt=sc.nextDouble();
                if(bank.containsKey(r) && amt<=a.balance){
                    a.balance-=amt; bank.get(r).balance+=amt;
                    System.out.println("Transferred!");
                } else System.out.println("Failed!");
            } else break;
        }
    }
}