public class ShippedOrder extends OrderRequest{

    public ShippedOrder(String customerName, String orderId,
                        String product, int quantity) {
        super(customerName, orderId, product, quantity);
        // Call the parent class constructor
    }

    @Override
    public String getStatus() {
        return "Shipped";
    }
    @Override
    public boolean isCancelPossible() {
        // Cancellation is NOT possible if the order has been shipped
        return false;
    }
}
