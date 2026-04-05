package oop18.project.obs;

import core.Auth;
import core.Customer;
import core.Staff;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;
import java.util.Objects;

@Controller
public class AuthController {

    @GetMapping("/stafflogin")
    public String staffLogin(Model model, HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isStaff(request.getCookies()) ) {
            return "redirect:/mp/portal";
        }

        return "staff_login";

    }

    @GetMapping("/customerlogin")
    public String customerLogin(Model model, HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies()) && ControllerUtils.isCustomer(request.getCookies()) ) {
            return "redirect:/myaccount";
        }

        return "customer_login";

    }

    @PostMapping("/login/*")
    public String auth(HttpServletRequest request, HttpServletResponse response) throws IOException {

        // Get form parameters
        String userName = request.getParameter("username");
        String password = request.getParameter("password");
        String path = request.getRequestURI();

        String userType = null;

        switch (path) {
            case "/login/customer" -> userType = "customer";
            case "/login/staff" -> userType = "staff";
            default -> {
                return loginFailed(userType) ;
            }
        }

        Auth auth = new Auth(userName, userType);

        if (auth.authenticate(password)) {

            if (Objects.equals(userType, "staff")) {

                staffLogin(response, userName, userType, auth);
                return "redirect:/mp/portal";

            } else {

                customerLogin(response, userName, userType, auth);
                return "redirect:/";
            }

        } else {

            return loginFailed(userType) ;

        }

    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) throws IOException {

        Cookie[] cookies = request.getCookies();
        Cookie loginCookie = null;
        String userType = null;

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("auth")) {
                    loginCookie = cookie;
                }
            }
        }

        if (loginCookie != null) {
            userType = ControllerUtils.getUserType(cookies);
            loginCookie.setMaxAge(0);
            Cookie userCookie = new Cookie("user", null);
            Cookie utCookie = new Cookie("ut", null);
            userCookie.setMaxAge(0);
            utCookie.setMaxAge(0);
            response.addCookie(userCookie);
            response.addCookie(utCookie);
            response.addCookie(loginCookie);

        }

        if (Objects.equals(userType, "staff")) {

            return "redirect:/stafflogin";

        } else if (Objects.equals(userType, "customer")) {

            return "redirect:/customerlogin";

        } else {

            return "redirect:/";

        }

    }

    @GetMapping("/checklogin")
    @ResponseBody
    public String getLoginStatus(HttpServletRequest request) throws IOException {

        if (ControllerUtils.checkLoginStatus(request.getCookies())) {
            return ControllerUtils.getUserType(request.getCookies());
        }

        return "null";

    }

    private String loginFailed(String userType) throws IOException {

        if (Objects.equals(userType, "staff")) {

            return "redirect:/stafflogin";

        } else {

            return "redirect:/customerlogin";
        }



    }

    private void staffLogin(HttpServletResponse response, String userName, String userType, Auth auth) throws IOException {

        Staff staff = new Staff(userName);
        String role = staff.getRole();

        String authID = auth.getAuthID();

        Cookie authCookie = new Cookie("auth", authID);
        Cookie userCookie = new Cookie("user", userName);
        Cookie utCookie = new Cookie("ut", userType);
        Cookie roleCookie = new Cookie("role", role);
        authCookie.setMaxAge(3600);
        userCookie.setMaxAge(3600);
        utCookie.setMaxAge(3600);
        roleCookie.setMaxAge(3600);
        authCookie.setPath("/");
        userCookie.setPath("/");
        utCookie.setPath("/");
        roleCookie.setPath("/");
        response.addCookie(authCookie);
        response.addCookie(userCookie);
        response.addCookie(utCookie);
        response.addCookie(roleCookie);

    }

    private void customerLogin(HttpServletResponse response, String userName, String userType, Auth auth) throws IOException {

        Customer customer = new Customer(userName);

        String authID = auth.getAuthID();

        Cookie authCookie = new Cookie("auth", authID);
        Cookie userCookie = new Cookie("user", userName);
        Cookie utCookie = new Cookie("ut", userType);
        authCookie.setMaxAge(3600);
        userCookie.setMaxAge(3600);
        utCookie.setMaxAge(3600);
        authCookie.setPath("/");
        userCookie.setPath("/");
        utCookie.setPath("/");
        response.addCookie(authCookie);
        response.addCookie(userCookie);
        response.addCookie(utCookie);

    }

}
