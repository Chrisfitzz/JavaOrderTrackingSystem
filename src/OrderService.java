import java.util.ArrayList;
import java.util.List;

    public class OrderService {

        public static void cancelOrderById(List<OrderRequest> orders, String orderId) {
            for (int i = 0; i < orders.size(); i++) {
                if (orders.get(i).getOrderId().equals(orderId)) {
                    orders.set(i, orders.get(i).cancel());
                    return;
                }
            }
            System.out.println("Order ID " + orderId + " not found.");
        }

        public static List<OrderRequest> getCancelableOrders(List<OrderRequest> orders) {
            List<OrderRequest> cancelable = new ArrayList<>();
            for (OrderRequest order : orders) {
                if (order.isCancelPossible()) {
                    cancelable.add(order);
                }
            }
            return cancelable;
        }
    }


