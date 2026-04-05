package core;

import core.utils.CoreUtils;
import crudhandler.CRUDHandler;
import io.github.cdimascio.dotenv.Dotenv;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.HashMap;
import java.util.ListIterator;
import java.util.Map;
//Review class demonstrates Composition (has-a relationship)
public class Review {

    protected final String dbFile = "reviews";
    protected final String dbPath = Dotenv.load().get("FILE_PATH");

    private Item item; //composition
    private String review;
    private int rating;
    private String date;
    private Customer customer; //composition


    public Review(String itemID) throws Exception {

        this.item = new Book(itemID);


    }

    //submitReview setter( Encapsulation: Set values through method)
    public void submitReview(String review, int rating) {
        this.review = review;
        this.rating = rating;
    }



    public boolean newReview(HttpServletRequest request) throws IOException {


        CRUDHandler ch = new CRUDHandler(dbPath, dbFile);
        date = CoreUtils.getDateAndTime();

        String itemID = request.getParameter("itemID");
        String review = request.getParameter("review");
        int rating = Integer.parseInt(request.getParameter("rating"));
        String customerName = request.getParameter("customer_name");
        String date = CoreUtils.getDateAndTime();

        Map<String, String> reviewData = new HashMap<>();
        reviewData.put("customer_name", customerName);
        reviewData.put("item_id", itemID);
        reviewData.put("review", review);
        reviewData.put("rating", String.valueOf(rating));
        reviewData.put("date", date);

        ch.putRecord(reviewData);

        return true;
    }



    public Map<String, Map<String, String>> getReviews(String itemID) throws IOException {
        CRUDHandler ch = new CRUDHandler(dbPath, dbFile);


        Map<String, Map<String, String>> responseJSON = new HashMap<>();

        ListIterator<Map<String, String>> reviews;

        try {

            reviews = ch.readLL().listIterator();

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

        int i = 1;

        while (reviews.hasNext()) {

            Map<String, String> reviewJSON = new HashMap<>();

            Map<String, String> review = reviews.next();
            if (!review.get("item_id").equals(itemID)) {
                continue;
            }

            reviewJSON.put("customer_name", review.get("customer_name"));
            reviewJSON.put("rating", review.get("rating"));
            reviewJSON.put("review", review.get("review"));



            responseJSON.put(String.valueOf(i), reviewJSON);
            i++;

        }
        return responseJSON;



    }
}







