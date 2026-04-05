package core;

import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;

public class CustomerManagement{

    private final String customerFileName = "customers";
    private final String customerFilePath = Dotenv.load().get("FILE_PATH");
    private final String ordersFileName = "orders";
    private final String ordersFilePath = Dotenv.load().get("FILE_PATH");

    private final String userName;
    private Customer customer;

    public CustomerManagement() throws IOException {
        userName = null;
    }

    public CustomerManagement(String userName) throws IOException {
        Customer customer = new Customer(userName);
        this.userName = userName;
    }

    public boolean customerRegistration(HttpServletRequest request) throws IOException {
        CRUDHandler ch = new CRUDHandler(customerFilePath, customerFileName);

        String userName = request.getParameter("user_name");
        String password = request.getParameter("password");
        String userID = request.getParameter("user_id");
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        Map<String, String> user = new HashMap<>();

        user.put("user_name", userName);
        user.put("user_id", userID);
        user.put("first_name", firstName);
        user.put("last_name", lastName);
        user.put("email", email);
        user.put("phone", phone);
        user.put("address", address);

        ch.putRecord(user);

        Auth auth = new Auth(userName, "customer");
        auth.setPassword(password);

        return true;
    }

    public Map<String, String> viewAccountInfo() throws IOException {

        Map<String, String> customerJSON = new HashMap<>();

        customerJSON.put("user_name", customer.getUsername());
        customerJSON.put("email", customer.getEmail());
        customerJSON.put("address", customer.getAddress());
        customerJSON.put("phone", customer.getPhone());

        return (customerJSON);

    }

    public Map<String, Map<String,String>> viewOrderHistory() throws IOException {
        CRUDHandler ch = new CRUDHandler(ordersFilePath, ordersFileName);
        Map<String, Map<String, String>> responseJSON = new HashMap<>();


        ListIterator<Map<String, String>> orders;

        try {
            orders = ch.readLL().listIterator();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        int c = 1;
        while (orders.hasNext()) {
            Map<String, String> user = orders.next();

            if(user.get("customer_id").equals(userName)){
                Map<String, String> orderJSON = new HashMap<>();

                orderJSON.put("order_ID", user.get("order_id"));
                orderJSON.put("customer_id", user.get("customer_id"));
                orderJSON.put("order_date", user.get("date"));
                orderJSON.put("item_count", user.get("item_count"));
                orderJSON.put("status", user.get("tracking_status"));
                orderJSON.put("payment_status", user.get("payment_status"));

                responseJSON.put(String.valueOf(c), orderJSON);
                c++;
            }

        }
        return responseJSON;
    }

    public boolean changePassword(String newPassword,String oldPassword) throws IOException  {
        Auth auth = new Auth(userName, "customer");
        return auth.changePassword(newPassword,oldPassword);
    }

    public boolean changeCustomerDetails(Map<String, String> customerDetails) throws IOException {
        CRUDHandler ch = new CRUDHandler(customerFilePath, customerFileName);
        ch.updateRecord("user_name", userName, customerDetails);
        return true;
    }
}
