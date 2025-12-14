package main.java.com.tool;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import main.java.com.tool.util.DateDifferenceCalculator;
import main.java.com.tool.util.DateUtil;

public class Main {

    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("Enter input manually or type FILE <path> to load a file:");
        var firstLine = sc.nextLine().trim();

        if (firstLine.startsWith("FILE ")) {
            var path = firstLine.substring(5).trim();
            processFile(path);
        } else {
            processLine(firstLine);
            while (sc.hasNextLine()) {
                processLine(sc.nextLine());
            }
        }
    }

    private static void processFile(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                processLine(line);
            }
        } catch (IOException e) {
            System.err.println("Could not open file: " + path);
        }
    }

    private static void processLine(String line) {
        line = line.trim();
        if (line.isEmpty()) return;

        try {
            var parts = line.split(",");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid input format");
            }

            var date1 = DateUtil.parse(parts[0]);
            var date2 = DateUtil.parse(parts[1]);

            if (DateUtil.compare(date1, date2) > 0) {
                var temp = date1;
                date1 = date2;
                date2 = temp;
            }

            var diff = DateDifferenceCalculator.daysBetween(date1, date2);

            System.out.printf("%s, %s, %d%n",
                date1.toString(), date2.toString(), diff);

        } catch (Exception e) {
            System.err.println("Invalid line: " + line);
        }
    }
}