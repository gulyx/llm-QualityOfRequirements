package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R40_NonCore_Test {

    @Test
    void testSample1() {
        Solution subject = new Solution();
        int[] input = {-1, -8, 0, 5, -9};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testSample2() {
        Solution subject = new Solution();
        int[] input = {4, 3, 2};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    void testSample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {5, 4, 3};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithProfitableNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, 3, 2};
        assertEquals(12, subject.maxSatisfaction(input));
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
    void testIncludingNegativeImprovesSum() {
        Solution subject = new Solution();
        int[] input = {-2, 5, 4};
        assertEquals(21, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastTwo() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }
}
