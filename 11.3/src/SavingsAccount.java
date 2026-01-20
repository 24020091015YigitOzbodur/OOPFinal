public class SavingsAccount extends Account{

    public SavingsAccount(int id,double balance){
        super(id,balance);
    }
    @Override
    public void withdraw(double amount){
        if(balance>=amount){
            balance=balance-amount;
        }
    }
    @Override
    public String toString(){
        return "Biriktirme hesabı: Bakiye= "+ balance;
    }



}
