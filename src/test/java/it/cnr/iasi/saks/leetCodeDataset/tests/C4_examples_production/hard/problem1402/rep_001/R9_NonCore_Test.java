package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import org.junit.jupiter.api.Test;
import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import static org.junit.jupiter.api.Assertions.*;

class R9_NonCore_Test {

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
    void testExample3() {
        Solution subject = new Solution();
        int[] input = {-1, -4, -5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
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
    void testMixedWithAllIncluded() {
        Solution subject = new Solution();
        int[] input = {-5, 3, 4};
        assertEquals(13, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithPartialInclusion() {
        Solution subject = new Solution();
        int[] input = {-2, 1, 1, 1};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    void testAllPositives() {
        Solution subject = new Solution();
        int[] input = {2, 3, 4};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    void testNegativeWithPositiveSuffix() {
        Solution subject = new Solution();
        int[] input = {-3, 2, 2, 2};
        assertEquals(15, subject.maxSatisfaction(input));
    }
}
