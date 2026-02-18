

abstract class OrderRequest {
    private String customerName;
    private String orderId;
    private String product;
    private int quantity;
    //protected int orderDate;

    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public OrderRequest(String customerName, String orderId,
                        String product, int quantity) {
        this.customerName = customerName;
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }
    public abstract String getStatus();
    public abstract boolean isCancelPossible();

    public OrderRequest cancel() {
        System.out.println("Order " + getOrderId() + " cannot be cancelled (Status: " + getStatus() + ").");
        return this;
    }

    public void printDetails() {
        System.out.println("Customer: "+ customerName);
        System.out.println("Order ID: "+ orderId);
        System.out.println("Product: "+ product);
        System.out.println("Quantity: "+ quantity);
        System.out.println("Status: "+ "("+getStatus()+")");
        System.out.println("Cancelable: "+ (isCancelPossible() ? "Yes" : "No"));
        System.out.println("- - - - - - - - ");
    }
}
