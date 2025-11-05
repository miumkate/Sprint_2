package service;

import model.Food;

public class ShoppingCart {
    private final Food[] arrayFood;

    public ShoppingCart(Food[] arrayFood){
        this.arrayFood = arrayFood;
    }

    // получить общую сумму товаров в корзине без скидки,
   public double getFullPrice(){
       double sum = 0;
       for (Food food : arrayFood) {
           sum = sum + food.getCostWithoutDiscount();
       }
       return sum;
   }

    // получить общую сумму товаров в корзине со скидкой,
    public double getDiscountPrice(){
        double sum = 0;
        for (Food food : arrayFood) {
            sum = sum + food.getCostWithDiscount();
        }
        return sum;
    }

    // получить общую сумму всех вегетарианских продуктов в корзине без скидки.
    public double getFullPriceVegetarian(){
        double sum = 0;
        for (Food food : arrayFood) {
            sum = sum + food.getCostForVegetarian();
        }
        return sum;
    }



}
