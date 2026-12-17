package it.cnr.iasi.saks.leetCodeDataset.tests.C4_examples_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class R15_NonCore_Test {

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
        int[] input = {2, 3, 4};
        assertEquals(20, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testMixedWithBeneficialNegative() {
        Solution subject = new Solution();
        int[] input = {1, 2, -1};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    void testSinglePositiveDish() {
        Solution subject = new Solution();
        int[] input = {5};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testSingleNegativeDish() {
        Solution subject = new Solution();
        int[] input = {-5};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testZeroAndPositive() {
        Solution subject = new Solution();
        int[] input = {0, 5};
        assertEquals(10, subject.maxSatisfaction(input));
    }

    @Test
    void testOptimalSubsetWithNegatives() {
        Solution subject = new Solution();
        int[] input = {3, -2, 2};
        assertEquals(11, subject.maxSatisfaction(input));
    }
}
