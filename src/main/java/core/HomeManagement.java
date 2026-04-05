package core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.github.cdimascio.dotenv.Dotenv;
import linkedlist.LinkedListHandler;
import linkedlist.Link;


public class HomeManagement{

    private final String dbFile = "inventory";
    private final String dbPath = Dotenv.load().get("FILE_PATH");

    public Map<String, Map<String, String>> getDisplayItems() throws Exception{

        Map<String, Map<String, String>> response = new HashMap<>();

        //CRUDHandler crud = new CRUDHandler(dbPath, dbFile);
        //LinkedList<Map<String, String>> allItems = crud.readLL();

        LinkedListHandler lh = new LinkedListHandler(dbPath,dbFile);

        List<Link> links = lh.traverse();

        int i = 1;
        for (Link link : links) {

            Map<String, String> item = link.item;

            String featured = item.get("featured");
            if ("true".equalsIgnoreCase(featured)) {
                Map<String, String> featuredItems = new HashMap<>();
                featuredItems.put("item_name", item.get("item_name"));
                featuredItems.put("item_id", item.get("item_id"));
                featuredItems.put("price", item.get("price"));
                featuredItems.put("image_url", item.get("image_url"));
                response.put(String.valueOf(i), featuredItems);
                i++;
            }
        }



        return response;
    }
}
