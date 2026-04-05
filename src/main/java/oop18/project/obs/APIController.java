package oop18.project.obs;

import core.*;
import core.utils.CoreUtils;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class APIController {


    @PostMapping("/addtocart")
    public ResponseEntity<Map<String, String>> addToCart(HttpServletRequest request, HttpServletResponse response) throws Exception {

        Cookie[] cookies = request.getCookies();
        Cookie cartCookie = null;

        String itemID = request.getParameter("itemID");
        int qty = Integer.parseInt(request.getParameter("qty"));

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("cart")) {
                    cartCookie = cookie;
                }
            }
        }

        if (cartCookie == null) {

            String cartID = CoreUtils.generateRandomID();

            Cart cart = new Cart(cartID);

            cartCookie = new Cookie("cart", cartID); // Get cartID from a getter
            cartCookie.setMaxAge(3600);
            cartCookie.setPath("/");
            response.addCookie(cartCookie);

            Item item = new Book(itemID);
            cart.addToCart(item, qty);

        } else {

            String cartID = cartCookie.getValue();

            Cart cart = new Cart(cartID);
            Item item = new Item(itemID);
            cart.addToCart(item, qty);

        }

        Map<String, String> responseBody = new HashMap<>();
        responseBody.put("status", "success");
        // Return with a 200 OK status code
        return ResponseEntity.ok(responseBody);

    }

    @GetMapping("/item/viewitem")
    public Map<String, String> viewItem(HttpServletRequest request, @RequestParam String itemID) throws Exception {


        Map<String, String> response = new HashMap<>();

        Book item = new Book(itemID);

        response.put("item_id", itemID);
        response.put("item_name", item.getItemName());
        response.put("author", item.getAuthor()); // Getter for author
        response.put("price", String.valueOf(item.getPrice()));
        response.put("availability", String.valueOf(item.getAvailability())); // Getter for availability
        response.put("image_url", item.getImageURL()); // Getter for image_url
        response.put("category", item.getCategory());


        /*
        Map<String, String> response = new HashMap<>();

        if (itemID.equals("B001")) {

            response.put("item_id", "B001");
            response.put("item_name", "Modern Computer Architecture and Organization - Second Edition");
            response.put("author", "Jim Ledin");
            response.put("category", "Computer and Technology");
            response.put("price", "20000.00");
            response.put("availability", "true");
            response.put("image_url", "https://oop-project.s3.ap-southeast-1.amazonaws.com/images/b001.jpeg");

        }

         */




        return response;

    }

    @PostMapping("/register")
    public Map<String, String> addUser(HttpServletRequest request) throws IOException {

        Map<String, String> response = new HashMap<>();

        Customer customer = new Customer();

        if (customer.newUser(request)) {
            response.put("status", "success");
            response.put("message", "User added successfully.");
        } else {
            response.put("status", "error");
            response.put("message", "Error adding user. Please try again.");
        }

        return response;
    }

    @GetMapping("/gethomeitems")
    public Map<String, Map<String, String>> getHomeItems(HttpServletRequest request) throws Exception {

        HomeManagement hm = new HomeManagement();
        return hm.getDisplayItems();

    }

    @GetMapping("/getsearchitems")
    public Map<String, Map<String, String>> getSearchItems(HttpServletRequest request, @RequestParam String q, @RequestParam String sort) throws Exception {

        SearchHandler sh = new SearchHandler(q);

        if (sort.equals("price")) {
            return sh.sort();
        } else {
            return sh.search();
        }

    }

    @GetMapping("/ordersuccess")
    public Map<String, Map<String, String>> orderSuccess(HttpServletRequest request) throws IOException {

        // Create Payment object
        // Get associated order ID

        // Create order object
        // Mark order as completed

        // Redirect to confirmation

        return null;

    }

}


@RestController
@RequestMapping("/api/mp")
class MPAPIController {

