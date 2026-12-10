package org.owodigi.graph;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * LeetCode 547 - Number of Provinces
 * https://leetcode.com/problems/number-of-provinces/
 *
 * There are n cities. Some are connected directly, and connections are
 * transitive: if city A connects to B and B connects to C, all three are
 * in the same province. Given an n x n matrix isConnected where
 * isConnected[i][j] = 1 means city i and city j are directly connected
 * and 0 means they are not, return the total number of provinces.
 *
 * Constraints:
 *   1 <= n <= 200
 *   isConnected[i][i] == 1
 *   isConnected[i][j] == isConnected[j][i]  (symmetric)
 */
public class NumberOfProvinces {

    public static void findCircleNumHelper(final int city, final Set<Integer> visited, final int[][] isConnected) {
        visited.add(city);
        for (int neighbor = 0; neighbor < isConnected.length;  ++neighbor) {
            if (isConnected[city][neighbor] == 1 && !visited.contains(neighbor)) {
                findCircleNumHelper(neighbor, visited, isConnected);
            }
        }
    }

    public static int findCircleNum(final int[][] isConnected) {
        final Set<Integer> visited = new HashSet<>();
        int provinceCount = 0;
        for (int city = 0; city < isConnected.length; ++city) {
            if(!visited.contains(city)) {
                ++provinceCount;
                findCircleNumHelper(city, visited, isConnected);
            }
        }
        return provinceCount;
    }

    public static void main(final String[] args) {
        testExample1();
        testExample2();
        testSingleCity();
        testAllConnected();
        System.out.println("ALL TESTS PASSED");
    }

    private static void testExample1() {
        final int[][] isConnected = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };
        assertEquals("example1", 2, findCircleNum(isConnected));
    }

    private static void testExample2() {
        final int[][] isConnected = {
                {1, 0, 0},
                {0, 1, 0},
                {0, 0, 1}
        };
        assertEquals("example2", 3, findCircleNum(isConnected));
    }

    private static void testSingleCity() {
        final int[][] isConnected = {
                {1}
        };
        assertEquals("singleCity", 1, findCircleNum(isConnected));
    }

    private static void testAllConnected() {
        final int[][] isConnected = {
                {1, 1, 1},
                {1, 1, 1},
                {1, 1, 1}
        };
        assertEquals("allConnected", 1, findCircleNum(isConnected));
    }

    private static void assertEquals(final String testName, final Object expected, final Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(testName + ": expected " + expected + " but was " + actual);
        }
    }
}
