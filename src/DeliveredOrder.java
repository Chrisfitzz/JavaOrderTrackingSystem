public class DeliveredOrder extends OrderRequest{

    public DeliveredOrder(String customerName, String orderId,
                          String product, int quantity) {
        super(customerName, orderId, product, quantity);
    }
    @Override
    public String getStatus() {
        return "Delivered";
    }
    @Override
    public boolean isCancelPossible() {
        return false;
    }
}
