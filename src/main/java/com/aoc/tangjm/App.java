package com.aoc.tangjm;

import java.io.FileNotFoundException;

// import org.apache.logging.log4j.LogManager;
// import org.apache.logging.log4j.Logger;

/**
 * Hello world!
 */
public class App {
    // private static final Logger logger = LogManager.getLogger();

    public static void main(String[] args) throws FileNotFoundException {
        int day = Integer.parseInt(args[0]);

        switch (day) {
            case 1:
                String inputDay1 = "src/main/resources/day1";
                Day1 day1 = new Day1(inputDay1);
                day1.answer();
                break;
            case 2:
                String inputDay2 = "src/main/resources/day2";
                Day2 day2 = new Day2(inputDay2);
                day2.partOne();
                day2.partTwo();
                break;
            case 3:
                String inputDay3 = "src/main/resources/day3";
                Day3 day3 = new Day3(inputDay3);
                day3.partOne();
                day3.partTwo();
                break;
            case 4: 
                String inputDay4 = "src/main/resources/day4"; 
                Day4 day4 = new Day4(inputDay4); 
                day4.partOne();
                day4.partTwo();
                break;
            default:
                System.out.println(String.format("Invalid CLI args[0]: %s", args[0]));
                return;
        }
    }
}
