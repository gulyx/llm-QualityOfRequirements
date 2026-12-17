package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R2_Core_Test {
    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testOneNegativeOnePositive() {
        Solution subject = new Solution();
        int[] input = {-5, 10};
        assertEquals(15, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoNegativesOnePositive() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 4};
        assertEquals(6, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeWithZeroPresum() {
        Solution subject = new Solution();
        int[] input = {-5, 5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleNegativesIncluded() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3};
        assertEquals(15, subject.maxSatisfaction(input));
    }

    @Test
    void testLastTwoElements() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 3, 4};
        assertEquals(21, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithZero() {
        Solution subject = new Solution();
        int[] input = {-5, -1, 0, 5};
        assertEquals(14, subject.maxSatisfaction(input));
    }
}
