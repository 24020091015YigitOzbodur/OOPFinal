public class Account {

    int  id;
    double balance;
    double annualInterestRate;
    protected MyDate dateCreated;

    public Account(){
        this.id=0;
        this.balance=0;
        this.annualInterestRate=0;
        this.dateCreated=new MyDate();
    }
    public Account(int id, double balance){
        this.id=id;
        this.balance=balance;
        this.annualInterestRate=0;
        this.dateCreated=new MyDate();
    }
    public int getId(){
        return id;
    }
    public double getBalance(){
        return balance;
    }
    public double getAnnualInterestRate(){
        return annualInterestRate;
    }
    public void setAnnualInterestRate(double annualInterestRate){
        this.annualInterestRate=annualInterestRate;
    }
    public MyDate getDateCreated(){
        return dateCreated;
    }
    public void deposit(double amount){
        balance=balance+amount;
    }
    public void withdraw(double amount){
        balance=balance-amount;
    }
    @Override
    public String toString(){
        return "Hesap: Bakiye = "+ balance;
    }








}


