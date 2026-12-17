package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R12_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(14, result);
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -4, -3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testMixNegativePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, 4};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] satisfaction = {5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {0, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(6, result);
    }

    @Test
    public void testAddingLowerElement() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 2, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(9, result);
    }

    @Test
    public void testTakeAllThree() {
        Solution subject = new Solution();
        int[] satisfaction = {-4, 1, 5};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(13, result);
    }

    @Test
    public void testTakeNothing() {
        Solution subject = new Solution();
        int[] satisfaction = {-2, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }

    @Test
    public void testZeroOnly() {
        Solution subject = new Solution();
        int[] satisfaction = {0};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
    }
}
