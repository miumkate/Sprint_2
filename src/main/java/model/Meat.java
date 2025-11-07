package model;

public class Meat extends Food{
    public Meat(int amount, double price){
        super(amount, price, false);
    }

    public double getCostWithDiscount(){
        return amount*price*((100-getDiscount())/100);
    }
}
