package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R7And33_Core_Test {

    @Test
    public void testSampleCase1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testSampleCase2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testSampleCase3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -10, -1};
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
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeButPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testZeroSumCase() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 3};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testZeroInclusion() {
        Solution subject = new Solution();
        int[] input = {-5, 0, 5};
        assertEquals(10, subject.maxSatisfaction(input));
    }
}
