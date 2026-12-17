package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R8_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2, 3};
        int expected = 17;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testExcludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testOptimalMiddleElements() {
        Solution subject = new Solution();
        int[] input = {-4, 1, 2, 3};
        int expected = 16;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeMultipleNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -1, 4, 5};
        int expected = 25;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-2, -3, 4};
        int expected = 6;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
