package model;

import model.constants.*;

public class Apple extends Food{

    public Apple(int amount, double price, String colour){
        super(amount, price, true, colour);
    }

    @Override
    public double getDiscount() {
        Discount discount = new Discount();
        return (100-discount.getDiscount())/100;
    }

    @Override
    public double getCostWithDiscount() {
        double disc = getDiscount();
        if (colour.equals(Colour.REDCOLOUR)){
            return amount*price*disc;
        } else {
            return amount*price;
        }
    }
}
