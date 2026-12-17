package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R14_NonCore_Test {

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
    public void testOnePositiveWithNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 4};
        assertEquals(5, subject.maxSatisfaction(input));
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
    public void testWithZeros() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 0, 2};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    public void testLargerPositiveSubset() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 1, 2, 3};
        assertEquals(19, subject.maxSatisfaction(input));
    }

    @Test
    public void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] input = {-1, -1, 1, 1};
        assertEquals(4, subject.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testAlternatingValues() {
        Solution subject = new Solution();
        int[] input = {-5, 5, -5, 5};
        assertEquals(20, subject.maxSatisfaction(input));
    }
}
