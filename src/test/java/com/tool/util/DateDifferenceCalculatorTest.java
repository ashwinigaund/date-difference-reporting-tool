package test.java.com.tool.util;

import static org.junit.Assert.*;

import main.java.com.tool.util.Date;
import main.java.com.tool.util.DateDifferenceCalculator;
import org.junit.Test;

public class DateDifferenceCalculatorTest {
    @Test
    public void testSameDay() {
        Date date = new Date(1, 1, 2000);
        assertEquals(0, DateDifferenceCalculator.daysBetween(date, date));
    }

    @Test
    public void testSimpleDifference() {
        Date date1 = new Date(1, 1, 2000);
        Date date2 = new Date(2, 1, 2000);
        assertEquals(1, DateDifferenceCalculator.daysBetween(date1, date2));
    }
}