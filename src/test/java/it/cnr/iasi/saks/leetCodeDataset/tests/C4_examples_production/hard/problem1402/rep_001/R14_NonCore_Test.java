package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;

public class R14_NonCore_Test {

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
        int[] input = {-1, -4, -5};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testAllPositiveNumbers() {
        Solution s = new Solution();
        int[] input = {2, 5, 7};
        assertEquals(2*1 + 5*2 + 7*3, s.maxSatisfaction(input));
    }

    @Test
    public void testSinglePositiveElement() {
        Solution s = new Solution();
        int[] input = {10};
        assertEquals(10, s.maxSatisfaction(input));
    }

    @Test
    public void testSingleNegativeElement() {
        Solution s = new Solution();
        int[] input = {-5};
        assertEquals(0, s.maxSatisfaction(input));
    }

    @Test
    public void testIncludeNegativeButPositiveSum() {
        Solution s = new Solution();
        int[] input = {-1, 3, 3};
        assertEquals(14, s.maxSatisfaction(input));
    }

    @Test
    public void testIncludeZero() {
        Solution s = new Solution();
        int[] input = {-2, 0, 5};
        assertEquals(13, s.maxSatisfaction(input));
    }

    @Test
    public void testLargeInput() {
        Solution s = new Solution();
        int[] input = new int[500];
        for (int i = 0; i < 500; i++) {
            input[i] = 1;
        }
        int expected = 500 * 501 / 2;
        assertEquals(expected, s.maxSatisfaction(input));
    }

    @Test
    public void testZeroOnlyArray() {
        Solution s = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, s.maxSatisfaction(input));
    }
}
