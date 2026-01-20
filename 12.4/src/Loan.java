public class Loan {

    private double annualInterestRate;
    private int numberOfYears;
    private double loanAmount;
    private java.util.Date loanDate;

    public Loan() {
        this(2.5, 1, 1000);
    }

      public Loan(double annualInterestRate, int numberOfYears, double loanAmount) {


        if(annualInterestRate<=0){
            throw new IllegalArgumentException(
                    "yıllık faiz oranı 0'dan büyük olmalı");
        }
        if(numberOfYears<=0){
            throw new IllegalArgumentException(
                    "yıl sayısı 0'dan büyük olmalı");
        }
        if(loanAmount<=0){
            throw new IllegalArgumentException(
                    "borç 0'dan büyük olmalı");
        }


          this.annualInterestRate = annualInterestRate;
          this.numberOfYears = numberOfYears;
          this.loanAmount = loanAmount;
          loanDate = new java.util.Date();
    }

         public double getAnnualInterestRate() {
        return annualInterestRate;
    }
         public void setAnnualInterestRate(double annualInterestRate) {
       this.annualInterestRate = annualInterestRate;
        }

        public int getNumberOfYears() {
        return numberOfYears;
    }

    public void setNumberOfYears(int numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public double getMonthlyPayment() {
        double monthlyInterestRate = annualInterestRate / 1200;
        double monthlyPayment = loanAmount * monthlyInterestRate / (1 - (1 / Math.pow(1 + monthlyInterestRate, numberOfYears * 12)));
        return monthlyPayment;
    }

    public double getTotalPayment() {
        double totalPayment = getMonthlyPayment() * numberOfYears * 12;
        return totalPayment;
    }

    public java.util.Date getLoanDate() {
        return loanDate;
    }
 }