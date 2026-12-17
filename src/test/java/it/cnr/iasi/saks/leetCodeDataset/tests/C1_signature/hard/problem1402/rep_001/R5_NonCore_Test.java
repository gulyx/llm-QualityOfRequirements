package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R5_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithNegativeImproves() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoElementsWithNegative() {
        Solution subject = new Solution();
        int[] input = {-1, 3};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyHighest() {
        Solution subject = new Solution();
        int[] input = {-4, -3, 1};
        assertEquals(1, subject.maxSatisfaction(input));
    }

    @Test
    void testWithZeros() {
        Solution subject = new Solution();
        int[] input = {-2, 0, 3};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastTwo() {
        Solution subject = new Solution();
        int[] input = {-5, -4, 5};
        assertEquals(6, subject.maxSatisfaction(input));
    }
}
