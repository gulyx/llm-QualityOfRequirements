package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R13_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {5, 4, 3};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-2, -3};
        assertEquals(0, subject.maxSatisfaction(input));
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
    void testMixedWithBreak() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {3, -1};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoPositive() {
        Solution subject = new Solution();
        int[] input = {5, 1};
        assertEquals(11, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyHigh() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 4};
        assertEquals(6, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroIncluded() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 5};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleWithNegativeStart() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3};
        assertEquals(15, subject.maxSatisfaction(input));
    }
}
