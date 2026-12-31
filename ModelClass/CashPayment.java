package DonHut.ModelClass;

public class CashPayment implements Payment {
    private double amount;
    private double balance;

    public CashPayment(double amount) {
        this.amount = amount;
    }

    public boolean pay(double total) {
        if (amount < total) {
            return false;
        } else {
            balance = amount - total;
            return true;
        }
    }

    public String getMethodName() {
        return "Cash";
    }

    public double getBalance() {
        return balance;
    }
}