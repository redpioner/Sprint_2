import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

/Создание Main.java

import static model.constants.Colour.Green;
import static model.constants.Colour.Red;


public class Main {
    public static void main(String[] args) {
    Meat meat = new Meat(5, 100);
    Apple apple = new Apple(10, 50, Red);
    Apple apple1 = new Apple(8, 60, Green);

        Food[] food = {meat, apple, apple1};

        ShoppingCart shoppingCart = new ShoppingCart(food);

        System.out.println(shoppingCart.getTotalPrice());
        System.out.println(shoppingCart.getTotalPriceWithDiscount());
        System.out.println(shoppingCart.calculateTotalPriceVegatarianFood());
    }

}