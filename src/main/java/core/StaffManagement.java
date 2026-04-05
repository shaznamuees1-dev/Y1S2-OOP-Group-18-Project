package core;

import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;

public class StaffManagement {

    private final String staffFileName = "staff";
    private final String staffFilePath = Dotenv.load().get("FILE_PATH");
    private final String ordersFileName = "orders";
    private final String ordersFilePath = Dotenv.load().get("FILE_PATH");

    private Staff staff;
    private final String userName;

    public StaffManagement() throws IOException {

        userName = null;
    }

    public StaffManagement(String userName) throws IOException {

        staff = new Staff(userName);
        this.userName = userName;

    }

    public boolean changePassword(String oldPassword, String newPassword) throws IOException {

        Auth auth = new Auth(userName, "staff");

        return (auth.changePassword(oldPassword, newPassword));

    }

    public Map<String, Map<String, String>> viewOrders() throws IOException {

        CRUDHandler ch = new CRUDHandler(ordersFilePath, ordersFileName);
        Map<String, Map<String, String>> responseJSON = new HashMap<>();

        ListIterator<Map<String, String>> orders;

        try {

            orders = ch.readLL().listIterator();

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

        int i = 1;

        while (orders.hasNext()) {

            Map<String, String> orderJSON = new HashMap<>();

            Map<String, String> user = orders.next();

            orderJSON.put("order_ID", user.get("order_id"));
            orderJSON.put("customer_ID", user.get("customer_id"));
            orderJSON.put("order_date", user.get("date"));
            orderJSON.put("item_count", user.get("item_count"));
            orderJSON.put("status", user.get("tracking_status"));
            orderJSON.put("payment_status", user.get("payment_status"));


            responseJSON.put(String.valueOf(i), orderJSON);
            i++;

        }

        return responseJSON;

    }

    public Map<Integer, Map<String, String>> viewUsers() throws IOException {

        CRUDHandler ch = new CRUDHandler(staffFilePath, staffFileName);
        Map<Integer, Map<String, String>> responseJSON = new HashMap<>();

        ListIterator<Map<String, String>> users;

        try {

            users = ch.readLL().listIterator();

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

        int i = 1;

        while (users.hasNext()) {

            Map<String, String> userJSON = new HashMap<>();

            Map<String, String> user = users.next();

            userJSON.put("user_role", user.get("role"));
            userJSON.put("employee_ID", user.get("employee_ID"));
            userJSON.put("first_name", user.get("first_name"));
            userJSON.put("last_name", user.get("last_name"));
            userJSON.put("email", user.get("email"));
            userJSON.put("phone", user.get("phone"));
            userJSON.put("user_name", user.get("user_name"));

            responseJSON.put(i, userJSON);
            i++;

        }

        return responseJSON;

    }

    public Map<String, String> viewOrder(String orderID) throws IOException {

        CRUDHandler ch = new CRUDHandler(ordersFilePath, ordersFileName);
        Map <String, String> order = new HashMap<>();

        try {

            order = ch.findRecord("order_id", orderID);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

        return order;

    }


    public boolean editUser(Map<String, String> user) throws IOException {

        CRUDHandler ch = new CRUDHandler(staffFilePath, staffFileName);

        ch.updateRecord("user_name", userName, user);

        return true;

    }

    public boolean deleteUser(String deleteUserName) throws IOException {

        CRUDHandler ch = new CRUDHandler(staffFilePath, staffFileName);

        ch.deleteRecord("user_name", deleteUserName);

        return true;

    }

}
