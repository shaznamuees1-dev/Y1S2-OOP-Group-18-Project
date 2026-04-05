package core;
import core.utils.CoreUtils;
import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;


public class Cart {

    private final String cartFileName = "orders";
    private final String cartFilePath = Dotenv.load().get("FILE_PATH");
    private final String cartPath = Dotenv.load().get("CART_PATH");
    private String cartID;
    private CRUDHandler ch;
    private Map<String, Object> cartMap;
    private int itemCount;
    private Map<String, Map<String, String>> itemsMap;
    private double total;

    public Cart(String cartID) throws Exception {

        File file = new File(cartPath + "/" + cartID + ".json");
        this.cartID = cartID;

        if (!file.exists()) {

            try (FileWriter writer = new FileWriter(file)) {
                file.createNewFile();
                writer.write("{}");
            } catch (IOException e) {
                e.printStackTrace();
            }

            Map<String, Object> cartMap = new HashMap<>();
            cartMap.put("cart_id", cartID);
            cartMap.put("item_count", 0);
            cartMap.put("items", new HashMap<String, Map<String, String>>());

            this.cartMap = cartMap;
            itemsMap = new HashMap<>();
            this.itemCount = 0;
            this.total = 0.0;

        } else {

            cartMap = CoreUtils.readJsonFileToMap(cartPath + "/" + cartID + ".json");
            if (cartMap != null && cartMap.containsKey("cart_id") && cartMap.containsKey("item_count") && cartMap.containsKey("items") ) {
                this.cartID = cartMap.get("cart_id").toString();
                this.itemCount = (int) Double.parseDouble(cartMap.get("item_count").toString());
                this.itemsMap = (Map<String, Map<String, String>>) cartMap.get("items");
                this.total = 0.0;
            }

        }

    }

    public void addToCart(Item item, int qty) throws Exception {

        Map<String, String> itemInfo = new HashMap<>();
        itemInfo.put("item_id", item.getItemID());
        itemInfo.put("qty", String.valueOf(qty));

        itemCount++;

        itemsMap.put(String.valueOf(itemCount), itemInfo);

        cartMap.put("items", itemsMap);
        cartMap.put("item_count", itemCount);

        CoreUtils.saveMapToJsonFile(cartMap, cartPath + "/" + cartID + ".json");

    }

    public void removeFromCart(Item item) throws Exception {

        Map<String, Map<String, String>> newItemsMap = new HashMap<>();

        int seq = 1;

        for (int i = 1; i <= itemsMap.size(); i++) {
            String key = String.valueOf(i);
            if (itemsMap.containsKey(key) &&
                    !(Objects.equals(itemsMap.get(key).get("item_id"), item.getItemID()))) {
                newItemsMap.put(String.valueOf(seq), itemsMap.get(key));
                seq++;
            }
        }

        this.itemsMap = newItemsMap;
        cartMap.put("items", newItemsMap);
        cartMap.put("item_count", --itemCount);

        CoreUtils.saveMapToJsonFile(cartMap, cartPath + "/" + cartID + ".json");

    }

    public String getCartID() {
        return cartID;
    }

    public double getTotal() {
        return total;
    }

    public Map<String, Map<String, String>> displayCart() throws Exception {

        Map<String, Map<String, String>> cartDisplay = new HashMap<>();
        double orderTotal = 0.0;

        int num = 1;
        for (Map.Entry<String, Map<String, String>> entry : itemsMap.entrySet()) {
            Map<String, String> itemData = entry.getValue();
            Map<String, String> displayItem = new HashMap<>();

            Item item = new Book(itemData.get("item_id"));
            int quantity = Integer.parseInt(itemData.get("qty"));

            displayItem.put("item_id", item.getItemID());
            displayItem.put("item_name", item.getItemName());
            displayItem.put("price", String.valueOf(item.getPrice()));
            displayItem.put("qty", itemData.get("qty"));
            displayItem.put("image_url", item.getImageURL());

            double itemTotal = calculateTotal(item.getPrice(), quantity);
            orderTotal += itemTotal;

            cartDisplay.put(String.valueOf(num), displayItem);
            num++;
        }

        Map<String, String> order = new HashMap<>();
        order.put("total", String.valueOf(orderTotal));
        this.total = orderTotal;

        cartDisplay.put("order", order);

        return cartDisplay;
    }

    private double calculateTotal(double price, int qty) {
        return price * qty;
    }

    public boolean cartExists() throws Exception {
        File file = new File(cartPath + "/" + cartID + ".json");
        return file.exists();
    }

    public int getItemCount() {
        return itemCount;
    }


}