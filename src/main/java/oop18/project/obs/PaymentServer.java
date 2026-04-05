package oop18.project.obs;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import core.*;

import java.io.IOException;

@Controller
@RequestMapping("/paymentserver")
public class PaymentServer {

    @GetMapping("/paymentpage")
    public String paymentPage(HttpServletRequest request) throws IOException {

        return "ipg";

    }

    public static String paymentAPI(String orderID, double amount) throws Exception {

        Payment payment = new Payment(amount);
        payment.newPayment();
        String paymentID = payment.getPaymentID();

        return "paymentid=" + paymentID + "&order_id=" + orderID;
    }

    @PostMapping("/payment")
    public String processPayment(HttpServletRequest request, @RequestParam String paymentid) throws Exception {


        String cardNumber = request.getParameter("card-number");
        String expiryDate = request.getParameter("expiry-date");
        String cvv = request.getParameter("cvv");
        String orderID = request.getParameter("order_id");

        if (paymentid == null) {
            throw new Exception("Payment ID is null.");
        }

        String[] pid = paymentid.split(",");

        Payment payment = new Payment(pid[0]);

        boolean paymentStatus = payment.processPayment(cardNumber, cvv, expiryDate);

        if (paymentStatus) {
            return successfulPayment(paymentid, orderID);
        } else {
            return "redirect:/paymentserver/paymentredirect?status=failed&order_id=" + orderID;
        }

    }

    @GetMapping("/cancel")
    public String cancelPayment(HttpServletRequest request) throws IOException {

        return "redirect:/confirmation?order_id=failed";

    }

    public String successfulPayment(String paymentID, String orderID) throws Exception, InterruptedException {

        Order order = new Order();
        order.paymentSuccess(orderID, paymentID);

        return "redirect:/paymentserver/paymentredirect?status=success&order_id=" + orderID;

    }

    @GetMapping("/paymentredirect")
    public String paymentRedirect(HttpServletRequest request, @RequestParam String status, @RequestParam String order_id) throws IOException {

        return "redirect:/confirmation?order_id=" + order_id;

    }

}