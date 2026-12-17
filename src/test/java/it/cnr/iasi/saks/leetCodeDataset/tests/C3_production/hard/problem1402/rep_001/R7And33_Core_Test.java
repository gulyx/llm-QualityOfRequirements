package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R7And33_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -2};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 2, 4};
        assertEquals(13, subject.maxSatisfaction(input));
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
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludingZero() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testAddingNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-2, 3};
        assertEquals(4, subject.maxSatisfaction(input));
    }

    @Test
    public void testAddingNegativeThatBreaks() {
        Solution subject = new Solution();
        int[] input = {-3, 1};
        assertEquals(1, subject.maxSatisfaction(input));
    }

    @Test
    public void testPartialSelection() {
        Solution subject = new Solution();
        int[] input = {-1, -1, 3};
        assertEquals(6, subject.maxSatisfaction(input));
    }
}
