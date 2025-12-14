package main.java.com.tool.util;

public class DateUtil {
    public static Date parse(String s) {
        var p = s.trim().split("\\s+");
        if (p.length != 3) {
            throw new IllegalArgumentException("Invalid date format");
        }
        var day = Integer.parseInt(p[0]);
        var month = Integer.parseInt(p[1]);
        var year = Integer.parseInt(p[2]);

        validate(day, month, year);

        return new Date(day, month, year);
    }

    public static void validate(int day, int month, int year) {
        if (year < 1900 || year > 2020) {
            throw new IllegalArgumentException("Year out of range.");
        }
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Invalid month.");
        }
        int dim = daysInMonth(month, year);
        if (day < 1 || day > dim) {
            throw new IllegalArgumentException("Invalid day.");
        }
    }

    public static boolean isLeap(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }

    public static int daysInMonth(int month, int year) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> isLeap(year) ? 29 : 28;
            default -> throw new IllegalArgumentException("Invalid month");
        };
    }

    public static int compare(Date date1, Date date2) {
        if (date1.year != date2.year) return date1.year - date2.year;
        if (date1.month != date2.month) return date1.month - date2.month;
        return date1.day - date2.day;
    }
}
