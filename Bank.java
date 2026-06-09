class Bankaccount{
    private int Balance;
    void Deposite(int amount){
        Balance=Balance+amount;
    }
    public void Withdraw(int amount){
        Balance=Balance-amount;
        if(amount<0){
            System.out.println("invalid amount");
        }
        else if(amount>Balance){
            System.out.println("insufficent amount");
        }
        else{
            System.out.println(Balance);
        }
    }
    int TotalBalance(){
        return Balance;
        
    }
}
public class Bank {
    public static void main(String []args){
        Bankaccount b1=new Bankaccount();
        b1.Deposite(4000);
        System.out.println(b1.TotalBalance());
        b1.Withdraw(1000);
    }
}
