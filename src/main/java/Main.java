import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

public class Main {

    public static void main(String[] args){

        Food meat = new Meat(5, 100);
        Food appleRed = new Apple(10, 50, "red");
        Food appleGreen = new Apple(8, 60, "green");

        ShoppingCart shoppingCart = new ShoppingCart(new Food[]{meat, appleGreen, appleRed});

        System.out.println("Общая сумма товаров без скидки: " + shoppingCart.getFullPrice());
        System.out.println("Общая сумма товаров со скидкой: " + shoppingCart.getDiscountPrice());
        System.out.println("Сумма всех вегетарианских продуктов без скидки: " + shoppingCart.getFullPriceVegetarian());
    }
}
