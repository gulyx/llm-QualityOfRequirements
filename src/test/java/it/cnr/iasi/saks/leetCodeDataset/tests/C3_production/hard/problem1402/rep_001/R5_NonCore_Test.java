package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R5_NonCore_Test {

    @Test
    public void testAllPositiveValues() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllNegativeValues() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -2};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testMixedValuesWithPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 1, 4};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositiveValue() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegativeValue() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testTwoPositiveValues() {
        Solution subject = new Solution();
        int[] input = {2, 3};
        assertEquals(8, subject.maxSatisfaction(input));
    }

    @Test
    public void testOneNegativeOnePositiveValue() {
        Solution subject = new Solution();
        int[] input = {-1, 2};
        assertEquals(3, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeroValues() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testNegativeWithPositiveCumulativeSum() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    public void testTakeOnePositiveSkipNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 1};
        assertEquals(1, subject.maxSatisfaction(input));
    }
}
