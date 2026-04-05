package core;

import crudhandler.CRUDHandler;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Staff extends User {

    private final String employeeID;
    private final String role;


    public Staff() throws IOException {
        super("staff");
        employeeID = null;
        role = null;
    }


    public Staff(String userName) throws IOException {

        super(userName, "staff");
        employeeID = user.get("employee_ID");
        role = user.get("role");

    }


    @Override
    public boolean newUser(HttpServletRequest request) throws IOException {

        CRUDHandler ch = new CRUDHandler(dbPath, dbFile);

        String newUserUName = request.getParameter("userName");
        String password = request.getParameter("password");
        String empID = request.getParameter("empID");
        String role = request.getParameter("role");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        Map<String, String> user = new HashMap<>();

        user.put("user_name", newUserUName);
        user.put("role", role);
        user.put("employee_ID", empID);
        user.put("first_name", firstName);
        user.put("last_name", lastName);
        user.put("email", email);
        user.put("phone", phone);

        ch.putRecord(user);

        Auth auth = new Auth(newUserUName, "staff");
        auth.setPassword(password);

        return true;

    }

    public String getEmployeeID() throws IOException  {

        return employeeID;

    }

    public String getRole() throws IOException  {

        return role;

    }
}
