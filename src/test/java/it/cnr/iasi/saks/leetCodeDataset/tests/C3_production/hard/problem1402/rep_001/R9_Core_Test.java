package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R9_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSomeNegativesWithBenefit() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testNegativeBreaks() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, 1, 2};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testAllNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, -1};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        assertEquals(5, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleZero() {
        Solution subject = new Solution();
        int[] satisfaction = {0};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        assertEquals(0, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludingNegativeAfterPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, 1, 3};
        assertEquals(9, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testOptimalSubsetWithNegatives() {
        Solution subject = new Solution();
        int[] satisfaction = {3, -1, -1};
        assertEquals(6, subject.maxSatisfaction(satisfaction));
    }

    @Test
    void testIncludingNegativeThatLowersButStaysPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, 1, 2, 3};
        assertEquals(17, subject.maxSatisfaction(satisfaction));
    }
}
