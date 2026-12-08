package com.aoc.tangjm;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class Day1 {
    String file;

    public Day1(String file) {
        this.file = file;
    }

    public void answer() throws FileNotFoundException {
        List<String> input = new ArrayList<>();
        Reader fReader = new FileReader(file);
        try (BufferedReader reader = new BufferedReader(fReader)) {
            String line = null;
            while ((line = reader.readLine()) != null) {
                input.add(line);
            }
        } catch (IOException e) {
            System.out.println(e);
            return;
        }

        int[] inputArr = input.stream().mapToInt(line -> Integer.parseInt(line.trim())).toArray();

        int[] inputTest = new int[] {
                57,
                57,
                55,
                57,
                76,
                78,
                57,
                45,
                43,
                78,
                43,
                76,
                43,
                78,
                57,
                45,
                57,
                76,
                43,
                43,
                76
        };

        if (System.getenv("TEST") != null) {
            int testcase = Arrays
                    .stream(this.kMostFrequent(inputTest, 3))
                    .reduce(1, (a, b) -> a * b);
            int testcase2 = Arrays
                    .stream(this.kLeastFrequent(inputTest, 3))
                    .reduce(1, (a, b) -> a * b);

            System.out.println("part one: testcase " + testcase);
            System.out.println("part two: testcase " + testcase2);
        } else {

            int answer = Arrays
                    .stream(this.kMostFrequent(inputArr, 3))
                    .reduce(1, (a, b) -> a * b);

            System.out.println("part one: " + answer);

            int answer2 = Arrays
                    .stream(this.kLeastFrequent(inputArr, 3))
                    .reduce(1, (a, b) -> a * b);

            System.out.println("part two: " + answer2);
        }
    }

    private int[] kMostFrequent(int[] ids, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int id : ids) {
            if (freq.containsKey(id)) {
                freq.put(id, freq.get(id) + 1);
            } else {
                freq.put(id, 1);
            }
        }

        // size k heap
        Queue<Integer> queue = new PriorityQueue<>(
                (a, b) -> freq.get(a) - freq.get(b));

        List<Integer> keys = new ArrayList<>(freq.keySet());
        for (int i = 0; i < keys.size(); i++) {
            queue.add(keys.get(i));
            if (i >= k) {
                queue.poll();
            }
        }

        int[] topk = new int[k];
        for (int i = 0; i < k; i++) {
            topk[i] = queue.poll();
        }

        return topk;
    }

    private int[] kLeastFrequent(int[] ids, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int id : ids) {
            if (freq.containsKey(id)) {
                freq.put(id, freq.get(id) + 1);
            } else {
                freq.put(id, 1);
            }
        }

        Queue<Integer> queue = new PriorityQueue<>(
                (a, b) -> -(freq.get(a) - freq.get(b)));

        List<Integer> keys = new ArrayList<>(freq.keySet());
        for (int i = 0; i < keys.size(); i++) {
            queue.add(keys.get(i));
            if (i >= k) {
                queue.poll();
            }
        }

        int[] topk = new int[k];
        for (int i = 0; i < k; i++) {
            topk[i] = queue.poll();
        }

        return topk;
    }
}
