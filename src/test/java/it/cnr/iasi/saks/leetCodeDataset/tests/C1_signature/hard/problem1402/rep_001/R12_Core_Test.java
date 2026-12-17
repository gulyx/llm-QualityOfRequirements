package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R12_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {2, 3, 4};
        int expected = 20;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testMixedValues() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, -2, 3};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testZeroValues() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 0, 0};
        int expected = 0;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testOptimalMiddleSubset() {
        Solution subject = new Solution();
        int[] satisfaction = {3, -2, -3};
        int expected = 4;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testAddingNegativeButPositiveCumulative() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 3};
        int expected = 12;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTakeLastTwoElements() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, 4};
        int expected = 5;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }

    @Test
    public void testTakeAllWithNegativeStart() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, -1, 3, 4};
        int expected = 21;
        assertEquals(expected, subject.maxSatisfaction(satisfaction));
    }
}
