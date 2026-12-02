package io.github.tangjm;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

// import org.apache.logging.log4j.LogManager;
// import org.apache.logging.log4j.Logger;

/**
 * Hello world!
 */
public class App {
    // private static final Logger logger = LogManager.getLogger();

    public static void main(String[] args) throws FileNotFoundException {
        String file = args[0];
        // int day = Integer.parseInt(args[1]);
        // int part = Integer.parseInt(args[2]);

        List<String> input = new ArrayList<>();
        Reader fReader = new FileReader(file);
        try (BufferedReader reader = new BufferedReader(fReader);) {
            String line = null;
            while ((line = reader.readLine()) != null) {
                input.add(line);
            }
        } catch (IOException e) {
            System.out.println(e);
            return;
        }

        int[] inputArr = input.stream().mapToInt(line -> Integer.parseInt(line.trim())).toArray();

        Day1 day1 = new Day1();
        day1.partOne(inputArr);
    }

}
