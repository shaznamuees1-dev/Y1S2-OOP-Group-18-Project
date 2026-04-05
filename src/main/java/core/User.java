package core;

import crudhandler.CRUDHandler;
//import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class User {

    protected String firstName;
    protected String lastName;
    protected String userName;
    protected String email;
    protected String phone;
    protected Map<String, String> user;

    private static final Logger logger = LogManager.getLogger(Auth.class);

    protected String dbFile;
    protected final String dbPath = Dotenv.load().get("FILE_PATH");

    public User(String type) throws IOException {

        if (type.equals("staff")) {

            dbFile = "staff";

        } else {

            dbFile = "customers";

        }

        firstName = null;
        lastName = null;
        userName = null;
        email = null;
        phone = null;

    }


    public User(String firstName, String lastName, String userName, String email, String phone) throws IOException {

        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.email = email;
        this.phone = phone;

    }

    public User(String userName, String type) throws IOException {

        if (userName == null || type == null || userName.isBlank() || type.isBlank()) {
            throw new IOException("User name is null");
        }

        this.userName = userName;

        if (type.equals("staff")) {

            dbFile = "staff";

        } else {

            dbFile = "customers";

        }

        CRUDHandler ch = new CRUDHandler(dbPath, dbFile);

        user = ch.findRecord("user_name", userName);

        firstName = user.get("first_name");
        lastName = user.get("last_name");
        email = user.get("email");
        phone = user.get("phone");

    }

    public boolean newUser(String userName, String password) throws IOException  {

        CRUDHandler ch = new CRUDHandler(dbPath, dbFile);
        Map<String, String> newUser = new HashMap<>();

        newUser.put("user_name", userName);
        newUser.put("password", password);

        ch.putRecord(newUser);
        return true;

    }


    public boolean newUser(HttpServletRequest request) throws IOException  {

        CRUDHandler ch = new CRUDHandler(dbPath, dbFile);

        String newUserUName = request.getParameter("userName");
        String password = request.getParameter("password");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        Map<String, String> user = new HashMap<>();

        user.put("user_name", newUserUName);
        user.put("first_name", firstName);
        user.put("last_name", lastName);
        user.put("email", email);
        user.put("phone", phone);

        ch.putRecord(user);

        Auth auth = new Auth(newUserUName, "staff");
        auth.setPassword(password);

        return true;

    }

    public String getFirstName() throws IOException {
        return firstName;
    }

    public String getLastName() throws IOException {
        return lastName;
    }

    public String getUserName() throws IOException {
        return userName;
    }

}
