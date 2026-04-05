package core;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;


public class ShippingManagement {
    private Order order;
    private boolean shippingStatus;
    private String trackingCode;

    private final String dbFile = "shipments";
    private final String dbPath = Dotenv.load().get("FILE_PATH");

    public ShippingManagement(Order order)throws Exception {
        this.order = order;
        this.shippingStatus = false;
        this.trackingCode = null;
    }

    public boolean createShipment(String trackingCode)throws Exception {
        this.trackingCode = trackingCode;
        this.shippingStatus = true;

        Map<String, String> shipmentData = new HashMap<>();
        shipmentData.put("order_id", order.getOrderID());
        shipmentData.put("shipment_date", LocalDate.now().toString());
        shipmentData.put("tracking_code", trackingCode);

        CRUDHandler crud = new CRUDHandler(dbPath, dbFile);
        crud.putRecord(shipmentData);

        Map<String, String> updateValues = new HashMap<>();
        updateValues.put("shipment_status", "shipped");
        crud.updateRecord("order_id", order.getOrderID(), updateValues);

        //order.shipOrder();
        order.changeTrackingStatus("shipped");

        return true;
    }

    public String getShippingStatus() throws Exception{
        CRUDHandler crud = new CRUDHandler(dbPath, dbFile);
        String status = crud.findValue("order_id", order.getOrderID(), "shipment_status");
        return status != null ? status : "not Shipped";
    }

    public String getTrackingCode()throws Exception {
        CRUDHandler crud = new CRUDHandler(dbPath, dbFile);
        String code = crud.findValue("order_id", order.getOrderID(), "tracking_code");
        return code != null ? code : null;
    }

    public String displayShipment() {
        return "order ID: " + order.getOrderID() + ", Tracking Code: " + trackingCode;
    }
}
