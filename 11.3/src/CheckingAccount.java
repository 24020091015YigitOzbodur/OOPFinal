public class CheckingAccount extends Account {


    double overdraftLimit;

    public CheckingAccount(int id,double balance,double overdraftLimit){
        super(id,balance);
        this.overdraftLimit=overdraftLimit;
    }
    @Override
    public void withdraw(double amount) {
        if (balance - amount >= -overdraftLimit) {
            balance = balance - amount;
        }
    }
    @Override
    public String toString(){
        return "Hesap Kontrolü: Bakiye= "+balance;
    }






}
