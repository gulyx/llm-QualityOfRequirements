package it.cnr.iasi.saks.leetCodeDataset.tests.C1_signature.hard.problem1402.rep_001;

import it.cnr.iasi.saks.leetCodeDataset.hard.problem1402.Solution;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class R16_NonCore_Test {

    @Test
    void testAllPositive() {
        Solution subject = new Solution();
        int[] input = {3, 2, 1};
        int expected = 14;
        assertEquals(expected, subject.maxSatisfaction(input));
    }

    @Test
    void testAllNegative() {
        Solution subject = new Solution();
        int[] input = {-5, -3, -1};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testIncludeSomeNegatives() {
        Solution subject = new Solution();
        int[] input = {-1, 2, 3};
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
    void testTakeOnlyPositives() {
        Solution subject = new Solution();
        int[] input = {-3, 1, 2};
        assertEquals(5, subject.maxSatisfaction(input));
    }

    @Test
    void testAllZeros() {
        Solution subject = new Solution();
        int[] input = {0, 0, 0};
        assertEquals(0, subject.maxSatisfaction(input));
    }

    @Test
    void testWithZeros() {
        Solution subject = new Solution();
        int[] input = {-2, 0, 3};
        assertEquals(7, subject.maxSatisfaction(input));
    }

    @Test
    void testComplexMix() {
        Solution subject = new Solution();
        int[] input = {-5, -3, 4, 5};
        assertEquals(21, subject.maxSatisfaction(input));
    }

    @Test
    void testAnotherSubsetScenario() {
        Solution subject = new Solution();
        int[] input = {-1, -2, 3};
        assertEquals(5, subject.maxSatisfaction(input));
    }
}
