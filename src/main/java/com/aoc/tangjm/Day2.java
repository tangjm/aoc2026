package com.aoc.tangjm;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day2 {
    String input;

    String[] testsPt1 = new String[] {
            "obbvb",
            "roygbv",
            "vbgyor",
            "vvvvvv"
    };

    String[] testsPt2 = new String[] {
            "rybryb",
            "vrvbvg",
            "groovyyoyo",
            "roygbvroygbvroygbv"
    };

    public Day2(String inputPath) throws FileNotFoundException {
        File file = new File(inputPath);
        Scanner sc = new Scanner(file);
        this.input = null;
        while (sc.hasNext()) {
            this.input = sc.next().trim();
        }
        sc.close();
    }

    void partOne() {
        if (System.getenv("TEST") != null) {
            for (String input : this.testsPt1) {
                int answer = findDistance(input);
                System.out.println(String.format("part one: input: %s, answer: %d", input, answer));
            }
        } else {
            System.out.println(String.format("part one: %d", findDistance(input)));
        }
    }

    void partTwo() {
        if (System.getenv("TEST") != null) {
            for (String input : this.testsPt2) {
                int answer = partTwoSolution(input);
                System.out.println(String.format("part two: input: %s, answer: %d", input, answer));
            }
        } else {
            System.out.println(String.format("part two: %d", partTwoSolution(input)));
        }
    }

    int partTwoSolution(String input) {
        // i.e. greedy algorithm.
        //
        // idea: run a simulation
        // we know the first waypoint is always 'r', so we move to all the 'r' waypoints
        // first. repeat for 'v', then 'b', 'g', 'y', finally 'o'.
        //
        // since the first waypoint is always red, first add the number of red way
        // points multiplied by six.
        // run through all the newpattern waypoints in reverse order
        // for each waypoint, add its distance multiplied by its frequency
        // 
        // tricky part is handling transitions and the edgecase where some waypoints are missing
        // from the program.
        String pattern = "roygbv";
        char[] waypoints = pattern.toCharArray();

        // Alternatively, we can also build this by hand.
        Map<String, Integer> dist = new HashMap<>();
        
        for (int i = 0; i < waypoints.length; i++) {
            for (int j = 0; j < waypoints.length; j++) {
                String key = String.valueOf(new char[] { waypoints[i], waypoints[(i + j) % waypoints.length] });
                dist.put(key, j == 0 ? waypoints.length : j);
            }
        }

        /* solution:
        for each waypoint in rvbgyo
        (sorted such that the distance between waypoints i,i+1 is as large as
        possible)
        (i.e. waypoints[i+1] is the furthest from waypoints[i])
        keep track of previous waypoint
        if waypoint exists
          add 6 * (map[waypoint] - 1) ; need -1 to account for the first step, the rest
          will be segments betwen the same waypoint type
          if waypoint is r, add 6 for the first transition
          else {
            account for the transition into the waypoint type
            add dist.lookup(previous + current)
          }
          previous waypoint = current
        */

        char[] program = input.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : program) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int total = 0;
        char prevWp = 'r';
        for (char wp : "rvbgyo".toCharArray()) {
            if (map.containsKey(wp)) {
                total += 6 * (map.get(wp) - 1);
                if (wp == 'r') {
                    total += 6;
                } else {
                    String key = String.valueOf(new char[] { prevWp, wp });
                    total += dist.get(key);
                }
                prevWp = wp;
            }
        }
        return total;
    }

    int findDistance(String input) {
        char[] waypoints = "roygbv".toCharArray();

        Map<String, Integer> dist = new HashMap<>();

        for (int i = 0; i < waypoints.length; i++) {
            for (int j = 0; j < waypoints.length; j++) {
                String key = Character.toString(waypoints[i])
                        + Character.toString(waypoints[(i + j) % waypoints.length]);
                dist.put(key, j == 0 ? waypoints.length : j);
            }
        }

        char[] program = input.toCharArray();

        int total = 0;
        total += dist.get("r" + Character.toString(program[0]));
        for (int i = 0; i < program.length - 1; i++) {
            String segment = Character.toString(program[i]) + Character.toString(program[i + 1]);
            total += dist.get(segment);
        }
        return total;
    }
}
