package oop18.project.obs;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;

@Controller
public class PageController {

    // Home page
    @GetMapping("/")
    public String homePage(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {

        return "home";

    }

    @GetMapping("/index")
    public String indexPage(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {

        return "index";

    }

    // Management portal
    @GetMapping("/mp/portal")
    public String portalPage(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {

            if (ControllerUtils.isAdmin(request.getCookies())) {
                return "admin_portal";
            } else {
                return "staff_portal";
            }

        }

        return "redirect:/stafflogin";

    }

    @GetMapping("/item")
    public String itemPage(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {

        return "item";

    }

    @GetMapping("/cart")
    public String cart(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {

        return "cart";

    }

    @GetMapping("/checkout")
    public String checkoutPage(HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies()) ) {

            if (ControllerUtils.getCookieValue(request.getCookies(), "cart").equals("null")) {
                return "home";
            } else {
                return "checkout";
            }

        } else {

            return "redirect:/customerlogin";

        }

    }

    @GetMapping("/confirmation")
    public String confirmationPage(HttpServletRequest request) throws IOException {

        return "confirmation";

    }

    @GetMapping("/myaccount")
    public String myAccount(HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies()) ) {

            return "customer_account";

        } else {

            return "redirect:/customerlogin";

        }

    }

    @GetMapping("/register")
    public String customerRegistration(HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies()) ) {

            return "customer_account";

        } else {

            return "customer_registration";

        }

    }

    // Inventory
    @GetMapping("/mp/inventory")
    public String inventoryPage(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {

            return "inventory";

        }

        return "redirect:/stafflogin";

    }

    @GetMapping("/search")
    public String searchPage(HttpServletRequest request) throws IOException {

        return "search_results";

    }

    @GetMapping("/ipg")
    public String ipgPage(HttpServletRequest request) throws IOException {

        return "ipg";

    }

}
