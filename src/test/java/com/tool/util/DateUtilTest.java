package test.java.com.tool.util;

import static org.junit.Assert.*;

import main.java.com.tool.util.DateUtil;
import org.junit.Test;

public class DateUtilTest {
    @Test
    public void testLeapYears() {
        assertTrue(DateUtil.isLeap(2000));
        assertFalse(DateUtil.isLeap(1900));
        assertTrue(DateUtil.isLeap(2012));
    }

    @Test
    public void testDaysInMonth() {
        assertEquals(31, DateUtil.daysInMonth(1, 2000));
        assertEquals(29, DateUtil.daysInMonth(2, 2000));
        assertEquals(28, DateUtil.daysInMonth(2, 1900));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidYear() {
        DateUtil.validate(1, 1, 2021);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidMonth() {
        DateUtil.validate(1, 13, 2001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDate() {
        DateUtil.validate(31, 2, 2001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDateFormat() {
        DateUtil.parse("01 2000");
    }
}
