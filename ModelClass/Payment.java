package DonHut.ModelClass;

public interface Payment {
    public boolean pay(double total);

    public String getMethodName();
}
