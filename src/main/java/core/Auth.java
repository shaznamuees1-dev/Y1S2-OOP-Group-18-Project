package core;

import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class Auth {

    private static final String filePath = Dotenv.load().get("FILE_PATH");

    private static final Logger logger = LogManager.getLogger(Auth.class);

    private static String authID;
    private String fileName;
    private String userName;

    public Auth(String userName, String userType) {

        switch (userType) {
            case "customer" -> fileName = "customers";
            case "staff" -> fileName = "staff";
        }

        this.userName = userName;

    }


    public boolean authenticate(String password) throws IOException {

        CRUDHandler ch = new CRUDHandler(filePath, fileName);
        String dbPWHash = null;
        String pwdHash = generateSHA256(password);

        try {

            dbPWHash = ch.findValue("user_name", userName, "password");

        } catch (Exception e) {

            logger.error("Error fetching database: Auth/Authenticate {}", userName);
            throw new IOException(e + " Error fetching database: Auth/Authenticate" + userName);

        }

        if (dbPWHash == null) {

            return false;

        }

        if (Objects.equals(dbPWHash, pwdHash)) {

            authID = UUID.randomUUID().toString();
            return true;

        }

        return false;

    }


    public String getAuthID() throws IOException  {

        return authID;

    }


    public boolean changePassword(String oldPassword, String newPassword) throws IOException  {

        CRUDHandler ch = new CRUDHandler(filePath, fileName);

        Map<String, String> updatePWMap = new HashMap<>();

        String oldPasswordHash = generateSHA256(oldPassword);
        String dbOldPWHash = null;

        try {

            dbOldPWHash = ch.findValue("user_name", userName, "password");

        } catch (Exception e) {

            logger.error("Error fetching database: Auth/Change PW {}", userName);
            throw new IOException(e + " Error fetching database: Auth/ChangePW" + userName);

        }

        if (Objects.equals(dbOldPWHash, oldPasswordHash)) {

            setPassword(newPassword);

            return true;

        }

        return false;

    }


    public boolean setPassword(String password) throws IOException  {

        CRUDHandler ch = new CRUDHandler(filePath, fileName);

        Map<String, String> pw = new HashMap<>();

        String passwordHash = generateSHA256(password);

        try {

            pw.put("password", passwordHash);

            ch.updateRecord("user_name", userName, pw);

        } catch (Exception e) {

            logger.error("Error fetching database: Auth/Change PW {}", userName);
            throw new IOException(e + " Error fetching database: Auth/ChangePW" + userName);

        }

        return false;

    }


    private String generateSHA256(String input) {

        try {

            MessageDigest md = MessageDigest.getInstance("SHA256");
            byte[] messageDigest = md.digest(input.getBytes());
            BigInteger no = new BigInteger(1, messageDigest);
            StringBuilder hashText = new StringBuilder(no.toString(32));
            while (hashText.length() < 32) {
                hashText.insert(0, "0");
            }
            return hashText.toString().toUpperCase();

        }

        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);

        }

    }
}
