package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R2_Core_Test {

    @Test
    public void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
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
    public void testMixedWithZeros() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 0, 5};
        assertEquals(19, subject.maxSatisfaction(input));
    }

    @Test
    public void testTwoPositivesWithNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 3, 5};
        assertEquals(16, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeOnePositiveOnly() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 4};
        assertEquals(4, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeTwoDishes() {
        Solution subject = new Solution();
        int[] input = {-2, 5};
        assertEquals(8, subject.maxSatisfaction(input));
    }
}
