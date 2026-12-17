package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R32_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleElement() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoPositives() {
        Solution subject = new Solution();
        int[] input = {2, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testOneNegativeOnePositive() {
        Solution subject = new Solution();
        int[] input = {-1, 3};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] input = {-1, -1, 3, 5};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testAddingNegativeAfterPositive() {
        Solution subject = new Solution();
        int[] input = {-2, 5};
        assertEquals(8, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyPositive() {
        Solution subject = new Solution();
        int[] input = {3, -5};
        assertEquals(3, subject.maxSatisfaction(input));
    }

    @Test
    void testTwoElementsTakeBoth() {
        Solution subject = new Solution();
        int[] input = {1, 3};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    void testMultipleElementsWithMix() {
        Solution subject = new Solution();
        int[] input = {-3, -2, -1, 4, 5};
        assertEquals(31, subject.maxSatisfaction(input));
    }
}
