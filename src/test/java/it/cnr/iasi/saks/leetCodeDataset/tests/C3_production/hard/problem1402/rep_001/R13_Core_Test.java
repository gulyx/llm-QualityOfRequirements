package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R13_Core_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {1, 2, 3};
        assertEquals(14, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -4, -3};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testMixIncludeAll() {
        Solution subject = new Solution();
        int[] input = {-1, -2, 3, 4};
        assertEquals(21, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 2, 3};
        assertEquals(15, subject.maxSatisfaction(input));
    }

    @Test
    void testAddNegativeMakesPresumNegative() {
        Solution subject = new Solution();
        int[] input = {2, -3};
        assertEquals(2, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeAllWithOneNegative() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 5};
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
    void testOnePositiveInTwoElements() {
        Solution subject = new Solution();
        int[] input = {-5, 3};
        assertEquals(3, subject.maxSatisfaction(input));
    }

    @Test
    void testPresumReachesZero() {
        Solution subject = new Solution();
        int[] input = {-2, 2};
        assertEquals(2, subject.maxSatisfaction(input));
    }
}
