import java.io.*;
import java.util.*;

class Result {

    public static String findDay(int month, int day, int year) {

        // Create Calendar object
        Calendar cal = Calendar.getInstance();

        // Month in Calendar starts from 0 (January = 0)
        cal.set(year, month - 1, day);

        // Get day of week
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);

        String[] days = {
            "SUNDAY",
            "MONDAY",
            "TUESDAY",
            "WEDNESDAY",
            "THURSDAY",
            "FRIDAY",
            "SATURDAY"
        };

        return days[dayOfWeek - 1];
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int month = sc.nextInt();
        int day = sc.nextInt();
        int year = sc.nextInt();

        System.out.println(Result.findDay(month, day, year));

        sc.close();
    }
}
