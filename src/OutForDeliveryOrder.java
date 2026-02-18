public class OutForDeliveryOrder extends OrderRequest{

    public OutForDeliveryOrder(String customerName, String orderId,
                               String product, int quantity) {
        super(customerName, orderId, product, quantity);
    }

    @Override
    public String getStatus() {
        return "Out for Delivery";
    }
    @Override
    public boolean isCancelPossible() {
        return false;
    }
}
