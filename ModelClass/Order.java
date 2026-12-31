package DonHut.ModelClass;

import java.util.ArrayList;

public class Order {
    private String orderType;
    private ArrayList<Donut> donuts;
    private ArrayList<Drink> drinks;

    public Order(String orderType) {
        this.orderType = orderType;
        donuts = new ArrayList<>();
        drinks = new ArrayList<>();
    }

    public String getOrderType() {
        return orderType;
    }

    public void addDonut(Donut donut) {
        donuts.add(donut);
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public double getTotal() {
        double donutTotal = 0;
        double drinkTotal = 0;
        double total = 0;
        for (Donut don : donuts) {
            donutTotal += don.getPrice();
        }
        for (Drink dri : drinks) {
            drinkTotal += dri.getPrice();
        }

        total = donutTotal + drinkTotal;
        return total;
    }

    public ArrayList<Donut> getDonutList() {
        return donuts;
    }

    public ArrayList<Drink> getDrinkList() {
        return drinks;
    }
}
