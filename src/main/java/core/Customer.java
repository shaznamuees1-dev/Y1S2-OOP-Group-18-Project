package core;

import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Customer extends User{

    private final String dbPath = Dotenv.load().get("FILE_PATH");

    private final String customerFileName = "customers";
    private final String customerFilePath = Dotenv.load().get("FILE_PATH");

    private String customerID;
    private String address;


    public Customer() throws IOException {
        super("customer");
        firstName = null;
        lastName = null;
        userName = null;
        email = null;
        phone = null;
        customerID = null;
        address = null;
    }

    public Customer(String userName) throws IOException{
        super(userName, "customer");

        customerID = user.get("email");
        address = user.get("address");

        address = address.replace("%", ",");
    }


    public String getUsername() throws IOException {
        return (firstName + lastName);
    }

    public String getEmail() throws IOException {
        return email;
    }

    public String getAddress() throws IOException {
        return address;
    }

    public String getPhone() throws IOException {
        return phone;
    }

    @Override
    public boolean newUser(HttpServletRequest request) throws IOException {

        CRUDHandler ch = new CRUDHandler(dbPath, customerFileName);
        String userName = request.getParameter("email");
        String password = request.getParameter("password");
        String userID = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        address = address.replace(",", "%");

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
    public String getCustomerID() throws IOException {
        return customerID;
    }
}
