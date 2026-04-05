package core;

import core.utils.CoreUtils;
import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.HashMap;
import java.util.Map;

public class Order {

    private String dbFile = "orders";
    private final String dbPath = Dotenv.load().get("FILE_PATH");
    private String cartID;
    private String customerID;
    private String orderID;
    private double total;
    private String paymentID;
    private String paymentStatus;
    private String orderStatus;
    private String date;
    private String phone;
    private String address;

    public Order(String orderID) throws Exception {
        this.orderID = orderID;

        CRUDHandler crudHandler = new CRUDHandler(dbPath, dbFile);

        if (orderID == null || crudHandler.findRecord("order_id", orderID) == null) {
            throw new Exception("Order ID not found");
        }

        crudHandler.findRecord("order_id", orderID);
        cartID = crudHandler.findValue("order_id", orderID, "cart_id");
        customerID = crudHandler.findValue("order_id", orderID, "customer_id");
        total = Double.parseDouble(crudHandler.findValue("order_id", orderID, "total"));
        paymentID = crudHandler.findValue("order_id", orderID, "payment_id");
        paymentStatus = crudHandler.findValue("order_id", orderID, "payment_status");
        orderStatus = crudHandler.findValue("order_id", orderID, "order_status");
        date = crudHandler.findValue("order_id", orderID, "date");
        address = crudHandler.findValue("order_id", orderID, "address");
        phone = crudHandler.findValue("order_id", orderID, "phone");
    }

    public Order() {}

    public void checkout(Cart cart, String customerID, String phone, String address) throws Exception {
        Customer customer = new Customer();
        this.customerID = customerID;
        this.cartID = cart.getCartID();
        this.total = cart.getTotal();
        this.orderID = generateOrderID();

        Map<String, String> orderRecord = new HashMap<>();

        orderRecord.put("order_id", this.orderID);
        orderRecord.put("customer_id", this.customerID);
        orderRecord.put("cart_id", this.cartID);
        orderRecord.put("order_status", "pending");
        orderRecord.put("payment_status", "pending");
        orderRecord.put("date", CoreUtils.getDateAndTime());
        orderRecord.put("phone", phone);
        orderRecord.put("address", address);
        orderRecord.put("total", String.valueOf(total));
        orderRecord.put("item_count", String.valueOf(cart.getItemCount()));
        orderRecord.put("tracking_statue", "pending");

        CRUDHandler crudHandler = new CRUDHandler(dbPath, dbFile);
        crudHandler.putRecord(orderRecord);
    }

    public boolean paymentSuccess(String orderID, String paymentID) throws Exception {
        String paymentStatus = "paid";

        CRUDHandler crudHandler = new CRUDHandler(dbPath, dbFile);
        Map<String, String> orderRecord = crudHandler.findRecord("order_id", orderID);

        if (orderRecord == null) {
            return false;
        }

        orderRecord.put("payment_id", paymentID);
        orderRecord.put("payment_status", paymentStatus);
        orderRecord.put("order_status", "success");
        orderRecord.put("tracking_status", "processing");

        return crudHandler.updateRecord("order_id", orderID, orderRecord);
    }

    private String generateOrderID() {
        return "ORD-" + System.currentTimeMillis() + "-" +
                (int)(Math.random() * 1000);
    }

    public String getOrderID() {
        return orderID;
    }

    public String getCartID() {
        return cartID;
    }

    public String getCustomerID() {
        return customerID;
    }

    public double getTotal() {
        return total;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getDate() {
        return date;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void shipOrder() throws Exception {
        CRUDHandler crudHandler = new CRUDHandler(dbPath, dbFile);
        Map<String, String> orderRecord = crudHandler.findRecord("order_id", orderID);

        if (orderRecord == null) {
            throw new Exception("Order not found");
        }

        orderRecord.put("tracking_status", "shipped");
        crudHandler.updateRecord("order_id", orderID, orderRecord);
    }

    public void changeTrackingStatus(String trackingStatus) throws Exception {
        CRUDHandler crudHandler = new CRUDHandler(dbPath, dbFile);
        Map<String, String> orderRecord = crudHandler.findRecord("order_id", orderID);

        if (orderRecord == null) {
            throw new Exception("Order not found");
        }

        orderRecord.put("tracking_status", trackingStatus);

        crudHandler.updateRecord("order_id", orderID, orderRecord);
    }
}