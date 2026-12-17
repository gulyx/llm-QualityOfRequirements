package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {5, 4, 3};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-2};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedWithNegativeButCumulativePositive() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 4};
        assertEquals(17, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedNegativeAndPositive() {
        Solution subject = new Solution();
        int[] input = {-2, 5, 6};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    public void testOptimalSubsetNotEntireArray() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 1, 1};
        assertEquals(6, subject.maxSatisfaction(input));
    }

    @Test
    public void testOptimalSubsetLastTwoDishes() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testOptimalSubsetOneDish() {
        Solution subject = new Solution();
        int[] input = {-3, 4};
        assertEquals(4, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllDishesNegativeWhenAdded() {
        Solution subject = new Solution();
        int[] input = {-2, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }
}
