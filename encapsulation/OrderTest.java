package encapsulation;
public class OrderTest {
    public static void main(String[] args) {
        Order order = new Order("Ravi Kumar", 101, 450.50, "pending");
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Total: " + order.getTotalAmount());
        System.out.println("Status: " + order.getOrderStatus());

        order.setOrderStatus("Preparing");
        System.out.println("Updated Status: " + order.getOrderStatus());
    }
}