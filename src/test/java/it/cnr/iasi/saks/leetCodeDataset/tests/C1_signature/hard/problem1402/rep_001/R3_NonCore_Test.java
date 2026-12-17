package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R3_NonCore_Test {

    @Test
    void testAllPositiveNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegativeNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositiveNumber() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegativeNumber() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testOneNegativeAndOnePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 3};
        assertEquals(4, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testTwoPositiveNumbers() {
        Solution subject = new Solution();
        int[] satisfaction = {2, 3};
        assertEquals(8, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testNegativeWithOptimalSubset() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 2};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludingNegativeForHigherTotal() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -1, 5};
        assertEquals(9, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludingMultipleNegativesForHigherTotal() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, -1, 3, 4};
        assertEquals(21, subject.maxSatisfaction(satisfaction));
    }
}
