package data;

import java.util.ArrayList;

public class AppData {

    public static String accountname;

    public static String userID;
    public static String server;

    public static ArrayList<String> orders = new ArrayList<>();

    public static double total;
    public static double amount;
    public static double change;

    // 🔥 Reset all data
    public static void reset() {
        accountname = "";
        userID = "";
        server = "";
        orders.clear();
        total = 0;
        amount = 0;
        change = 0;
    }
}