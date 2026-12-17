package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R14_NonCore_Test {
    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {1, 2, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(14, result);
    }

    @Test
    public void testMixedNegativeAndPositive() {
        Solution subject = new Solution();
        int[] satisfaction = {-3, -2, 1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(6, result);
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] satisfaction = {-5, -3, -1};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(0, result);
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
    public void testAddingNegativeIncreasesSum() {
        Solution subject = new Solution();
        int[] satisfaction = {4, -3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(5, result);
    }

    @Test
    public void testOptimalSubsetNotEntireArray() {
        Solution subject = new Solution();
        int[] satisfaction = {3, -1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(12, result);
    }

    @Test
    public void testAnotherMixedCase() {
        Solution subject = new Solution();
        int[] satisfaction = {-1, 1, 2};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(7, result);
    }

    @Test
    public void testAddingLowerElement() {
        Solution subject = new Solution();
        int[] satisfaction = {5, -2, 4};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(21, result);
    }

    @Test
    public void testAnotherSubsetCase() {
        Solution subject = new Solution();
        int[] satisfaction = {2, -1, 3};
        int result = subject.maxSatisfaction(satisfaction);
        assertEquals(12, result);
    }
}