    @GetMapping("/viewusers")
    public Map<Integer, Map<String, String>> viewUsers(HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) && ControllerUtils.isAdmin(request.getCookies())) {
            StaffManagement sm = new StaffManagement(ControllerUtils.getSignedInUserName(request.getCookies()));
            return sm.viewUsers();
        }

        return null;

    }


    @PostMapping("/newuser")
    public Map<String, String> addUser(HttpServletRequest request) throws IOException {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) && ControllerUtils.isAdmin(request.getCookies())) {

            String signedInUserName = ControllerUtils.getSignedInUserName(request.getCookies());

            Staff staff = new Staff();
            String username = request.getParameter("userName");
            String password = request.getParameter("password");
            String empID = request.getParameter("empID");
            String role = request.getParameter("role");
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            staff.newUser(request);

            response.put("success", "success");
            response.put("message", "User added successfully.");
        } else {
            response.put("success", "error");
            response.put("message", "Access denied.");
        }

        return response;
    }


    @PostMapping("/changepassword")
    public Map<String, String> changePassword(HttpServletRequest request) throws IOException {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {

            String oldPassword = request.getParameter("currentPassword");
            String newPassword = request.getParameter("newPassword");

            StaffManagement sm = new StaffManagement(ControllerUtils.getSignedInUserName(request.getCookies()));

            if (sm.changePassword(oldPassword, newPassword)) {
                response.put("status", "success");
                response.put("message", "Password changed successfully.");
            } else {
                response.put("status", "error");
                response.put("message", "Error changing password. Please try again.");
            }

        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }


    @GetMapping("/vieworders")
    public Map<String, Map<String, String>> viewOrders(HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {
            StaffManagement sm = new StaffManagement(ControllerUtils.getSignedInUserName(request.getCookies()));
            return sm.viewOrders();

            /*
            Map<String, Map<String, String>> orders = new HashMap<>();

            Map<String, String> order1 = new HashMap<>();
            order1.put("order_ID", "ORD00001");
            order1.put("customer_ID", "C0001");
            order1.put("order_date", "27/04/2025");
            order1.put("item_count", "2");
            order1.put("status", "processing");
            order1.put("payment_status", "paid");

            Map<String, String> order2 = new HashMap<>();
            order2.put("order_ID", "ORD00002");
            order2.put("customer_ID", "C0001");
            order2.put("order_date", "27/04/2025");
            order2.put("item_count", "2");
            order2.put("status", "processing");
            order2.put("payment_status", "paid");

            orders.put("1", order1);
            orders.put("2", order2);

            return orders;

             */

        }

        return null;

    }


    @GetMapping("/deleteuser")
    public ResponseEntity<Map<String, String>> deleteUser(HttpServletRequest request, @RequestParam String userName) throws IOException {

        Map<String, String> responseBody = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) && ControllerUtils.isAdmin(request.getCookies())) {
            StaffManagement sm = new StaffManagement(ControllerUtils.getSignedInUserName(request.getCookies()));
            sm.deleteUser(userName);

            responseBody.put("status", "success");
            // Return with a 200 OK status code
            return ResponseEntity.ok(responseBody);
        }

        responseBody.put("message", "User not found");
        responseBody.put("status", "error");

        // Return with a 404 status code
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(responseBody);

    }


    @PostMapping("/changeorderstatus")
    public Map<String, String> changeOrderStatus(HttpServletRequest request) throws Exception {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {

            String orderID = request.getParameter("orderID");
            String status = request.getParameter("status");

            Order order = new Order(orderID);
            order.changeTrackingStatus(status);

            response.put("status", "success");
            response.put("message", "Status changed successfully.");

        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }

}


@RestController
@RequestMapping("/api/ma")
class MAAPIController {

    @GetMapping("/getname")
    public ResponseEntity<Map<String, String>> getCustomerName(HttpServletRequest request) throws IOException {

        Map<String, String> responseBody = new HashMap<>();

        Customer customer = new Customer(ControllerUtils.getSignedInUserName(request.getCookies()));

        responseBody.put("name", customer.getFirstName() + " " + customer.getLastName());
        responseBody.put("status", "success");
        // Return with a 200 OK status code
        return ResponseEntity.ok(responseBody);

    }

