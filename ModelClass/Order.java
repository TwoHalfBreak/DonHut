package DonHut.ModelClass;

import java.util.ArrayList;

public class Order {
    private String orderType;
    private ArrayList<Donut> donuts;
    private ArrayList<Tea> drink;

    public Order(String orderType) {
        this.orderType = orderType;
        donuts = new ArrayList<>();
        drink = new ArrayList<>();
    }

    public String getOrderType() {
        return orderType;
    }

    public void addDonut(Donut donut) {
        donuts.add(donut);
    }

    public void addDrink(Tea tea) {
        drink.add(tea);
    }

    public double getTotal() {
        double donutTotal = 0;
        double drinkTotal = 0;
        double total = 0;
        for (Donut don : donuts) {
            donutTotal += don.getPrice();
        }
        for (Tea dri : drink) {
            drinkTotal += dri.getPrice();
        }

        total = donutTotal + drinkTotal;
        return total;
    }
}
