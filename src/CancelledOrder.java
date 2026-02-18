public class CancelledOrder extends OrderRequest {

    public CancelledOrder(String customerName, String orderId, String product, int quantity) {
        super(customerName, orderId, product, quantity);
    }

    @Override
    public String getStatus() {
        return "Cancelled";
    }
    @Override
    public boolean isCancelPossible() {
        return false;
    }
}
