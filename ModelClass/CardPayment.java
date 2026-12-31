package DonHut.ModelClass;

public class CardPayment implements Payment {
    public boolean pay(double total) {
        return true;
    }

    public String getMethodName() {
        return "Card";
    }
}