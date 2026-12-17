package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R24_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(14, result);
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    void testOnePositiveOneNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(3, result);
    }

    @Test
    void testIncludingZero() {
        Solution subject = new Solution();
        int[] satisfaction = {0, -1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    void testNegativeThenPositiveThenNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -1, 4};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(7, result);
    }

    @Test
    void testTakeOnlyLastElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(3, result);
    }

    @Test
    void testTakeLastTwoElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 1, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(9, result);
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    void testMultipleSuffixElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -1, 2, 5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(21, result);
    }

    @Test
    void testSingleElement() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }
}
