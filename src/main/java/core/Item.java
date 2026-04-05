package core;


import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;
import linkedlist.LinkedListHandler;


import java.util.HashMap;
import java.util.Map;
//SuperClass for Book and Stationary

public class Item {

    protected final String dbFile = "inventory";
    protected final String dbPath = Dotenv.load().get("FILE_PATH");

    protected String itemID;       // Encapsulation
    protected String itemName;
    protected int stock;
    protected String barcode;
    protected double price;
    protected String category;
    protected String imageURL;
    protected boolean featured;
    protected boolean availability;
    protected Map<String, String> itemMap;

public Item(HttpServletRequest request){

        this.itemID = request.getParameter("itemID");
        this.itemName = request.getParameter("itemName");
        this.stock = Integer.parseInt(request.getParameter("stock"));
        this.barcode = request.getParameter("barcode");
        this.price = Double.parseDouble(request.getParameter("price"));
        this.category = request.getParameter("category");
        this.imageURL = request.getParameter("image_url");
        this.featured = Boolean.parseBoolean(request.getParameter("featured"));
        this.availability = Boolean.parseBoolean(request.getParameter("availability"));

}
     public Item( String itemID ) throws Exception { //Constructor for initialization

        LinkedListHandler llh = new LinkedListHandler(dbPath, dbFile);
        this.itemID = itemID;

        itemMap = llh.find("item_id", itemID).item;
        itemName = itemMap.get("item_name");
        stock = Integer.parseInt(itemMap.get("stock"));
        barcode = itemMap.get("barcode");
        price = Double.parseDouble(itemMap.get("price"));
        category = itemMap.get("category");
        imageURL = itemMap.get("image_url");
        featured = Boolean.parseBoolean(itemMap.get("featured"));
        availability = Boolean.parseBoolean(itemMap.get("availability"));


     }


    public boolean saveItem() throws Exception {
    LinkedListHandler ll = new LinkedListHandler(dbPath, dbFile);



        Map<String, String> itemData = new HashMap<>();
        itemData.put("itemID", itemID);
        itemData.put("itemName", itemName);
        itemData.put("stock", String.valueOf(stock));
        itemData.put("barcode", String.valueOf(barcode));
        itemData.put("price", String.valueOf(price));
        itemData.put("category", category);
        itemData.put("image_url",imageURL);
        itemData.put("featured", String.valueOf(featured));
        itemData.put("availability", String.valueOf(availability));

        ll.traverse();
         ll.insertFirst(itemData);
        return true;
    }
   //getters(Encapsulation)
    //used to access private
    public String getItemID() {

        return itemID;
    }
     public String getItemName() {
        return itemName;
     }
     public int getStock() {
        return stock;
     }
     public String getBarcode() {
        return barcode;
     }
     public double getPrice() {
        return price;
     }
     public String getCategory() {
        return category;
     }
     public String getImageURL() {
        return imageURL;
     }
     public boolean getFeatured() {
        return featured;
     }
     public boolean getAvailability() {
        return availability;
     }
}








