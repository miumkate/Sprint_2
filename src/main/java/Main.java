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
        String message = String.format("Общая сумма товаров: %s %s, %s %s, %s", "\nбез скидки: ", shoppingCart.getFullPrice(), "\nсо скидкой: ", shoppingCart.getDiscountPrice(), "\nвегетарианских продуктов без скидки: " + shoppingCart.getFullPriceVegetarian());
        System.out.println(message);
    }
}
