package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R2_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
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
    void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, -2, 3, 4};
        int expected = 21;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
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
    void testAllZeroes() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeAndPositiveSumZero() {
        Solution subject = new Solution();
        int[] input = {-3, 3};
        int expected = 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositiveMultiple() {
        Solution subject = new Solution();
        int[] input = {2, 3, 4};
        int expected = 20;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3, 4};
        int expected = 28;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyLastElement() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 2};
        int expected = 2;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
