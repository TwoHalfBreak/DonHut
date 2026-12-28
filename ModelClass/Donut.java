package DonHut.ModelClass;

public class Donut {
    private String name;
    private double price;

    public Donut(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
