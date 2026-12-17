package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R32_NonCore_Test {

    @Test
    public void testExample1() {
        Solution s = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, s.maxSatisfaction(input));
    }

    @Test
    public void testExample2() {
        Solution s = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, s.maxSatisfaction(input));
    }

    @Test
    public void testExample3() {
        Solution s = new Solution();
        int[] input = {-5, -4, -1};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testAllPositiveNumbers() {
        Solution s = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, s.maxSatisfaction(input));
    }

    @Test
    public void testAllZeros() {
        Solution s = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositiveElement() {
        Solution s = new Solution();
        int[] input = {5};
        assertEquals(5, s.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution s = new Solution();
        int[] input = {-5};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeButBeneficial() {
        Solution s = new Solution();
        int[] input = {-1, 1, 2};
        assertEquals(7, s.maxSatisfaction(input));
    }

    @Test
    public void testTakeLastTwoElements() {
        Solution s = new Solution();
        int[] input = {-5, 1, 2};
        assertEquals(5, s.maxSatisfaction(input));
    }

    @Test
    public void testTakeBothWithNegativeFirst() {
        Solution s = new Solution();
        int[] input = {-1, 2};
        assertEquals(3, s.maxSatisfaction(input));
    }
}
