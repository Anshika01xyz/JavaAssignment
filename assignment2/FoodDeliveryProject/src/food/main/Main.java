package food.main;

import food.model.FoodOrder;
import food.model.RegularOrder;
import food.model.PremiumOrder;
import food.service.OrderService;
import food.utility.OrderUtility;

public class Main {

    public static void main(String[] args) {

        FoodOrder[] orders = new FoodOrder[6];

        orders[0] = new RegularOrder(101, "Ansh", 500);
        orders[1] = new PremiumOrder(102, "Rahul", 800);
        orders[2] = new RegularOrder(103, "Priya", 450);
        orders[3] = new PremiumOrder(104, "Aman", 1000);
        orders[4] = new RegularOrder(105, "Riya", 700);
        orders[5] = new PremiumOrder(106, "Karan", 1200);

        System.out.println("===== FOOD DELIVERY SYSTEM =====");

        OrderService service = new OrderService();
        service.displayAllOrders(orders);

        FoodOrder.displayTotalOrders();
    }
}