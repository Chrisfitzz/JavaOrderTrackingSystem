import java.util.ArrayList;
import java.util.List;

public class OrderTracker  {

    private static void header(String title) {
        System.out.println(title);
        System.out.println("-=-=-=-=-=-=-=-");
    }
    public static void printOrderList(List<OrderRequest> orders) {
        header("Order List: ");
        for (OrderRequest order : orders) {
            System.out.println("Order ID: " + order.getOrderId() +
                    " (" + order.getStatus() + ")");
        }
        System.out.println();
    }
    public static void printOrderDashboard(List<OrderRequest> orders) {
        header("Order Dashboard: ");
        for (OrderRequest order : orders) {
            order.printDetails();
        }
    }
    public static void printCancelableOrders(List<OrderRequest> orders) {
        header("Cancelable Orders:");
        if (orders.isEmpty()) {
            System.out.println("None\n");
            return;
        }
        for (OrderRequest order : orders) {
            System.out.println("Order ID: " + order.getOrderId() + " (" + order.getStatus() + ")");
        }
        System.out.println();
    }
    public static void printFullDashboard(List<OrderRequest> orders) {
        printOrderList(orders);
        printOrderDashboard(orders);
        printCancelableOrders(OrderService.getCancelableOrders(orders));
    }
    public static void main (String[]args){
        List<OrderRequest> orders = new ArrayList<>(List.of(
                new ProcessingOrder("Bob", "001", "Notebook", 5),
                new ShippedOrder("Mary", "002", "Pen", 2),
                new OutForDeliveryOrder("Eric", "003", "Lunchbox", 1),
                new DeliveredOrder("Dong", "004", "BackPack", 1)
        ));
        printFullDashboard(orders);
        OrderService.cancelOrderById(orders, "001");
        printFullDashboard(orders);
    }
}
/* Java OOP project focused on polymorphism, state-based order management,
   and clean architectural structure. */
