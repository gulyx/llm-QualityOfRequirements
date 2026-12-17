package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;

public class R13_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {5, 4, 3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        int expected = -26;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        int expected = -11;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        int expected = -5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithOptimalSubset() {
        Solution subject = new Solution();
        int[] input = {-1, -2, 3};
        int expected = -5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testOptimalSuffix() {
        Solution subject = new Solution();
        int[] input = {-5, -1, 3, 4};
        int expected = -14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAnotherOptimalSubset() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 1};
        int expected = -12;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositiveButEmptyIsBest() {
        Solution subject = new Solution();
        int[] input = {1, 2};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOneNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 2};
        int expected = -8;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
