package model.constants;

import model.Discountable;

public class Discount implements Discountable {

    private static final double DISCOUNT = 60;


    @Override
    public  double getDiscount() {
        return DISCOUNT;
    }
}