    @GetMapping("/getcustomerdetails")
    public Map<String, String> getCustomerDetails(HttpServletRequest request) throws IOException {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies())) {

            Customer customer = new Customer(ControllerUtils.getSignedInUserName(request.getCookies()));

            response.put("firstName", customer.getFirstName());
            response.put("lastName", customer.getLastName());
            response.put("email", customer.getEmail());
            response.put("phone", customer.getPhone());
            response.put("address", customer.getAddress());

        } else {

            response.put("status", "failed");

        }

        return response;

    }

    @PostMapping("/changepassword")
    public Map<String, String> changePassword(HttpServletRequest request) throws IOException {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies())) {

            String oldPassword = request.getParameter("currentPassword");
            String newPassword = request.getParameter("newPassword");

            CustomerManagement cm = new CustomerManagement(ControllerUtils.getSignedInUserName(request.getCookies()));

            if (cm.changePassword(oldPassword, newPassword)) {
                response.put("status", "success");
                response.put("message", "Password changed successfully.");
            } else {
                response.put("status", "error");
                response.put("message", "Error changing password. Please try again.");
            }

        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }

    @GetMapping("/vieworders")
    public Map<String, Map<String, String>> viewOrders(HttpServletRequest request) throws Exception {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies())) {

            CustomerManagement cm = new CustomerManagement(ControllerUtils.getSignedInUserName(request.getCookies()));
            //System.out.println( cm.viewOrderHistory());
            return cm.viewOrderHistory();

            /*

            Map<String, Map<String, String>> orders = new HashMap<>();

            Map<String, String> order1 = new HashMap<>();
            order1.put("order_ID", "ORD00001");z
            order1.put("customer_ID", "C0001");
            order1.put("order_date", "27/04/2025");
            order1.put("item_count", "2");
            order1.put("status", "processing");
            order1.put("payment_status", "paid");

            Map<String, String> order2 = new HashMap<>();
            order2.put("order_ID", "ORD00002");
            order2.put("customer_ID", "C0001");
            order2.put("order_date", "27/04/2025");
            order2.put("item_count", "2");
            order2.put("status", "processing");
            order2.put("payment_status", "paid");

            orders.put("1", order1);
            orders.put("2", order2);

            return orders;

             */

        }

        return null;

    }

    @PostMapping("/changeinfo")
    public Map<String, String> changeCustomerInfo(HttpServletRequest request) throws IOException {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies())) {

            String userName = ControllerUtils.getSignedInUserName(request.getCookies());

            CustomerManagement cm = new CustomerManagement(ControllerUtils.getSignedInUserName(request.getCookies()));

            String address = request.getParameter("address").replace(",", "%");

            Map<String, String> customerDetails = new HashMap<>();
            customerDetails.put("first_name", request.getParameter("firstName"));
            customerDetails.put("last_name", request.getParameter("lastName"));
            customerDetails.put("phone", request.getParameter("phone"));
            customerDetails.put("address", address);
            customerDetails.put("user_id", request.getParameter("email"));

            cm.changeCustomerDetails(customerDetails);

            response.put("status", "success");
            response.put("message", "Information updated successfully.");

        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }

}


@Controller
@RequestMapping("/api/order")
class OrderAPIController {

    @ResponseBody
    @GetMapping("/confirmation")
    public Map<String, String> orderConfirmation(HttpServletRequest request, HttpServletResponse response, @RequestParam String order_id) throws Exception {

        Map<String, String> sendResponse = new HashMap<>();

        // order confirmation logic

        Order order = new Order(order_id);
        Customer customer = new Customer(order.getCustomerID());



        sendResponse.put("status", order.getOrderStatus());
        sendResponse.put("order_id", order_id);
        sendResponse.put("customer_name", customer.getFirstName() + " " + customer.getLastName());
        sendResponse.put("email", customer.getEmail());
        sendResponse.put("phone", order.getPhone());
        sendResponse.put("address", order.getAddress());
        sendResponse.put("payment_method", "Card");
        sendResponse.put("total", String.valueOf(order.getTotal()));

        Cookie[] cookies = request.getCookies();
        Cookie cartCookie = ControllerUtils.getCookie(cookies, "cart");
        cartCookie = new Cookie("cart", null);
        cartCookie.setMaxAge(0);
        cartCookie.setPath("/");
        response.addCookie(cartCookie);

        return sendResponse;

    }

    @PostMapping("/checkout")
    public String checkout(HttpServletRequest request) throws Exception {

        String customerID = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        Cookie[] cookies = request.getCookies();

        Cart cart = new Cart(ControllerUtils.getCookieValue(cookies, "cart"));

        Order order = new Order();
        order.checkout(cart, customerID, phone, address);

        double total = cart.getTotal();;

        String responseString = PaymentServer.paymentAPI(order.getOrderID(), total);

        return "redirect:/paymentserver/paymentpage?" + responseString;

    }


}


