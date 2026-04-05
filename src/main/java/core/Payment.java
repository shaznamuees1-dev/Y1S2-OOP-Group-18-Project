package core;

import core.utils.CoreUtils;
import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;

import java.util.HashMap;
import java.util.Map;

public class Payment {

    private String paymentID;
    private final String dbFile = "payments";
    private final String dbPath = Dotenv.load().get("FILE_PATH");
    private String status;
    private double amount;

    // Constructor
    public Payment(double amount) throws Exception {
        this.paymentID = generatePaymentID();
        this.amount = amount;

    }

    public Payment(String paymentID) throws Exception {
        this.paymentID = paymentID;
    }

    public void newPayment() throws Exception {

        CRUDHandler paymentHandler = new CRUDHandler(dbPath, dbFile);

        Map<String,String> paymentRecord = new HashMap<>();
        paymentRecord.put("payment_id", paymentID);
        paymentRecord.put("amount", String.valueOf(amount));
        paymentRecord.put("status", "pending");
        paymentRecord.put("payment_method", "Card");

        paymentHandler.putRecord(paymentRecord);

    }

    // Method to get payment status
    public String getPaymentStatus() throws Exception {
        CRUDHandler paymentHandler = new CRUDHandler(dbPath, dbFile);
        // Assuming "status" is the field containing payment status in the database
        String status = paymentHandler.findValue("payment_id", paymentID, "status");
        return status;
    }

    // Method to get payment ID
    public String getPaymentID() throws  Exception {
        // Assuming "paymentID" is the field we want to retrieve
        return paymentID;
    }

    // Method to handle new payment
    public boolean processPayment(String cardNo, String cvv, String expDate) throws Exception {

        CRUDHandler paymentHandler = new CRUDHandler(dbPath, dbFile);
        // Convert cardNo to String for consistency
        String cardNoStr = String.valueOf(cardNo);
        CRUDHandler cardHandler = new CRUDHandler(dbPath,"cards");


        Map<String,String> record = cardHandler.findRecord("card_no",cardNoStr);

        try {
            if(!(record.isEmpty())) {
                if(record.get("card_no").equals(cardNo)) {
                    if(record.get("cvv").equals(cvv) && record.get("exp_date").equals(expDate)) {
                        status = "success";
                        Map<String,String> paymentRecord = new HashMap<>();
                        paymentRecord.put("status", status);
                        paymentRecord.put("date", CoreUtils.getDateAndTime());

                        paymentHandler.updateRecord("paymentID", paymentID ,paymentRecord);


                        return true;
                    }
                }
            }
        } catch (Exception e) {
            status = "failed";
            Map<String,String> paymentRecord = paymentHandler.findRecord("payment_id", paymentID);

            paymentRecord.put("status", status);
            paymentRecord.put("date", CoreUtils.getDateAndTime());

            paymentHandler.updateRecord("payment_id", paymentID ,paymentRecord);



            // Return false if no record is found or values don't match
            return false;
        }



        status = "failed";
        Map<String,String> paymentRecord = paymentHandler.findRecord("payment_id", paymentID);

        paymentRecord.put("status", status);
        paymentRecord.put("date", CoreUtils.getDateAndTime());

        paymentHandler.updateRecord("payment_id", paymentID ,paymentRecord);



        // Return false if no record is found or values don't match
        return false;
    }

    // Static method to add a record to the mock HashMap database
    public  void addMockRecord(String cardNo, String cvv, String expDate )throws Exception {
        CRUDHandler crudHandler = new CRUDHandler(dbPath,"cards");
        Map<String, String> record = new HashMap<>();
        record.put("cvv", cvv);
        record.put("exp_date", expDate);
        record.put("card_no", cardNo);


        crudHandler.putRecord(record);
    }

    public String getStatus() {
        return status;
    }

    private String generatePaymentID() {
        return "PAY-" + System.currentTimeMillis() + "-" +
                (int)(Math.random() * 1000);
    }
}