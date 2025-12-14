package main.java.com.tool.util;

public class DateDifferenceCalculator {
    public static int daysBetween(Date date1, Date date2) {
        var n1 = toAbsoluteDays(date1);
        var n2 = toAbsoluteDays(date2);
        return Math.abs(n2 - n1);
    }

    private static int toAbsoluteDays(Date date) {
        var days = 0;

        for (var year = 1900; year < date.year; year++) {
            days += DateUtil.isLeap(year) ? 366 : 365;
        }

        for (var month = 1; month < date.month; month++) {
            days += DateUtil.daysInMonth(month, date.year);
        }

        days += date.day;

        return days;
    }
}

