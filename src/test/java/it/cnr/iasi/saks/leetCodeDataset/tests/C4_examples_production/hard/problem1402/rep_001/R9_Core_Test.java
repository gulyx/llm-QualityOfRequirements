package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R9_Core_Test {

    @Test
    public void testSample1() {
        Solution s = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, s.maxSatisfaction(input));
    }

    @Test
    public void testSample2() {
        Solution s = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, s.maxSatisfaction(input));
    }

    @Test
    public void testSample3() {
        Solution s = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testAllPositive() {
        Solution s = new Solution();
        int[] input = {1, 2, 3, 4};
        assertEquals(30, s.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositive() {
        Solution s = new Solution();
        int[] input = {5};
        assertEquals(5, s.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegative() {
        Solution s = new Solution();
        int[] input = {-3};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testZeroOnly() {
        Solution s = new Solution();
        int[] input = {0};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeBeneficial() {
        Solution s = new Solution();
        int[] input = {-2, 3, 5};
        assertEquals(19, s.maxSatisfaction(input));
    }

    @Test
    public void testTakeOnlyHighest() {
        Solution s = new Solution();
        int[] input = {-5, -3, 10};
        assertEquals(19, s.maxSatisfaction(input));
    }

    @Test
    public void testWithZeros() {
        Solution s = new Solution();
        int[] input = {-1, 0, 0, 5};
        assertEquals(19, s.maxSatisfaction(input));
    }
}
