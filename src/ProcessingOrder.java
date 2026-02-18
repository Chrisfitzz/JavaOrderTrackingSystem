public class ProcessingOrder extends OrderRequest{

    public ProcessingOrder(String customerName, String orderId,
                           String product, int quantity) {
        super(customerName, orderId, product, quantity);
        // Call the parent class constructor to initialize common fields
    }
    @Override
    public String getStatus() {
        return "Processing";
    }
    @Override
    public boolean isCancelPossible() {
        // Cancellation is possible if the order is still processing
        return true;
    }
    @Override
    public OrderRequest cancel() {
        System.out.println("Order " + getOrderId() + " has been cancelled.");
        return new CancelledOrder(getCustomerName(), getOrderId(), getProduct(), getQuantity());
    }
}
