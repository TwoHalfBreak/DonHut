package DonHut.ModelClass;

public class Donut extends MenuItem {

    public Donut(String name, double price) {
        super(name, price);
    }

    @Override
    public String category() {
        return "Donut";
    }
}
