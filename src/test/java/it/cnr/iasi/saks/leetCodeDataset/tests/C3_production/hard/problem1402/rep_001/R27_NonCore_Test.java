package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class R27_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMixedWithAllIncluded() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -2, 3, 4};
        assertEquals(21, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludingZero() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 0, 5};
        assertEquals(10, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeLastTwo() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, 5};
        assertEquals(7, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeAllWithMiddleElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 1, 2, 3};
        assertEquals(18, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTwoElementsOneNegativeOnePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2};
        assertEquals(3, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTwoNegativesOnePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, -3, 1};
        assertEquals(1, subject.maxSatisfaction(satisfaction));
    }
}
