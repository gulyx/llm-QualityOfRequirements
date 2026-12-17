package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

class R7And33_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 2, 1};
        int expected = 10;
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
    void testMixWithSubsetOptimal() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3};
        int expected = 10;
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
    void testZerosAndPositive() {
        Solution subject = new Solution();
        int[] input = {0, 0, 5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoPositivesTakeBoth() {
        Solution subject = new Solution();
        int[] input = {3, 2};
        int expected = 7;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testOnePositiveOneNegative() {
        Solution subject = new Solution();
        int[] input = {3, -1};
        int expected = 3;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeFirstTwo() {
        Solution subject = new Solution();
        int[] input = {5, 4, -1};
        int expected = 13;
        assertEquals(expected, subject.maxSatisfaction(input));
    }
}
