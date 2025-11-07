package model;

public abstract class Food  implements Discountable{

    protected int amount;
    protected double price;
    protected boolean isVegetarian;
    protected String colour;

    protected Food(int amount, double price, boolean isVegetarian){
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
    }

    protected Food(int amount, double price, boolean isVegetarian, String colour){
        this.amount = amount;
        this.price = price;
        this.isVegetarian = isVegetarian;
        this.colour = colour;
    }

    public double getCostWithoutDiscount(){
        return amount*price;
    }

    public abstract double getCostWithDiscount();

    public double getCostForVegetarian(){
        if (isVegetarian){
            return amount*price;
        } else{
            return 0;
        }
    }
}
