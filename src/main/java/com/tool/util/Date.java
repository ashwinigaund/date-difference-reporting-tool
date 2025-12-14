package main.java.com.tool.util;

public class Date {
    public int day;
    public int month;
    public int year;

    public Date(int d, int m, int y) {
        this.day = d;
        this.month = m;
        this.year = y;
    }

    @Override
    public String toString() {
        return String.format("%02d %02d %04d", day, month, year);
    }
}
