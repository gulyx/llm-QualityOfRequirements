package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R24_NonCore_Test {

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
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleZero() {
        Solution subject = new Solution();
        int[] input = {0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    public void testNegativeAndPositive() {
        Solution subject = new Solution();
        int[] input = {-2, 5};
        assertEquals(8, subject.maxSatisfaction(input));
    }

    @Test
    public void testZeroAndPositives() {
        Solution subject = new Solution();
        int[] input = {0, 3, 2};
        assertEquals(13, subject.maxSatisfaction(input));
    }

    @Test
    public void testMultipleNegativesAndPositives() {
        Solution subject = new Solution();
        int[] input = {-4, 1, 2, 3};
        assertEquals(16, subject.maxSatisfaction(input));
    }

    @Test
    public void testSumZeroAfterAddition() {
        Solution subject = new Solution();
        int[] input = {-3, 3};
        assertEquals(3, subject.maxSatisfaction(input));
    }
}
