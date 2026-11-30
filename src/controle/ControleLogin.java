package controle;

public class ControleLogin {
    private static boolean isLoggedIn = false;
    private static boolean isAdmin = false;
    private static String loggedUserId = null;

    public static boolean isLoggedIn() {
        return isLoggedIn;
    }

    public static boolean isAdmin() {
        return isAdmin;
    }

    public static String getLoggedUserId() {
        return loggedUserId;
    }

    public static void loginAsAdmin() {
        isLoggedIn = true;
        isAdmin = true;
    }

    public static void loginAsUser() {
        isLoggedIn = true;
        isAdmin = false;
    }

    public static void setLoggedUserId(String userId) {
        loggedUserId = userId;
    }

    public static void logout() {
        isLoggedIn = false;
        isAdmin = false;
        loggedUserId = null;
    }
}
