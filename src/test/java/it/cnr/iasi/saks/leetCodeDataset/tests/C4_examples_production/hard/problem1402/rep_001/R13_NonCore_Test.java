package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import static org.junit.jupiter.api.Assertions.*;

public class R13_NonCore_Test {
    @Test
    void testExample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testExample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {5, 4, 3};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositive() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegative() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeMiddle() {
        Solution subject = new Solution();
        int[] input = {-2, 2, 3};
        assertEquals(11, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeButPositiveSum() {
        Solution subject = new Solution();
        int[] input = {-1, 1, 1};
        assertEquals(4, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeOnlyLastElement() {
        Solution subject = new Solution();
        int[] input = {3, -5};
        assertEquals(3, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeMultipleFromEnd() {
        Solution subject = new Solution();
        int[] input = {-4, 1, 4, 5};
        assertEquals(30, subject.maxSatisfaction(input));
    }
}
