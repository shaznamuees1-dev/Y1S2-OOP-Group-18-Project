package core;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;
import linkedlist.Link;
import linkedlist.LinkedListHandler;

import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

public class Inventory {

    private final String dbFile = "inventory";
    private final String dbPath = Dotenv.load().get("FILE_PATH");

    // Default constructor
    public Inventory() {
        // Constructor is empty as per requirement
    }


    public boolean save(Item item) throws Exception {
        return item.saveItem();
    }


    public boolean deleteItem(Item item) throws Exception {
        LinkedListHandler inventry = new LinkedListHandler(dbPath , dbFile);
        inventry.delete("item_id", item.getItemID());
        return true;


    }

    // Create a method called, viewInventory() returning Map<Integer, Map<String, String>>


    public boolean updateItem(String itemID, HttpServletRequest request) throws Exception{
        // Input param: HttpServletRequest request
        // Extract item properties using getters
        //String itemID = request.getParameter("itemID");
        String itemName = request.getParameter("itemName");
        int stock = request.getParameter("stock") == null ? 0 : Integer.parseInt(request.getParameter("stock"));
        double price = request.getParameter("price") == null ? 0 : Double.parseDouble(request.getParameter("price"));
        String category = request.getParameter("category");
        String author = request.getParameter("author");
        String  featured = request.getParameter("featured");
        String itemAvailability = request.getParameter("availability");
        String isbn = request.getParameter("isbn");
        String barcode = request.getParameter("barcode");
        String imageURL = request.getParameter("image_url");

        LinkedListHandler inventry = new LinkedListHandler(dbPath , dbFile);

        // Create a map with the values
        Map<String, String> values = inventry.find("item_id", itemID).item;


        values.put("item_name", itemName);
        values.put("stock", String.valueOf(stock));
        values.put("price", String.valueOf(price));
        values.put("category", category);
        values.put("author", author);
        values.put("featured", featured);
        values.put("image_url", imageURL);
        values.put("isbn", isbn);
        values.put("barcode", barcode);
        values.put("availability", itemAvailability);

        // Update the record using CRUDHandler

        inventry.delete("item_id", itemID);
        inventry.insertFirst(values);
        return true;
    }

    public Map<String, Map<String,String>> viewInventory() throws Exception {
       LinkedListHandler inventry = new LinkedListHandler(dbPath,dbFile);
        Map<String, Map<String, String>> responseJSON = new HashMap<>();

     List<Link> links= inventry.traverse() ;



        int i = 1;
        for (Link link : links){
            Map<String, String> userJSON = new HashMap<>();

            Map<String, String> item = link.item;

            userJSON.put("item_id", item.get("item_id"));
            userJSON.put("item_name", item.get("item_name"));
            userJSON.put("author", item.get("author"));
            userJSON.put("category", item.get("category"));
            userJSON.put("price", item.get("price"));
            userJSON.put("availability", item.get("availability"));
            userJSON.put("stock", item.get("stock"));
            userJSON.put("featured", item.get("featured"));
            userJSON.put("image_url", item.get("image_url"));
            userJSON.put("isbn", item.get("isbn"));
            userJSON.put("barcode", item.get("barcode"));

            responseJSON.put(String.valueOf(i), userJSON);
            i++;
        }

        return responseJSON;

    }






}