package oop18.project.obs;

import jakarta.servlet.http.Cookie;

import java.util.UUID;

public class ControllerUtils {

    static boolean checkLoginStatus(Cookie[] cookies) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("auth")) {
                    return true;
                }
            }
        }

        return false;

    }

    static boolean isStaff(Cookie[] cookies) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("ut") && cookie.getValue().equals("staff") ) {
                    return true;
                }
            }
        }

        return false;

    }

    static String getSignedInUserName(Cookie[] cookies) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("user")) {
                    return cookie.getValue();
                }
            }
        }

        return null;

    }

    static String getUserType(Cookie[] cookies) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("ut")) {
                    return cookie.getValue();
                }
            }
        }

        return null;

    }

    static boolean isAdmin(Cookie[] cookies) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("role") && cookie.getValue().equals("administrator") ) {
                    return true;
                }
            }
        }

        return false;

    }

    static boolean isCustomer(Cookie[] cookies) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("ut") && cookie.getValue().equals("customer") ) {
                    return true;
                }
            }
        }

        return false;

    }

    static String getCookieValue(Cookie[] cookies, String cookieName) {

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(cookieName)) {
                    return cookie.getValue();
                }
            }
        }

        return null;

    }

    static Cookie getCookie(Cookie[] cookies, String cookieName) {
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals(cookieName)) {
                    return cookie;
                }
            }
        }
        return null;
    }

}
