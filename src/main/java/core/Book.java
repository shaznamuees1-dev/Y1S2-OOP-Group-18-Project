package core;

import core.utils.CoreUtils;

import jakarta.servlet.http.HttpServletRequest;
import linkedlist.LinkedListHandler;


import java.util.HashMap;
import java.util.Map;

//Inheritance: Book class inherits from Item class
public class Book extends Item {

   private String isbn;
   private String author;


   public Book(String itemID) throws Exception  {
      super( itemID );//Inheritance: calling parent constructor
       isbn = itemMap.get("isbn");
       author = itemMap.get("author");


   }

    public Book(HttpServletRequest request) {
        super(request); // Inheritance: calling parent constructor
        generateItemID();
        this.author = request.getParameter("author");
        this.isbn = request.getParameter("isbn");

    }



   @Override
    public boolean saveItem() throws Exception {
       LinkedListHandler ll = new LinkedListHandler(dbPath, dbFile);



        Map<String, String> itemData = new HashMap<>();
        itemData.put("item_id", itemID);
        itemData.put("item_name", itemName);
        itemData.put("stock", String.valueOf(stock));
        itemData.put("barcode", String.valueOf(barcode));
        itemData.put("price", String.valueOf(price));
        itemData.put("category", category);
        itemData.put("isbn", isbn);
        itemData.put("author", author);
        itemData.put("image_url",imageURL);
        itemData.put("featured", String.valueOf(featured));
       itemData.put("availability", String.valueOf(availability));

       ll.traverse();
       ll.insertFirst(itemData);
       return true;


    }

   //getters
    public String getISBN() {
       return isbn;
    }
    public String getAuthor() {
       return author;
    }
    public boolean getFeatured() {
         return featured;
    }

    private void generateItemID() {
       itemID="B" + String.valueOf(CoreUtils.generateRandomNumber4());
    }
}

