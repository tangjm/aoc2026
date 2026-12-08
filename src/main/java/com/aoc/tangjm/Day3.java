package com.aoc.tangjm;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Day3 {
    String path;
    List<List<Character>> testcase1 = List.of(
            "#####",
            "#####",
            "#####",
            "#####",
            "#####").stream().map(row -> row.chars().mapToObj(c -> (char) c).collect(Collectors.toList())).toList();

    List<List<Character>> testcase2 = List.of(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#")
            .stream().map(row -> row.chars().mapToObj(c -> (char) c).collect(Collectors.toList())).toList();
    List<List<Character>> testcase3 = List.of(
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######").stream().map(row -> row.chars().mapToObj(c -> (char) c).collect(Collectors.toList())).toList();

    List<List<Character>> grid = new ArrayList<>();

    public Day3(String path) {
        this.path = path;
        try {
            parse();
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }

    void parse() throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file).useDelimiter("\n");

        while (sc.hasNext()) {
            List<Character> row = Arrays.asList(sc.next().trim().split("")).stream().map(str -> str.charAt(0)).toList();
            grid.add(row);
        }
        sc.close();
    }

    void partOne() {
        if (System.getenv("TEST") != null) {
            String fmtStr = String.format("testcase1: expect 30, got %d", squares(testcase1));
            System.out.println(fmtStr);
        } else {
            int answer = squares(grid);
            System.out.println(String.format("part one: %d", answer));
        }
    }

    int squares(List<List<Character>> grid) {
        int rows = grid.size();
        int cols = grid.get(0).size();

        char[][] map = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                map[i][j] = grid.get(i).get(j);
            }
        }

        int total = 0;
        int n = cols;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                /*
                 * (i,j) is topleft corner.
                 * find KxK squares for K from 2 to n.
                 * 
                 * topleft -> topright -> botleft -> botright
                 * i,j -> i,j+K -> i+K,j -> i+K,j+K
                 * a 2x2 square with i,j as topleft will be i,j -> i,j+1 -> i+1,j -> i+1,j+1
                 * so we need to offset by 1, with K from 1 to n-1
                 * 
                 */
                for (int k = 1; k < n; k++) {
                    // check bounds
                    if (j + k >= n || i + k >= n)
                        continue;
                    if (map[i][j] == '#' && map[i][j + k] == '#' && map[i + k][j] == '#' && map[i + k][j + k] == '#') {
                        total++;
                    }
                }
            }
        }
        return total;
    }

    int squares2(List<List<Character>> grid) {
        int rows = grid.size();
        int cols = grid.get(0).size();

        char[][] map = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                map[i][j] = grid.get(i).get(j);
            }
        }

        int total = 0;
        int n = cols;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                /*
                 * (i,j) is topleft corner.
                 * find KxK squares for K from 2 to n.
                 * 
                 * topleft -> topright -> botright -> botleft
                 * i,j -> i,j+K -> i+K,j+K -> i+K,j
                 * a 2x2 square with i,j as topleft will be i,j -> i,j+1 -> i+1,j+1 -> i+1,j
                 * so we need to offset by 1, with K from 1 to n-1
                 * 
                 */
                for (int k = 1; k < n; k++) {
                    // check bounds
                    if (j + k >= n || i + k >= n)
                        continue;
                    if (map[i][j] == '#' && map[i][j + k] == '#' && map[i + k][j + k] == '#' && map[i + k][j] == '#') {
                        total++;
                    }
                    // for each KxK square, also check possible clockwise rotations with topleft as
                    // pivot.
                    /*
                     * For fixed k, check rotations
                     * i,j -> i,j+k -> i+k,j+k -> i+k,j
                     * for l from 1 to n-1, check clockwise rotations:
                     * i,j -> i+l,j+k -> i+k+l,j+k-l -> i+k,j-l
                     * 
                     * corner -> row,col
                     * topleft -> 0,0
                     * topright -> +l,0
                     * botright -> +l,-l
                     * botleft -> 0,-l
                     */
                    // k - square size
                    // l - rotation
                    for (int l = 1; l < n; l++) {
                        // check bounds for rotated squares
                        if (i + l >= n || j + k >= n || i + k + l >= n || j + k - l < 0
                                || j + k - l >= n || i + k >= n || j - l < 0) {
                            continue;
                        }
                        if (map[i][j] == '#' && map[i + l][j + k] == '#' && map[i + k + l][j + k - l] == '#'
                                && map[i + k][j - l] == '#') {
                            total++;
                        }
                    }
                }
            }
        }
        return total;
    }

    void partTwo() {
        if (System.getenv("TEST") != null) {
            String result2 = String.format("testcase2: expect 5, got %d", squares2(testcase2));
            String result3 = String.format("testcase3: expect 196, got %d", squares2(testcase3));
            List<String> testResults = new ArrayList<>();
            testResults.add(result2);
            testResults.add(result3);
            for (String testResult : testResults) {
                System.out.println(testResult);
            }
        } else {
            int answer = squares2(grid);
            System.out.println(String.format("part two: %d", answer));
        }
    }

    // Helper Functions
    /*
     * There are sum(1^2..(N-1)^2) possible distinct squares in an NxN grid
     */
    int maxSquares(int n) {
        int total = 0;
        for (int i = 1; i < n; i++) {
            total += i * i;
        }
        return total;
    }

    void printGridMaxSquares(char[][] map) {
        System.out.println(String.format("maxsquares: %d", maxSquares(map.length)));
    }

    void printGridDimensions(char[][] map) {
        int rows = map.length;
        int cols = map[0].length;
        System.out.println(String.format("dimensions: %d rows x %d cols", rows, cols));
    }

    void printGrid(char[][] map) {
        int rows = map.length;
        int cols = map[0].length;
        for (int i = 0; i < rows; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < cols; j++) {
                sb.append(map[i][j]);
            }
            System.out.println(sb);
        }
    }
}
