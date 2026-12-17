package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R5_Core_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {2, 3, 4};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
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
    public void testNegativeAndPositiveSumZero() {
        Solution subject = new Solution();
        int[] input = {-5, 5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testBreakAfterNegative() {
        Solution subject = new Solution();
        int[] input = {-3, 2};
        assertEquals(2, subject.maxSatisfaction(input));
    }
}
