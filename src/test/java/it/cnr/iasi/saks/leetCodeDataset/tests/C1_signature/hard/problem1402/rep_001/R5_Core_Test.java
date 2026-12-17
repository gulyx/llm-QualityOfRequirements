package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R5_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 5, 7};
        int expected = 3 * 1 + 5 * 2 + 7 * 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5 * 1;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeForHigherSum() {
        Solution subject = new Solution();
        int[] input = {-2, 5, 6};
        int expected = -2 * 1 + 5 * 2 + 6 * 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testExcludeNegative() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 1};
        int expected = 1 * 1 + 1 * 2;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMiddleSuffixOptimal() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 1, 2};
        int expected = -3 * 1 + 1 * 2 + 2 * 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastTwo() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 4};
        int expected = -3 * 1 + 4 * 2;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeroes() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastElementOnly() {
        Solution subject = new Solution();
        int[] input = {-5, 3};
        int expected = 3 * 1;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
