package it.cnr.iasi.saks.leetCodeDataset.tests.C3_production.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R16_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 4, 5};
        assertEquals(26, subject.maxSatisfaction(input));
    }

    @Test
    void testSomeNegativesWithPositives() {
        Solution subject = new Solution();
        int[] input = {-2, -1, 5};
        assertEquals(11, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegatives() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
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
    void testIncludeNegativeForHigherTotal() {
        Solution subject = new Solution();
        int[] input = {-5, 1, 5};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testTakeLastTwoElements() {
        Solution subject = new Solution();
        int[] input = {-3, -2, 4};
        assertEquals(6, subject.maxSatisfaction(input));
    }

    @Test
    void testWithZeros() {
        Solution subject = new Solution();
        int[] input = {-1, 0, 0, 5};
        assertEquals(19, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeNegativeButOverallPositive() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
        assertEquals(12, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }
}