@Controller
@RequestMapping("/api/cart")
class CartAPIController {

    @ResponseBody
    @GetMapping("/getcart")
    public Map<String, Map<String, String>> getCart(HttpServletRequest request) throws Exception {

        Map<String, Map<String, String>> response = new HashMap<>();

        Cookie[] cookies = request.getCookies();
        Cookie cartCookie = ControllerUtils.getCookie(cookies, "cart");

        if (cartCookie == null) {

            return null;

        }

        Cart cart = new Cart(cartCookie.getValue());

        /*
        Map<String, String> item1 = new HashMap<>();
        Map<String, String> item2 = new HashMap<>();
        Map<String, String> order = new HashMap<>();

        item1.put("item_id", "IT122");
        item1.put("item_name", "Not a Book");
        item1.put("price", "100.00");
        item1.put("qty", "1");
        item1.put("image_url", "/path/to/image");

        item2.put("item_id", "IT123");
        item2.put("item_name", "Another Book");
        item2.put("price", "200.00");
        item2.put("qty", "1");
        item2.put("image_url", "/path/to/image");

        order.put("total", "300.00");

        response.put("1", item1);
        response.put("2", item2);
        response.put("order", order);

         */

        if (cart.cartExists()) {
            return cart.displayCart();
        } else {
            return null;
        }

    }

    @ResponseBody
    @GetMapping("/getcartwoid")
    public Map<String, Map<String, String>> getCart(HttpServletRequest request, @RequestParam String order_id) throws Exception {

        Map<String, Map<String, String>> response = new HashMap<>();

        Order order = new Order(order_id);


        Cart cart = new Cart(order.getCartID());

        if (cart.cartExists()) {
            return cart.displayCart();
        } else {
            return null;
        }

    }

    @GetMapping("/deleteitem")
    public ResponseEntity<Map<String, String>> deleteItemFromCart(HttpServletRequest request, @RequestParam String item_id) throws Exception {

        Map<String, String> responseBody = new HashMap<>();

        Cookie[] cookies = request.getCookies();
        String cartID = ControllerUtils.getCookieValue(cookies, "cart");

        if (cartID == null) {

            responseBody.put("status", "success");
            // Return with a 200 OK status code
            return ResponseEntity.ok(responseBody);

        } else {


            Cart cart = new Cart(cartID);
            Item item = new Item(item_id);
            cart.removeFromCart(item);

        }

        responseBody.put("status", "success");
        // Return with a 200 OK status code
        return ResponseEntity.ok(responseBody);

    }

    @GetMapping("/checkout")
    public String cartCheckout(HttpServletRequest request) throws IOException {

        Cookie[] cookies = request.getCookies();
        String cartID = ControllerUtils.getCookieValue(cookies, "cart");

        return "redirect:/checkout?cart_id=" + cartID;

    }

}


@RestController
@RequestMapping("/api/review")
class ReviewAPIController {

    @GetMapping("/getreviews")
    public Map<String, Map<String, String>> getReviews(HttpServletRequest request, @RequestParam String itemID) throws Exception {

        Map<String, Map<String, String>> response = new HashMap<>();

        /*
        Map<String, String> review1 = new HashMap<>();
        Map<String, String> review2 = new HashMap<>();

        review1.put("rating", "4");
        review1.put("review", "Very good.");
        review1.put("customer_name", "Ravindu");
        review2.put("rating", "5");
        review2.put("review", "Excellent.");
        review2.put("customer_name", "Name");

        response.put("1", review1);
        response.put("2", review2);

         */

        Review review = new Review(itemID);
        return review.getReviews(itemID);

    }

    @PostMapping("/submitreview")
    public ResponseEntity<Map<String, String>> submitReview(HttpServletRequest request) throws Exception {

        Map<String, String> response = new HashMap<>();

        String itemID = request.getParameter("itemID");

        Review review = new Review(itemID);
        review.newReview(request);

        response.put("status", "success");
        // Return with a 200 OK status code
        return ResponseEntity.ok(response);


    }

}


