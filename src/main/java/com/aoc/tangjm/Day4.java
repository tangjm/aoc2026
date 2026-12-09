package com.aoc.tangjm;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Day4 {
    List<String> barcodes = new ArrayList<>();

    public Day4(String path) throws FileNotFoundException {
        File file = new File(path);
        try (Scanner sc = new Scanner(file)) {
            sc.useDelimiter("\n");
            while (sc.hasNext()) {
                barcodes.add(sc.next().trim());
            }
        }
    }

    void partOne() {
        if (System.getenv("TEST") != null) {
            testsPartOne();
        } else {
            System.out.println(String.format("part one: %d", solve(this.barcodes)));
        }
    }

    void partTwo() {
        // 1. how long is the new barcode? 400 million chars
        // 2. is our solution efficient enough? yes, apparently!
        StringBuilder sb = new StringBuilder();
        for (String barcode : barcodes) {
            sb.append(barcode);
        }
        String barcodeFull = sb.toString();
        // System.out.println(barcodeFull);
        // System.out.println("length: " + barcodeFull.length());
        System.out.println(String.format("part two: %d", solve(List.of(barcodeFull))));
    }

    int solve(List<String> barcodes) {
        int total = 0;
        for (String barcode : barcodes) {
            int min = barcode.length();
            for (int k = 1; k < barcode.length(); k++) {
                char[] groups = new char[k];
                boolean conflict = false;
                for (int i = 0; i < barcode.length(); i++) {
                    char colour = barcode.charAt(i);
                    if (colour == '?')
                        continue;
                    // some legible colour already present
                    if (groups[i % k] != 0) {
                        char before = groups[i % k];
                        if (before != colour) {
                            conflict = true;
                            break;
                        }
                    } else {
                        groups[i % k] = colour;
                    }
                }
                if (!conflict) {
                    min = Math.min(min, k);
                }
            }
            total += min;
        }
        return total;
    }

    void testsPartOne() {
        Map<String, Integer> answers = new HashMap<>();
        answers.put("rgbrgbrgbr", 3);
        answers.put("?rv", 2);
        answers.put("o??v???y", 5);
        answers.put("??bg?v??", 4);
        answers.put("???", 1);
        answers.put("??b?????", 1);

        for (String testcase : answers.keySet()) {
            String result = String.format("test: %s => expect %d, got %d",
                    testcase,
                    answers.get(testcase),
                    solve(List.of(testcase)));
            System.out.println(result);
        }
    }
}
