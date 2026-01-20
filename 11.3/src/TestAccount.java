public class TestAccount {
    public void main(){


        Account account=new Account(1,1000);

        SavingsAccount savings =new SavingsAccount(2,1000);

        CheckingAccount checking=new CheckingAccount(3,1000,500);

        account.withdraw(1200);
        savings .withdraw(1200);
        checking.withdraw(1200);

        System.out.println(account.toString());
        System.out.println(savings.toString());
        System.out.println(checking.toString());








    }
}