@RestController
@RequestMapping("/api/ship")
class ShipAPIController {

    @PostMapping("/shiporder")
    public Map<String, String> changeOrderStatus(HttpServletRequest request) throws Exception {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {

            String orderID = request.getParameter("orderID");
            String trackingCode = request.getParameter("trackingCode");

            Order order = new Order(orderID);

            ShippingManagement ship = new ShippingManagement(order);
            ship.createShipment(trackingCode);
            order.changeTrackingStatus("shipped");

            response.put("status", "success");
            response.put("message", "Status changed successfully.");

        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }

    @GetMapping("/shipmentstatus")
    public Map<String, String> ship(HttpServletRequest request, @RequestParam String order_id) throws Exception {

        Map<String, String> response = new HashMap<>();

        Order order = new Order(order_id);

        ShippingManagement ship = new ShippingManagement(order);

        if (ship.getShippingStatus().isEmpty() || ship.getShippingStatus().equals("null") || ship.getShippingStatus() == null) {
            response.put("status", "Not shipped");
        } else {
            response.put("tracking_code", ship.getTrackingCode());
            response.put("status", ship.getShippingStatus());
        }

        return response;

    }

}


@RestController
@RequestMapping("/api/iv")
class InventoryAPIController {

    @GetMapping("/viewinventory")
    public Map<String, Map<String, String>> viewInventory(HttpServletRequest request) throws Exception {

        Map<String, Map<String, String>> items = new HashMap<>();

        Inventory inventory = new Inventory();

        return inventory.viewInventory();

        // Inventory logic

        /*

        Map<String, String> item1 = new HashMap<>();
        item1.put("item_id", "B001");
        item1.put("item_name", "Effective Java");
        item1.put("author", "Joshua Bloch");
        item1.put("category", "Programming");
        item1.put("price", "45.00");
        item1.put("availability", "true");
        item1.put("image_url", "/images/effective_java.jpg");
        item1.put("stock", "120");
        item1.put("featured", "true");

        Map<String, String> item2 = new HashMap<>();
        item2.put("item_id", "B002");
        item2.put("item_name", "Clean Code");
        item2.put("author", "Robert C. Martin");
        item2.put("category", "Software Engineering");
        item2.put("price", "39.99");
        item2.put("availability", "true");
        item2.put("image_url", "/images/clean_code.jpg");
        item2.put("stock", "85");
        item2.put("featured", "false");

        items.put("1", item1);
        items.put("2", item2);

        return items;

         */

    }

    @PostMapping("/edititem")
    public Map<String, String> editItem(HttpServletRequest request, @RequestParam String item_id) throws Exception {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies())) {

            Inventory inventory = new Inventory();
            boolean status = inventory.updateItem(item_id, request);

            if (status) {
                response.put("status", "success");
                response.put("message", "Status changed successfully.");
            } else {
                response.put("status", "error");
                response.put("message", "Unable to update item");
            }


        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }

    @GetMapping("/deleteitem")
    public Map<String, String> deleteItem(HttpServletRequest request, @RequestParam String item_id) throws Exception {

        Map<String, String> response = new HashMap<>();

        Inventory inventory = new Inventory();
        Item item = new Book(item_id);

        if (inventory.deleteItem(item)){
            response.put("status", "success");
            response.put("message", "Item deleted changed successfully.");
        } else {
            response.put("status", "error");
            response.put("message", "Unable to delete item");
        }

        return response;


    }

    @PostMapping("/additem")
    public Map<String, String> addItem(HttpServletRequest request) throws Exception {

        Map<String, String> response = new HashMap<>();

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies())) {

            String itemID = request.getParameter("item_id");
            String itemName = request.getParameter("item_name");
            String author = request.getParameter("author");
            String price = request.getParameter("price");
            String category = request.getParameter("category");
            String availability = request.getParameter("availability");
            String imageURL = request.getParameter("image_url");
            String stock = request.getParameter("stock");
            String featured = request.getParameter("featured");
            String barcode = request.getParameter("barcode");
            String isbn = request.getParameter("isbn");

            Book book = new Book(request);
            book.saveItem();

            response.put("status", "success");
            response.put("message", "Status changed successfully.");

        } else {
            response.put("status", "error");
            response.put("message", "Access denied.");
        }

        return response;

    }

}
