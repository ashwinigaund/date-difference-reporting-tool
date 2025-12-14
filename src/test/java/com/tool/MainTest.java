package test.java.com.tool;

import static org.junit.Assert.*;

import main.java.com.tool.Main;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import java.io.*;

public class MainTest {
    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream testOut;

    @Before
    public void setUpStreams() {
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @After
    public void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private void provideInput(String input) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(input.getBytes());
        System.setIn(testIn);
    }

    @Test
    public void testManualLineInput() {
        String input = "01 01 1900, 02 01 1900\n";
        provideInput(input);
        Main.main(new String[]{});
        String output = testOut.toString().trim();
        assertTrue(output.contains("01 01 1900, 02 01 1900, 1"));
    }

    @Test
    public void testManualLineInputToCompare() {
        String input = "02 01 1900, 01 01 1900\n";
        provideInput(input);
        Main.main(new String[]{});
        String output = testOut.toString().trim();
        assertTrue(output.contains("01 01 1900, 02 01 1900, 1"));
    }

    @Test
    public void testFileInput() throws Exception {
        File file = File.createTempFile("dates", ".txt");

        PrintWriter printWriter = new PrintWriter(file);
        printWriter.println("01 01 1900, 02 01 1900");
        printWriter.close();

        String input = "FILE " + file.getAbsolutePath() + "\n";
        provideInput(input);

        Main.main(new String[]{});
        String output = testOut.toString();
        assertTrue(output.contains("01 01 1900, 02 01 1900, 1"));
        file.delete();
    }
}