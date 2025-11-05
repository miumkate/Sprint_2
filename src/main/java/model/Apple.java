package model;

import model.constants.*;

public class Apple extends Food{

    public Apple(int amount, double price, String colour){
        super(amount, price, true, colour);
    }

    @Override
    public double getCostWithDiscount() {
        Discount discount = new Discount();
        double disc = discount.getDiscount();
        disc = (100-disc)/100;
        if (colour.equals(Colour.REDCOLOUR)){
            return amount*price*disc;
        } else {
            return amount*price;
        }
    }
}
