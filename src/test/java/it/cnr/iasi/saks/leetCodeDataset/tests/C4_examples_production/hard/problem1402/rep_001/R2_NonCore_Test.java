package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R2_NonCore_Test {

    @Test
    public void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        int result = subject.maxSatisfaction(input);
        assertEquals(14, result);
    }

    @Test
    public void testExample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        int result = subject.maxSatisfaction(input);
        assertEquals(20, result);
    }

    @Test
    public void testExample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        int result = subject.maxSatisfaction(input);
        assertEquals(0, result);
    }

    @Test
    public void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        int result = subject.maxSatisfaction(input);
        assertEquals(14, result);
    }

    @Test
    public void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        int result = subject.maxSatisfaction(input);
        assertEquals(5, result);
    }

    @Test
    public void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        int result = subject.maxSatisfaction(input);
        assertEquals(0, result);
    }

    @Test
    public void testIncludeNegativeButHelpful() {
        Solution subject = new Solution();
        int[] input = {3, 5, -1};
        int result = subject.maxSatisfaction(input);
        assertEquals(20, result);
    }

    @Test
    public void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        int result = subject.maxSatisfaction(input);
        assertEquals(0, result);
    }

    @Test
    public void testNegativeBringingSumToZero() {
        Solution subject = new Solution();
        int[] input = {5, 4, -9};
        int result = subject.maxSatisfaction(input);
        assertEquals(14, result);
    }

    @Test
    public void testNegativeAndZeros() {
        Solution subject = new Solution();
        int[] input = {-3, 0, 0};
        int result = subject.maxSatisfaction(input);
        assertEquals(0, result);
    }
}
