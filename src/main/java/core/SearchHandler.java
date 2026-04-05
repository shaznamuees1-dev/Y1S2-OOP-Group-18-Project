package core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import io.github.cdimascio.dotenv.Dotenv;
import linkedlist.Link;
import linkedlist.LinkedListHandler;
import sort.Quicksort;
import java.util.List;


public class SearchHandler {
    private final String dbFile = "inventory";
    private final String dbPath = Dotenv.load().get("FILE_PATH");
    private String searchQuery;
    private Map<String, Map<String, String>> returnResults;

    // Default constructor
    public SearchHandler() throws Exception {
        this.searchQuery = null;
        this.returnResults = new HashMap<>();
    }

    // Parameterized constructor
    public SearchHandler(String searchQuery)throws Exception {
        this.searchQuery = searchQuery;
        this.returnResults = new HashMap<>();
    }

    public Map<String, Map<String, String>> search()throws Exception  {


        LinkedListHandler lh = new LinkedListHandler(dbPath, dbFile);
        List<Link> links = lh.traverse();
        Map<String, Map<String, String>> returnResults = new HashMap<>();

        int i = 1;
        for (Link link : links) {

            Map<String, String> item = link.item;

            String itemName = item.get("item_name");
            if (itemName != null && itemName.toLowerCase().contains(searchQuery.toLowerCase())) {
                returnResults.put(String.valueOf(i), item);
                i++;
            }
        }

        return returnResults.isEmpty() ? null : returnResults;
    }

    public Map<String, Map<String, String>> sort() throws Exception {

        LinkedListHandler lh = new LinkedListHandler(dbPath, dbFile);
        List<Link> links = lh.traverse();

        ArrayList<Double> priceList = new ArrayList<>();
        ArrayList<String> itemsIdsList = new ArrayList<>();

        int j = 0;
        for (Link link : links) {

            Map<String, String> item = link.item;
            String itemName = item.get("item_name");
            if (itemName != null && itemName.toLowerCase().contains(searchQuery.toLowerCase())) {
                priceList.add(Double.parseDouble(item.get("price")));
                itemsIdsList.add(item.get("item_id"));
                j++;
            }


        }

        double[] prices = priceList.stream().mapToDouble(Double::doubleValue).toArray();
        String[] itemsIds = itemsIdsList.toArray(new String[0]);

        Quicksort qs = new Quicksort(prices, itemsIds);
        qs.quicksort();


        String[] newItemID = qs.getSecondaryArray();

        int i = 1;
        for (String id : newItemID) {


            Map<String, String> searchItem = new HashMap<>();

            Item item = new Item(id);
            searchItem.put("item_name", item.getItemName());
            searchItem.put("item_id", id);
            searchItem.put("price", Double.toString(item.getPrice()));
            searchItem.put("image_url", item.getImageURL());

            returnResults.put(String.valueOf(i), searchItem);
            i++;

        }


        // Sorting logic can be added later
        return returnResults;
}
}
