package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

class R9_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 2, 1};
        assertEquals(10, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -2, -3};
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
    void testTakeTwoOverThree() {
        Solution subject = new Solution();
        int[] satisfaction = {5, 3, -1};
        assertEquals(11, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeOnlyOnePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {2, -1, -1};
        assertEquals(2, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTakeTwoIncludingOneNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {2, 1, -1};
        assertEquals(4, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testZerosAndNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testZerosAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {3, 0, 0};
        assertEquals(3, subject.maxSatisfaction(satisfaction));
    }
}
